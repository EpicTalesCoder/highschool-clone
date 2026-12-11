import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import { loadAllPacks, getBankString, resolveGameString } from '../pack-loader.js';
import { loadOriginalFonts } from '../font-original.js';
import { HighschoolAudioEngine } from '../highschool-audio.js';
import { DialogueVM, loadDiaBank } from '../dialogue-vm.js';
import { WorldEngine, CHAPTERS, CONVERSATION_LIST, YEARBOOK_COUNT } from '../world-engine.js';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const PACK_DIR = path.resolve(__dirname, '../assets/packs');

async function loadRawPacks() {
  return loadAllPacks(PACK_DIR, async (name) => fs.readFileSync(path.join(PACK_DIR, name)));
}

test('EN/EN.1 UTF-8 string banks and gender/protagonist tokens decode accurately', async () => {
  const raw = await loadRawPacks();
  const world = new WorldEngine();
  world.initFromRawPacks(raw);

  assert.equal(getBankString(world.banks, 0), 'SELECT');
  assert.equal(getBankString(world.banks, 155), 'First Day');
  assert.equal(getBankString(world.banks, 559), 'Ben');
  assert.equal(getBankString(world.banks, 560), 'Lena');

  // Gender branch + protagonist name token
  const fem = resolveGameString('\\{Queen|King} %l & %b', { gender: 0, playerName: 'Maya' });
  assert.equal(fem, 'Queen Maya & Ben');
  const male = resolveGameString('\\{Queen|King} %l & %b', { gender: 1, playerName: 'Alex' });
  assert.equal(male, 'King Lena & Alex');
});

test('OriginalFont (/2) decodes LUT, BSprites, wraps text, and supports NFD Vietnamese diacritics', async () => {
  const raw = await loadRawPacks();
  const fonts = loadOriginalFonts(raw['2']);

  assert.ok(fonts.small.charHeight >= 6);
  assert.ok(fonts.small.lineStep >= 6);
  assert.ok(fonts.small.lookupFrame(65) > 0);

  const wAscii = fonts.small.measureWidth('High School');
  const wViet = fonts.small.measureWidth('Học sinh Đắk Lắk');
  assert.ok(wAscii > 30);
  assert.ok(wViet > 30);

  const wrapped = fonts.small.wrapText('Chào mừng bạn đến trường Greenfield High School!', 90);
  assert.ok(wrapped.length >= 2);
});

test('HighschoolAudioEngine loads /4 WAV slot 9 and all 6 MIDI slots', async () => {
  const raw = await loadRawPacks();
  const audio = new HighschoolAudioEngine();
  audio.loadFromPack(raw['4']);

  assert.equal(audio.tracks.get(9)?.kind, 'wav');
  for (const id of [0, 1, 2, 3, 11, 14]) {
    const tr = audio.tracks.get(id);
    assert.equal(tr?.kind, 'midi', `Track ${id} should be MIDI`);
    assert.ok(tr.seq.notes.length > 0, `MIDI track ${id} should contain notes`);
  }
});

test('All 13 non-empty /DIA encounters parse and play to completion with Best choices', async () => {
  const raw = await loadRawPacks();
  const world = new WorldEngine();
  world.initFromRawPacks(raw);
  const diaBank = loadDiaBank(raw['DIA']);
  const expectedIds = CONVERSATION_LIST.map((c) => c.diaId);

  for (const id of expectedIds) {
    assert.ok(diaBank.has(id), `Expected playable DIA[${id}]`);
    const vm = new DialogueVM();
    vm.loadBuffer(diaBank.get(id), { gender: 0, entryIndex: 0 });
    let guard = 0;
    let picks = 0;
    while (guard++ < 60) {
      const st = vm.getCurrentState(world.banks, (r) => world.strFromRaw(r));
      if (st.choices.length > 0) {
        let bestIdx = 0;
        for (let i = 1; i < st.choices.length; i++) {
          if (st.choices[i].delta > st.choices[bestIdx].delta) bestIdx = i;
        }
        vm.choose(bestIdx);
        picks++;
      } else if (!vm.step()) {
        break;
      }
    }
    const end = vm.getCurrentState(world.banks, (r) => world.strFromRaw(r));
    assert.ok(picks >= 2, `DIA[${id}] expected >=2 choices`);
    assert.equal(end.won, true, `DIA[${id}] should win with Best choices`);
  }
});

test('All 8 campus rooms, 5 modular CHARACTERS, and 12 Yearbook profiles decode', async () => {
  const raw = await loadRawPacks();
  const world = new WorldEngine();
  world.initFromRawPacks(raw);

  assert.equal(world.rooms.size, 8);
  assert.equal(world.charSprites.size, 5);
  assert.ok(world.tilesets.has(0));
  assert.ok(world.tilesets.has(1));
  assert.ok(world.tilesets.has(4));

  for (let r = 1; r <= 8; r++) {
    const rm = world.rooms.get(r);
    assert.ok(rm.w > 0 && rm.h > 0);
    const mm = world.getMinimapColors(r);
    assert.equal(mm.length, rm.w * rm.h);
  }

  for (let i = 0; i < YEARBOOK_COUNT; i++) {
    const prof = world.getYearbookProfile(i);
    assert.ok(prof.name.length > 0, `Yearbook[${i}] should have name`);
    assert.ok(prof.quote.length > 0, `Yearbook[${i}] should have quote`);
  }

  assert.equal(CHAPTERS.length, 12);
});
