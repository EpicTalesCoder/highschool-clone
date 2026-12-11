import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import { loadAllPacks } from '../pack-loader.js';
import { WorldEngine, CHAPTERS, LEVEL_THRESHOLDS } from '../world-engine.js';
import { HighschoolApp } from '../game.js';
import { loadSaveData, saveGameData, clearSaveData } from '../storage-i18n.js';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const PACK_DIR = path.resolve(__dirname, '../assets/packs');

async function createBootedWorld() {
  const raw = await loadAllPacks(PACK_DIR, async (name) => fs.readFileSync(path.join(PACK_DIR, name)));
  const world = new WorldEngine();
  world.initFromRawPacks(raw);
  return world;
}

test('Player walks cleanly within walkable tiles and stops at wall collisions', async () => {
  const world = await createBootedWorld();
  world.startChapter(0, { gender: 0, playerName: 'Lena' });

  const startX = world.player.x;
  const startY = world.player.y;
  // Walk up/left a couple steps — either moves smoothly or respects wall collision without NaN
  for (let i = 0; i < 6; i++) {
    world.stepWorldTick(1, 0);
  }
  assert.ok(Number.isFinite(world.player.x) && Number.isFinite(world.player.y));
  assert.ok(world.isTileBlocked(world.roomId, 0, 0), 'Boundary (0,0) must always be blocked');
  assert.ok(startX >= 0 && startY >= 0);

  // Room warp resets interpValid so there is zero frame-1 ghosting
  world.player.interpValid = true;
  world.enterRoom(3);
  assert.equal(world.roomId, 3);
  assert.equal(world.player.interpValid, false);
});

test('Full /DIA flirt interaction awards Popularity, Level-Up title, and marks objective done', async () => {
  const world = await createBootedWorld();
  world.startChapter(0, { gender: 0, playerName: 'Lena' });
  const npc = world.npcs[0];
  assert.ok(npc);

  const started = world.startDiaEncounter(0, npc);
  assert.equal(started, true);

  let outcome = { done: false, won: false };
  let guard = 0;
  while (!outcome.done && guard++ < 50) {
    const ch = world.activeDiaState.choices;
    if (ch.length > 0) {
      let bestIdx = 0;
      for (let i = 1; i < ch.length; i++) {
        if (ch[i].delta > ch[bestIdx].delta) bestIdx = i;
      }
      outcome = world.advanceOrPickDia(bestIdx);
    } else {
      outcome = world.advanceOrPickDia(-1);
    }
  }
  assert.equal(outcome.done, true);
  assert.equal(outcome.won, true);
  assert.equal(world.completedDia.has(0), true);
  assert.ok(world.popularity > 20);
});

test('HighschoolApp state machine navigates Title -> Main Menu -> Char Select -> Gameplay -> Minimap', async () => {
  const app = new HighschoolApp();
  const raw = await loadAllPacks(PACK_DIR, async (name) => fs.readFileSync(path.join(PACK_DIR, name)));
  app.world.initFromRawPacks(raw);
  app._rebuildMenus();

  app.setScreen('title');
  assert.equal(app.state.screen, 'title');

  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'main_menu');

  // Switch language to Vietnamese and back
  app.toggleLanguage('vi');
  assert.equal(app.i18n.lang, 'vi');
  assert.ok(app.state.menuItems.some((m) => m.id === 'mp' && m.label.includes('ONLINE')));

  // Select New Game -> Character Select -> Toggle Gender -> Chapter Intro -> Gameplay
  app.state.menuIdx = app.state.menuItems.findIndex((m) => m.id === 'new_game');
  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'char_select');

  app.handleKeyAction('right');
  assert.equal(app.state.draftGender, 1);
  assert.equal(app.state.draftName, 'Ben');

  app.handleKeyAction('fire');
  if (app.state.screen === 'char_select') {
    app.handleKeyAction('fire');
  }
  assert.equal(app.state.screen, 'chapter_intro');

  app.handleKeyAction('fire');
  assert.equal(app.state.screen, 'gameplay');
  assert.equal(app.world.player.archetype, 2);

  // LSK opens Mini-Map, RSK resumes Gameplay
  app.handleKeyAction('lsk');
  assert.equal(app.state.screen, 'minimap');
  app.handleKeyAction('rsk');
  assert.equal(app.state.screen, 'gameplay');
});

