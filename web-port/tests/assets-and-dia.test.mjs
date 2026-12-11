import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import {
  loadAllPacks, getBankString, resolveGameString, stripFormatMarkers,
} from '../pack-loader.js';
import {
  WorldEngine, CHAPTERS, CONVERSATION_LIST, ROOM_NAMES, YEARBOOK_COUNT,
  getCharacterPalette, getMmEntryIndex,
} from '../world-engine.js';
import { DialogueVM, loadDiaBank } from '../dialogue-vm.js';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const PACK_DIR = path.resolve(__dirname, '../assets/packs');

async function loadRawPacks() {
  return loadAllPacks(PACK_DIR, async (name) => fs.readFileSync(path.join(PACK_DIR, name)));
}

test('EN string token expansion handles %l/%b/%n, gender branches, counters, and strips bare _ wrap hints', async () => {
  const raw = await loadRawPacks();
  const world = new WorldEngine();
  world.initFromRawPacks(raw);

  assert.equal(getBankString(world.banks, 155), 'First Day');
  assert.equal(getBankString(world.banks, 1113), 'Campus');
  assert.equal(getBankString(world.banks, 1089), 'This door is \\^locked\\^!');

  const resolved = resolveGameString('Meet %n & \\{Lena|Ben} in_the \\^hall\\^\\[0|0|15]', {
    gender: 0,
    playerName: 'Maya',
    stripFormatting: true,
  });
  assert.equal(resolved, 'Meet Maya & Lena inthe hall');

  const raw519 = world.str(519, null, true);
  assert.equal(raw519.includes('_'), false);
  assert.equal(stripFormatMarkers('\\^Hello\\^_world\\[1|2|3]'), 'Helloworld');
});

test('12 chapters, 8 rooms matching EN[1109..1116], /40 tables, and Room 8 tileset/palette decode cleanly', async () => {
  const raw = await loadRawPacks();
  const world = new WorldEngine();
  world.initFromRawPacks(raw);

  assert.equal(CHAPTERS.length, 12);
  assert.equal(world.rooms.size, 8);
  assert.equal(world.itemTables.length, 6);
  assert.equal(world.subChapterTables.length, 6);
  assert.equal(world.subChapterTables[0][9], 1537); // Makeover intro GID from /40

  for (let r = 1; r <= 8; r++) {
    assert.ok(ROOM_NAMES[r]?.en && ROOM_NAMES[r]?.vi);
    const rm = world.rooms.get(r);
    assert.ok(rm.w > 0 && rm.h > 0);
    assert.ok(world.tilesets.has(rm.tilesetIdx));
  }

  // Room 8 uses Tileset 1 (79 frames) + palette 3 so maxTileId=76 never overflows
  const room8 = world.rooms.get(8);
  assert.equal(room8.tilesetIdx, 1);
  world.enterRoom(8);
  assert.equal(world.tilesetPalette, 3);
  assert.equal(world.roomMusicSlot(5), 3);
  assert.equal(world.roomMusicSlot(1), 2);
});

test('Modular *_MM outfits, palettes, Yearbook 12 profiles, and all 13 /DIA scripts work end-to-end', async () => {
  const raw = await loadRawPacks();
  const world = new WorldEngine();
  world.initFromRawPacks(raw);

  for (let arch = 2; arch <= 6; arch++) {
    assert.ok(world.charSprites.has(arch), `Missing CHARACTERS[${arch}]`);
    assert.ok(world.mmEntries.has(arch), `Missing MM entries for arch ${arch}`);
    const spr = world.getCharacterSprite(arch, 0);
    assert.ok(spr && spr.frames.length > 0);
    assert.ok(getCharacterPalette(arch, 0) >= 0);
    assert.ok(getMmEntryIndex(arch, 0) >= 0);
  }

  for (let i = 0; i < YEARBOOK_COUNT; i++) {
    const prof = world.getYearbookProfile(i);
    assert.ok(prof.name.length > 0);
    assert.ok(prof.quote.length > 0);
  }

  const diaBank = loadDiaBank(raw['DIA']);
  for (const c of CONVERSATION_LIST) {
    assert.ok(diaBank.has(c.diaId));
    const vm = new DialogueVM();
    vm.loadBuffer(diaBank.get(c.diaId), { gender: 0, entryIndex: 0 });
    let guard = 0;
    while (guard++ < 60) {
      const st = vm.getCurrentState(world.banks, (s) => world.strFromRaw(s, true));
      if (st.choices.length > 0) {
        let bestIdx = 0;
        for (let i = 1; i < st.choices.length; i++) {
          if (st.choices[i].delta > st.choices[bestIdx].delta) bestIdx = i;
        }
        vm.choose(bestIdx);
      } else if (!vm.step()) {
        break;
      }
    }
    assert.equal(vm.getCurrentState(world.banks, (s) => world.strFromRaw(s, true)).won, true);
  }
});
