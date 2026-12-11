import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import {
  generateRoomCode, normalizeRoomCode, parseMpUrlParam, buildInviteUrl, MultiplayerClient,
} from '../multiplayer.js';
import { loadAllPacks } from '../pack-loader.js';
import { HighschoolApp } from '../game.js';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const PACK_DIR = path.resolve(__dirname, '../assets/packs');

test('Room code generation uses HS prefix and URL ?mp= helper parses & normalizes cleanly', () => {
  for (let i = 0; i < 10; i++) {
    const code = generateRoomCode();
    assert.match(code, /^HS\d{4}$/);
  }
  assert.equal(normalizeRoomCode(' hs-42ab!! '), 'HS42AB');
  assert.equal(parseMpUrlParam('?foo=1&mp=hs8899'), 'HS8899');
  assert.equal(buildInviteUrl('HS8899', new URL('https://example.test/game')), 'https://example.test/game?mp=HS8899');
});

test('Host + Guest handshake, Ready, Mode switch, Flirt Showdown rounds, and guest-relative Winner', async () => {
  // Wire two in-memory MultiplayerClients directly over BroadcastChannel mock
  const listeners = new Map();
  class MockBC {
    constructor(name) {
      this.name = name;
      this.onmessage = null;
      if (!listeners.has(name)) listeners.set(name, new Set());
      listeners.get(name).add(this);
    }
    postMessage(data) {
      for (const peer of listeners.get(this.name) || []) {
        if (peer !== this && peer.onmessage) {
          peer.onmessage({ data });
        }
      }
    }
    close() {
      listeners.get(this.name)?.delete(this);
    }
  }
  globalThis.BroadcastChannel = MockBC;

  const raw = await loadAllPacks(PACK_DIR, async (n) => fs.readFileSync(path.join(PACK_DIR, n)));

  const hostApp = new HighschoolApp();
  hostApp.world.initFromRawPacks(raw);
  hostApp._rebuildMenus();

  const guestApp = new HighschoolApp();
  guestApp.world.initFromRawPacks(raw);
  guestApp._rebuildMenus();

  try {
    const code = hostApp.mp.hostRoom('Lena', 0);
    assert.match(code, /^HS\d{4}$/);

    const joined = guestApp.mp.joinRoom(code, 'Ben', 1);
    assert.equal(joined, true);
    assert.equal(hostApp.mp.getConnectedCount(), 2);
    assert.equal(guestApp.mp.getMySeat(), 1);

    // Guest toggles Ready and updates avatar
    guestApp.mp.updateProfile('Ben', 3);
    guestApp.mp.setReady(true);
    assert.equal(hostApp.mp.seats[1].ready, true);
    assert.equal(hostApp.mp.seats[1].avatarId, 3);

    // Host starts 5-round Flirt Showdown
    hostApp.startMpMatch();
    assert.equal(hostApp.state.screen, 'mp_flirt');
    assert.equal(guestApp.state.screen, 'mp_flirt');
    assert.equal(guestApp.state.mpState.choices.length >= 2, true);

    // Play all 5 rounds: Host picks choice 0, Guest picks highest/other choice cleanly
    for (let r = 0; r < 5; r++) {
      assert.equal(hostApp.state.mpState.roundIdx, r);
      assert.equal(guestApp.state.mpState.roundIdx, r);
      const rounds = hostApp.hostMatch.rounds[r];
      let bestChoice = 0;
      let worstChoice = 0;
      for (let i = 0; i < rounds.choices.length; i++) {
        if (rounds.choices[i].points > rounds.choices[bestChoice].points) bestChoice = i;
        if (rounds.choices[i].points < rounds.choices[worstChoice].points) worstChoice = i;
      }
      hostApp.mp.sendMatchAction({ type: 'flirt_pick', roundIdx: r, choiceIdx: bestChoice });
      guestApp.mp.sendMatchAction({ type: 'flirt_pick', roundIdx: r, choiceIdx: worstChoice });
    }

    assert.equal(hostApp.state.mpState.finished, true);
    assert.equal(guestApp.state.mpState.finished, true);
    assert.equal(hostApp.state.mpState.winnerText, 'YOU WIN!');
    assert.equal(guestApp.state.mpState.winnerText, 'RANK #2');
  } finally {
    hostApp.stopMpMatch();
    guestApp.stopMpMatch();
    hostApp.mp.leaveRoom({ silent: true });
    guestApp.mp.leaveRoom({ silent: true });
    delete globalThis.BroadcastChannel;
  }
});

test('Campus Free Roam syncs player position and chat emotes from Guest to Host and back', () => {
  const listeners = new Map();
  class MockBC {
    constructor(name) {
      this.name = name;
      this.onmessage = null;
      if (!listeners.has(name)) listeners.set(name, new Set());
      listeners.get(name).add(this);
    }
    postMessage(data) {
      for (const peer of listeners.get(this.name) || []) {
        if (peer !== this && peer.onmessage) peer.onmessage({ data });
      }
    }
    close() { listeners.get(this.name)?.delete(this); }
  }
  globalThis.BroadcastChannel = MockBC;

  const hostEvents = [];
  const guestChats = [];
  const host = new MultiplayerClient({ onAction: (ev) => hostEvents.push(ev), onChatMessage: (m) => hostEvents.push(m) });
  const guest = new MultiplayerClient({ onChatMessage: (m) => guestChats.push(m) });

  try {
    const code = host.hostRoom('Lena', 0);
    guest.joinRoom(code, 'Chloe', 2);
    guest.sendMatchAction({ type: 'roam_pos', roomId: 5, x: 180, y: 210, dir: 2, walking: true });
    guest.sendChat('Hey classmates!', true);

    assert.equal(hostEvents.some((e) => e.action?.type === 'roam_pos' && e.action.x === 180), true);
    assert.equal(guestChats.some((m) => m.text === 'Hey classmates!' && m.isEmote === true), true);
  } finally {
    host.leaveRoom({ silent: true });
    guest.leaveRoom({ silent: true });
    delete globalThis.BroadcastChannel;
  }
});

