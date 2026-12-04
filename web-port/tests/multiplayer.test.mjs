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