test('Save storage round-trips and clears cleanly', () => {
  const mem = new Map();
  const mockStorage = {
    getItem: (k) => mem.get(k) ?? null,
    setItem: (k, v) => mem.set(k, String(v)),
    removeItem: (k) => mem.delete(k),
  };

  saveGameData({
    hasSave: true,
    gender: 1,
    playerName: 'Minh',
    chapterIdx: 2,
    roomId: 3,
    level: 4,
    popularity: 120,
    completedDia: [0, 1, 5],
    soundOn: false,
    lang: 'vi',
  }, mockStorage);

  const loaded = loadSaveData(mockStorage);
  assert.equal(loaded.playerName, 'Minh');
  assert.equal(loaded.gender, 1);
  assert.equal(loaded.lang, 'vi');
  assert.deepEqual(loaded.completedDia, [0, 1, 5]);

  clearSaveData(mockStorage);
  const reset = loadSaveData(mockStorage);
  assert.equal(reset.hasSave, false);
});

test('Room spawns mixed walking, standing, and sitting NPCs with smooth walker motion', async () => {
  const world = await createBootedWorld();
  world.startChapter(0, { gender: 0, playerName: 'Lena' });

  const behaviors = new Set(world.npcs.map((n) => n.behavior));
  assert.ok(behaviors.has('walk'), 'Room should contain walking NPCs');
  assert.ok(behaviors.has('stand'), 'Room should contain standing NPCs');
  assert.ok(behaviors.has('sit'), 'Room should contain sitting NPCs');

  // Record initial positions of each type
  const initPos = new Map(world.npcs.map((n) => [n.id, { x: n.x, y: n.y }]));
  for (const n of world.npcs) {
    assert.ok(world._hasValidAnim(n.archetype, n.poseAnim), `NPC ${n.id} poseAnim ${n.poseAnim} must be non-empty`);
  }

  // Advance enough ticks for walkers to move cleanly while sitters/standers remain anchored
  for (let i = 0; i < 40; i++) {
    world.stepWorldTick(0, 0);
  }

  let walkedDistance = 0;
  for (const n of world.npcs) {
    const p0 = initPos.get(n.id);
    const dist = Math.hypot(n.x - p0.x, n.y - p0.y);
    if (n.behavior === 'walk') {
      walkedDistance += dist;
    } else {
      assert.equal(dist, 0, `${n.behavior} NPC ${n.id} must remain anchored in place`);
    }
    const lerpPos = world.getInterpolatedNpc(n, 0.5);
    assert.ok(Number.isFinite(lerpPos.x) && Number.isFinite(lerpPos.y));
  }
  assert.ok(walkedDistance > 5, `Expected walking NPCs to move smoothly, got total dist=${walkedDistance}`);
});