test('Shell state machine: T9/keyboard name entry, confirm modals, pause->help/options return, flirt fail retry, and stuck-key clearing', async () => {
  const raw = await loadAllPacks(PACK_DIR, async (n) => fs.readFileSync(path.join(PACK_DIR, n)));
  const app = new HighschoolApp();
  app.world.initFromRawPacks(raw);
  app._rebuildMenus();

  const playedBgm = [];
  app.audio.play = (id, loop) => {
    if (loop) playedBgm.push(id);
  };
  app.audio.playBgm = (id, loop = true) => {
    if (loop !== false) playedBgm.push(id);
  };

  // 1. Char select 2-step flow (gender -> name on fire) + T9 (including num5) + direct keyboard
  app.setScreen('main_menu');
  app.state.menuIdx = app.state.menuItems.findIndex((m) => m.id === 'new_game');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'char_select');
  assert.equal(app.state.charSubMode, 'gender');
  app.handleKeyAction('fire'); // gender -> name
  assert.equal(app.state.screen, 'char_select');
  assert.equal(app.state.charSubMode, 'name');
  app.handleKeyAction('num2'); // 'A'
  app.handleKeyAction('num2'); // 'B'
  app._tick(850); // commit 'B'
  app._handleNameDirectChar('o');
  app._handleNameDirectChar('b');
  app.handleKeyAction('num5'); // T9 'J' in name mode
  app._tick(850); // commit 'j'
  assert.equal(app.state.draftName, 'Bobj');
  app._backspaceDraftName();
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'chapter_intro');
  assert.equal(app.world.playerName, 'Bob');

  // 2. Enter gameplay & verify stuck-key clearing + Room 5 BGM slot 3
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'gameplay');
  assert.equal(playedBgm.at(-1), 3);

  app.heldDirs.add('right');
  app.openMpLobby(true);
  assert.equal(app.heldDirs.size, 0, 'Opening MP lobby must clear heldDirs');
  app.openMpLobby(false);

  app.heldDirs.add('up');
  app.handleKeyAction('rsk'); // pause
  assert.equal(app.state.screen, 'pause');
  assert.equal(app.heldDirs.size, 0, 'Screen transition must clear heldDirs');

  // 3. Pause phone 4-tab navigation: Friends->Yearbook->Pause, Menu->Help->Pause, Menu->MainMenu Confirm
  app.handleKeyAction('right');
  app.handleKeyAction('right'); // tab 2 (Friends/Yearbook)
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'yearbook');
  app.handleKeyAction('rsk');
  assert.equal(app.state.screen, 'pause');

  app.handleKeyAction('right'); // tab 3 (Menu)
  assert.ok(app.state.pauseMenuItems.every((it) => typeof it.id === 'string' && typeof it.label === 'string'));
  app.state.pauseCursor = app.state.pauseMenuItems.findIndex((it) => it.id === 'help');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'help');
  app.handleKeyAction('rsk');
  assert.equal(app.state.screen, 'pause');

  app.state.pauseCursor = app.state.pauseMenuItems.findIndex((it) => it.id === 'options');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'options');
  assert.equal(app.state.optionsInGame, true);
  assert.equal(app.state.optionRows.some((r) => r.id === 'reset'), false);
  app.handleKeyAction('rsk');
  assert.equal(app.state.screen, 'pause');

  app.state.pauseCursor = app.state.pauseMenuItems.findIndex((it) => it.id === 'main_menu');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'confirm');
  assert.equal(app.state.confirmModal.type, 'main_menu');
  // Default cursor=1 (No) -> confirm returns to pause
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'pause');

  // Confirm Yes -> returns to main_menu (BGM 0)
  app.handleKeyAction('fire');
  app.handleKeyAction('left'); // Yes
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'main_menu');
  assert.equal(playedBgm.at(-1), 0);

  // 4. Options Reset confirmation modal
  app.state.menuIdx = app.state.menuItems.findIndex((m) => m.id === 'options');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'options');
  app.state.optionCursor = app.state.optionRows.findIndex((r) => r.id === 'reset');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'confirm');
  assert.equal(app.state.confirmModal.type, 'reset');
  app.handleKeyAction('rsk');
  assert.equal(app.state.screen, 'options');

  // 5. Flirt fail -> retry loop & BGM slot 1
  app.world.startChapter(0, { gender: 0, playerName: 'Lena' });
  app.setScreen('gameplay');
  app.world.startDiaEncounter(0, app.world.npcs[0] || { archetype: 2, variant: 0, name: 'Ben' });
  app.setScreen('flirt');
  assert.equal(playedBgm.at(-1), 1);
  app.world.activeDiaState.won = false;
  app.setScreen('flirt_result');
  app.handleKeyAction('fire'); // retry!
  assert.equal(app.state.screen, 'flirt');
  app.world.activeDiaState.won = true;
  app.setScreen('flirt_result');
  app.handleKeyAction('fire'); // exit to gameplay on win
  assert.equal(app.state.screen, 'gameplay');

  // 6. About smooth scroll
  app.setScreen('about');
  const y0 = app.state.aboutScrollY;
  app._tick(66);
  assert.ok(app.state.aboutScrollY > y0);
});