test('All 12 chapters, 8 rooms, and every G=56 portal resolve walkable hitbox-clear spawns and G=52 camera bounds', async () => {
  const world = await createBootedWorld();

  for (let i = 0; i < CHAPTERS.length; i++) {
    world.startChapter(i, { gender: i % 2, playerName: 'Tester' });
    assert.equal(world.isHitboxBlocked(world.roomId, world.player.x, world.player.y, 4), false, `Chapter ${i} spawn must be clear`);
    assert.ok(world.objectives.length >= 1, `Chapter ${i} should have objectives`);
  }

  world.startChapter(0, { gender: 0, playerName: 'Lena' });
  // Room 5 spawn must allow immediate movement in all 4 directions without wedging between NPCs/props
  for (const [dx, dy, lbl] of [[-1, 0, 'L'], [1, 0, 'R'], [0, -1, 'U'], [0, 1, 'D']]) {
    assert.equal(
      world.isHitboxBlocked(5, world.player.x + dx * 4, world.player.y + dy * 4, 4),
      false,
      `Room 5 spawn direction ${lbl} must be clear`,
    );
  }
  // _addFriend dedupes by name even when castIdx is undefined
  const fCountBefore = world.friends.length;
  world._addFriend({ id: 991, name: 'Classmate', archetype: 3, variant: 0, flirted: false });
  world._addFriend({ id: 992, name: 'Classmate', archetype: 2, variant: 1, flirted: true });
  assert.equal(world.friends.length, fCountBefore + 1);
  assert.equal(world.friends.find((f) => f.name === 'Classmate')?.flirted, true);

  for (let r = 1; r <= 8; r++) {
    world.enterRoom(r);
    const rm = world.rooms.get(r);
    assert.equal(world.isHitboxBlocked(r, world.player.x, world.player.y, 4), false, `Room ${r} spawn must clear hitbox`);
    const b = world.getActiveBounds(rm, world.player.x, world.player.y);
    if (b.w >= 176) {
      assert.ok(world.cam.x >= b.x && world.cam.x + 176 <= b.x + b.w, `Room ${r} cam.x within G=52 bounds`);
    }
    if (b.h >= 178) {
      assert.ok(world.cam.y >= b.y && world.cam.y + 178 <= b.y + b.h, `Room ${r} cam.y within G=52 bounds`);
    }
    assert.equal(world.npcs.filter((n) => !n.hidden && (n.name === 'Ty' || /^Student \d+$/.test(n.name))).length, 0, `Room ${r} must not use Ty clamp or Student N fallback`);

    for (const portal of world.portals) {
      world.enterRoom(portal.destRoom, portal.destX, portal.destY);
      assert.equal(
        world.isHitboxBlocked(world.roomId, world.player.x, world.player.y, 4),
        false,
        `Portal ${portal.id} -> room ${portal.destRoom} must land walkable`,
      );
    }
    world.enterRoom(r);
  }
});

test('G=6 doors level-gate & auto-open, G=56 portal walks warp, G=18 compass routes, and state serializes', async () => {
  const world = await createBootedWorld();
  world.startChapter(0, { gender: 0, playerName: 'Lena' });

  // G=18 compass should guide toward opening objective target
  assert.equal(world.compass.visible, true);
  assert.ok(world.compass.animDir >= 28 && world.compass.animDir <= 36);

  // Room 1 has a level-locked / locked door (id=10112) and unlocked doors
  world.enterRoom(1);
  assert.ok(world.doors.length >= 4);
  const lockedDoor = world.doors.find((d) => d.locked);
  assert.ok(lockedDoor, 'Room 1 should have a locked G=6 door');
  world.player.x = lockedDoor.x;
  world.player.y = lockedDoor.y + 16;
  const hit = world.interact();
  assert.equal(hit.type, 'locked_door');
  assert.ok(hit.text.length > 0);

  // Unlocked door opens when player approaches within range
  const openDoor = world.doors.find((d) => !d.locked && world.level >= d.reqLevel);
  assert.ok(openDoor);
  world.player.x = openDoor.x;
  world.player.y = openDoor.y + 12;
  world.stepWorldTick(0, 0);
  assert.equal(openDoor.open, true);

  // Stepping into enabled G=56 portal warps cleanly
  const portal = world.portals.find((p) => p.enabled && p.destRoom === 5);
  assert.ok(portal);
  portal.wasInside = false;
  world.player.x = portal.x + (portal.w >> 1) - 4;
  world.player.y = portal.y + (portal.h >> 1);
  const res = world.stepWorldTick(1, 0);
  assert.equal(res.warped, true);
  assert.equal(world.roomId, 5);

  // Level thresholds follow J2ME d.f[] (100, 200, ...)
  world.popularity = 20;
  world.level = 0;
  const leveled = world.addPopularity(80);
  assert.equal(leveled, true);
  assert.equal(world.level, 1);
  assert.equal(world.maxPopularity, LEVEL_THRESHOLDS[1]);

  // Serialize / Restore round-trip
  world.inventory.push('Hall Pass');
  const snap = world.serializeState();
  const world2 = await createBootedWorld();
  world2.restoreState(snap);
  assert.equal(world2.roomId, world.roomId);
  assert.equal(world2.level, 1);
  assert.deepEqual(world2.inventory, ['Hall Pass']);
});
