// Port of d.java, g.java & f.java:940-10451 (Tilemaps, collision nibbles, modular characters, NPCs, portals, yearbook, minimap)
import {
  VIEW_W, VIEW_H, HUD_H, GAME_VIEW_H,
  u8, u16LE, s16LE, argbIntToCss, lerpCoordRound,
} from './midp-graphics.js';
import { BSprite } from './bsprite-loader.js';
import {
  parseGameloftPack, decodeStringBanks, getBankString, resolveGameString,
} from './pack-loader.js';
import { DialogueVM, loadDiaBank } from './dialogue-vm.js';

export const ROOM_COUNT = 8; // /32..39 (rooms 1..8)
export const TILESET_FOR_ROOM = [-1, 0, 0, 4, 0, 1, 0, 0, 2, 1]; // f.java:388 S[]
export const MM_PACK_NAMES = ['', '', 'SKINNYGUY_MM', 'SKINNYGIRL_MM', 'CHUBBYGIRL_MM', 'STRONGGUY_MM', 'GIANTGUY_MM'];

export const ROOM_NAMES = {
  1: { en: 'Locker Hall', vi: 'Hành lang tủ đồ' },
  2: { en: 'Cafeteria', vi: 'Căn tin' },
  3: { en: 'Classroom', vi: 'Phòng học' },
  4: { en: 'Gymnasium', vi: 'Nhà thể chất' },
  5: { en: 'Main Corridor', vi: 'Sảnh chính' },
  6: { en: 'Courtyard', vi: 'Sân trường' },
  7: { en: 'Girls / Boys Wing', vi: 'Khu phòng riêng' },
  8: { en: 'Prom Hall', vi: 'Hội trường Prom' },
};

export const CHAPTERS = [
  { id: 11, titleGid: 155, introGid: 519, pack: '51', room: 5, diaIds: [0, 1, 22, 2], startTile: { x: 260, y: 240 } },
  { id: 12, titleGid: 157, introGid: 520, pack: '52', room: 3, diaIds: [5, 15], startTile: { x: 180, y: 210 } },
  { id: 13, titleGid: 159, introGid: 521, pack: '51', room: 2, diaIds: [13, 14], startTile: { x: 160, y: 210 } },
  { id: 14, titleGid: 161, introGid: 522, pack: '52', room: 6, diaIds: [16, 15], startTile: { x: 210, y: 210 } },
  { id: 15, titleGid: 163, introGid: 523, pack: '55', room: 1, diaIds: [13, 16, 14], startTile: { x: 170, y: 220 } },
  { id: 16, titleGid: 165, introGid: 524, pack: '56', room: 7, diaIds: [17, 20, 19, 18], startTile: { x: 150, y: 180 } },
];

export const CONVERSATION_LIST = [
  { diaId: 0, titleEn: 'First Day — locker wing', titleVi: 'Ngày đầu — dãy tủ đồ', npcIdx: 1 },
  { diaId: 1, titleEn: 'Courtyard Icebreaker', titleVi: 'Làm quen sân trường', npcIdx: 2 },
  { diaId: 2, titleEn: 'Cafeteria Table Invite', titleVi: 'Lời mời ở căn tin', npcIdx: 3 },
  { diaId: 5, titleEn: 'Soda Machine Showdown', titleVi: 'Chạm trán máy nước', npcIdx: 4 },
  { diaId: 13, titleEn: 'V.I.P. Rumor Mill', titleVi: 'Tin đồn nhóm V.I.P.', npcIdx: 5 },
  { diaId: 14, titleEn: 'Popularity Secrets', titleVi: 'Bí quyết nổi tiếng', npcIdx: 6 },
  { diaId: 15, titleEn: 'The Magic Word', titleVi: 'Mật khẩu bí mật', npcIdx: 9 },
  { diaId: 16, titleEn: 'Party Crowd Charm', titleVi: 'Thu hút giữa buổi tiệc', npcIdx: 10 },
  { diaId: 17, titleEn: 'Prom Date Spark', titleVi: 'Rung động trước Prom', npcIdx: 11 },
  { diaId: 18, titleEn: 'Fashionably Late', titleVi: 'Đến trễ có duyên', npcIdx: 12 },
  { diaId: 19, titleEn: 'Slow Dance Moment', titleVi: 'Điệu nhảy lãng mạn', npcIdx: 1 },
  { diaId: 20, titleEn: 'Starry Night Confession', titleVi: 'Tỏ tình Đêm Đầy Sao', npcIdx: 2 },
  { diaId: 22, titleEn: 'Hallway Collision', titleVi: 'Va chạm ở hành lang', npcIdx: 3 },
];

export const YEARBOOK_COUNT = 12; // indices 0..11 -> EN[1128 + idx*7 .. +6]

/**
 * Port of d.java:2113-2287 (character archetype palette index by variant)
 */
export function getCharacterPalette(archetype, variant) {
  switch (archetype) {
    case 2:
      if ([1, 14, 28].includes(variant)) return 1;
      if ([2, 15, 16, 29].includes(variant)) return 2;
      if ([3, 5, 9, 17, 19, 21, 23, 25, 30, 32, 34, 36].includes(variant)) return 5;
      if ([4, 6, 7, 8, 10, 18, 20, 22, 24, 26, 31, 33, 35, 37].includes(variant)) return 6;
      if ([11, 38, 42, 46].includes(variant)) return 3;
      if ([12, 13, 43, 44, 49].includes(variant)) return 4;
      return 0;
    case 3:
      if ([0, 27, 45, 47, 49].includes(variant)) return 8;
      if ([1, 15, 29].includes(variant)) return 0;
      if ([2, 16, 17, 30].includes(variant)) return 1;
      if ([3, 18, 31].includes(variant)) return 2;
      if ([4, 19, 32].includes(variant)) return 3;
      if ([5, 7, 9, 11, 20, 22, 24, 26, 33, 35, 37, 39, 50].includes(variant)) return 4;
      if ([6, 8, 10, 21, 23, 25, 34, 36, 38, 51].includes(variant)) return 5;
      if ([12, 28, 46, 48].includes(variant)) return 7;
      if ([13, 14, 40, 41, 42, 43, 44, 52, 53].includes(variant)) return 6;
      return 0;
    case 4:
      return [0, 4].includes(variant) ? 0 : 1;
    case 5:
      if ([0, 14, 21].includes(variant)) return 1;
      if ([1, 15, 22].includes(variant)) return 2;
      return 0;
    case 6:
      return [0, 2].includes(variant) ? 1 : 0;
    default:
      return 0;
  }
}

/**
 * Port of d.java:1939-2111 (MM table index lookup per archetype & variant)
 */
export function getMmEntryIndex(archetype, variant) {
  switch (archetype) {
    case 2:
      if (variant === 8 || variant === 35) return 3;
      if (variant === 22) return 17;
      if (variant === 23) return 20;
      if (variant === 26) return 25;
      if (variant === 27 || variant === 47 || variant === 48) return 0;
      if (variant >= 28 && variant <= 34) return variant - 27;
      if (variant >= 36 && variant <= 38) return variant - 27;
      if (variant === 45) return 41;
      if (variant === 46) return 42;
      if (variant === 49) return 12;
      return variant;
    case 3:
      if (variant === 27) return 0;
      if (variant === 28) return 12;
      if (variant >= 29 && variant <= 39) return variant - 28;
      if (variant === 47 || variant === 49) return 45;
      if (variant === 48) return 46;
      if (variant === 50) return 8;
      if (variant === 51) return 10;
      if (variant === 52) return 13;
      if (variant === 53) return 14;
      return variant;
    case 4:
      return (variant === 7 || variant === 8) ? 1 : variant;
    case 5:
      if (variant === 21) return 0;
      if (variant === 22) return 1;
      if (variant === 23) return 2;
      if (variant === 24) return 3;
      if (variant === 25) return 4;
      if (variant === 26) return 5;
      if (variant === 27) return 6;
      if (variant === 28) return 7;
      if (variant === 29) return 8;
      if (variant === 30) return 9;
      if (variant === 31) return 10;
      if (variant === 32) return 11;
      if (variant === 33) return 19;
      return variant;
    case 6:
      return variant === 2 ? 0 : variant;
    default:
      return variant;
  }
}

/** Port of f.java:7586-7609 collision nibble mapping */
export function mapCollisionNibble(nibble) {
  switch (nibble) {
    case 4:
    case 5:
      return 8; // overdraw layer
    case 8:
      return 9; // solid wall + overdraw
    case 12:
    case 13:
      return 1; // solid wall
    default:
      return 0;
  }
}

function parseEntityStream(bytes) {
  const entities = [];
  let p = 0;
  let currentZone = -1;
  while (p < bytes.length) {
    const type = bytes[p++];
    if (type >= 101) {
      if (type === 101) p += 2;
      const len = bytes[p++];
      p += type === 101 ? len : len * 2;
      continue;
    }
    if (p + 8 > bytes.length) break;
    const id = s16LE(bytes, p); p += 2;
    const x = s16LE(bytes, p); p += 2;
    const y = s16LE(bytes, p); p += 2;
    const nArgs = s16LE(bytes, p); p += 2;
    const args = [];
    for (let i = 0; i < nArgs && p + 2 <= bytes.length; i++) {
      args.push(s16LE(bytes, p));
      p += 2;
    }
    if (type === 21 && args.length >= 1) {
      // Room zone marker in episode packs (/51..56): args[0] = room cn
      currentZone = args[0];
    }
    entities.push({ type, id, x, y, args, zone: currentZone });
  }
  return entities;
}

export class WorldEngine {
  constructor() {
    this.banks = new Map();
    this.diaBank = new Map();
    this.diaVm = new DialogueVM();

    this.tilesets = new Map();     // idx 0, 1, 4 -> BSprite
    this.uiSprites = new Map();    // idx -> BSprite from /6
    this.splashSprite = null;      // /5[0]
    this.titleCoverBytes = null;   // /3[0] PNG
    this.titleCoverImage = null;   // HTMLImageElement in browser

    this.charSprites = new Map();  // archetype 2..6 -> BSprite
    this.mmEntries = new Map();    // archetype 2..6 -> Uint8Array[]

    this.rooms = new Map();        // roomId 1..8 -> { w, h, tiles, flags, colMap, tilesetIdx, props, portals, bounds, rawNpcs }

    // Active game/campaign state
    this.gender = 0; // 0 = Lena, 1 = Ben
    this.playerName = 'Lena';
    this.chapterIdx = 0; // index into CHAPTERS
    this.roomId = 5;
    this.level = 0; // d.Z -> title 1684 + level
    this.xp = 0;
    this.popularity = 20;
    this.maxPopularity = 200;

    // Player coordinates (fixed integer pixel space + previous tick for 60fps lerp)
    this.player = {
      x: 260,
      y: 260,
      prevX: 260,
      prevY: 260,
      interpValid: false,
      dir: 2, // 0=down, 1=up, 2=left, 3=right
      walking: false,
      animFrame: 0,
      animTimer: 0,
      archetype: 3, // 3=SKINNYGIRL (Lena), 2=SKINNYGUY (Ben)
      variant: 0,
    };

    this.cam = { x: 0, y: 0, prevX: 0, prevY: 0, interpValid: false };

    // Active room actors & collectibles
    this.npcs = [];
    this.collectibles = [];
    this.activePortals = [];
    this.roomProps = [];
    this.inventory = [];
    this.completedDia = new Set();
    this.objectives = [];

    // Active Flirt / Dialogue / Toast state
    this.activeNpc = null;
    this.activeDiaId = -1;
    this.activeDiaState = null;
    this.flirtStats = { best: 0, good: 0, bad: 0, lastQuality: null, lastDelta: 0, timerMs: 0 };
    this.speech = { speaker: '', text: '', pages: [], pageIdx: 0 };
    this.toast = { text: '', timerMs: 0 };
    this.minimapCache = new Map();
  }

  /** Decode all binary packs needed for world, characters, tilesets, dialogues, and /EN strings. */
  initFromRawPacks(rawPacks) {
    this.banks = decodeStringBanks(rawPacks['EN'], rawPacks['EN.1']);
    this.diaBank = loadDiaBank(rawPacks['DIA']);

    // /3[0] Cover PNG
    const p3 = parseGameloftPack(rawPacks['3'], null, { stripTypeTag: true });
    if (p3[0] && p3[0].data.length > 0) {
      this.titleCoverBytes = p3[0].data;
      if (typeof Blob !== 'undefined' && typeof URL !== 'undefined' && typeof Image !== 'undefined') {
        const blob = new Blob([this.titleCoverBytes], { type: 'image/png' });
        const url = URL.createObjectURL(blob);
        const img = new Image();
        img.src = url;
        this.titleCoverImage = img;
      }
    }

    // /5[0] Gameloft splash BSprite
    const p5 = parseGameloftPack(rawPacks['5'], null, { stripTypeTag: true });
    if (p5[0] && p5[0].data.length > 0) {
      this.splashSprite = new BSprite(p5[0].data, 5);
    }

    // /6 UI & prop sprites
    const p6 = parseGameloftPack(rawPacks['6'], null, { stripTypeTag: true });
    for (let i = 0; i < p6.length; i++) {
      const d = p6[i]?.data;
      if (d && d.length >= 4 && (d[0] | (d[1] << 8)) === 0x05df) {
        this.uiSprites.set(i, new BSprite(d, i));
      }
    }

    // /TILESETS
    const pTile = parseGameloftPack(rawPacks['TILESETS'], null, { stripTypeTag: true });
    for (let i = 0; i < pTile.length; i++) {
      const d = pTile[i]?.data;
      if (d && d.length >= 4 && (d[0] | (d[1] << 8)) === 0x05df) {
        this.tilesets.set(i, new BSprite(d, i));
      }
    }

    // CHARACTERS + *_MM
    const pChars = parseGameloftPack(rawPacks['CHARACTERS'], rawPacks['CHARACTERS.1'], { stripTypeTag: true });
    for (let arch = 2; arch <= 6; arch++) {
      const d = pChars[arch]?.data;
      if (d && d.length >= 4 && (d[0] | (d[1] << 8)) === 0x05df) {
        this.charSprites.set(arch, new BSprite(d, arch));
      }
      const mmRaw = rawPacks[MM_PACK_NAMES[arch]];
      if (mmRaw) {
        const mmParsed = parseGameloftPack(mmRaw, null, { stripTypeTag: true });
        this.mmEntries.set(arch, mmParsed.map((e) => e.data));
      }
    }

    // Rooms 1..8 (/32..39 + /41..47, 49)
    const objPackByRoom = [null, '41', '42', '43', '44', '45', '46', '47', '49'];
    for (let r = 1; r <= ROOM_COUNT; r++) {
      const mapPack = parseGameloftPack(rawPacks[String(31 + r)], null, { stripTypeTag: true });
      const dim = mapPack[0]?.data;
      const tiles = mapPack[1]?.data || new Uint8Array(0);
      const flags = mapPack[2]?.data || new Uint8Array(tiles.length);
      const w = dim && dim.length >= 4 ? u16LE(dim, 0) : 0;
      const h = dim && dim.length >= 4 ? u16LE(dim, 2) : 0;

      const objName = objPackByRoom[r];
      const objPack = parseGameloftPack(rawPacks[objName], null, { stripTypeTag: true });
      const entities = objPack[0]?.data ? parseEntityStream(objPack[0].data) : [];
      const nibbleBytes = objPack[1]?.data || new Uint8Array(0);
      const nibbles = new Uint8Array(nibbleBytes.length * 2);
      for (let i = 0; i < nibbleBytes.length; i++) {
        nibbles[i * 2] = (nibbleBytes[i] >> 4) & 0x0f;
        nibbles[i * 2 + 1] = nibbleBytes[i] & 0x0f;
      }

      const colMap = new Uint8Array(w * h);
      for (let ty = 0; ty < h; ty++) {
        for (let tx = 0; tx < w; tx++) {
          const tileId = tiles[ty * w + tx] ?? 255;
          colMap[ty * w + tx] = tileId < nibbles.length ? mapCollisionNibble(nibbles[tileId]) : 0;
        }
      }

      const props = [];
      const portals = [];
      const bounds = [];
      const rawNpcs = [];

      for (const ent of entities) {
        if (ent.type === 16 || ent.type === 17) {
          props.push({
            id: ent.id,
            animated: ent.type === 17,
            x: ent.x,
            y: ent.y + (ent.args[7] || 0),
            rawY: ent.y,
            spriteIdx: ent.args[1] ?? 6,
            frameOrAnim: ent.args[2] ?? 0,
            overdraw: (ent.args[4] ?? 0) > 100 || (ent.args[10] ?? 0) === 1,
          });
        } else if (ent.type === 56) {
          portals.push({
            id: ent.id,
            x: ent.x,
            y: ent.y,
            w: Math.max(16, ent.args[1] || 36),
            h: Math.max(16, ent.args[2] || 24),
            destRoom: ent.args[3] || 5,
            destX: ent.args[4] || 180,
            destY: ent.args[5] || 220,
          });
        } else if (ent.type === 52) {
          bounds.push({
            x: ent.x,
            y: ent.y,
            w: ent.args[0] || w * 12,
            h: ent.args[1] || h * 12,
          });
        } else if (ent.type === 4) {
          rawNpcs.push(ent);
        }
      }

      let tsIdx = TILESET_FOR_ROOM[r] ?? 0;
      if (!this.tilesets.has(tsIdx)) tsIdx = 0;

      this.rooms.set(r, {
        id: r,
        w,
        h,
        pxW: w * 12,
        pxH: h * 12,
        tiles,
        flags,
        colMap,
        tilesetIdx: tsIdx,
        props,
        portals,
        bounds,
        rawNpcs,
      });
    }

    // Also harvest chapter NPCs from /51, /52, /55, /56
    this.chapterScripts = new Map();
    for (const packName of ['51', '52', '55', '56']) {
      if (!rawPacks[packName]) continue;
      const pk = parseGameloftPack(rawPacks[packName], null, { stripTypeTag: true });
      const ents = pk[0]?.data ? parseEntityStream(pk[0].data) : [];
      this.chapterScripts.set(packName, ents);
    }
  }

  str(gid, params = null) {
    const raw = getBankString(this.banks, gid);
    return resolveGameString(raw, {
      gender: this.gender,
      playerName: this.playerName,
      counters: [this.popularity, this.level + 1, this.chapterIdx + 1, this.completedDia.size, 0, 0, 0],
      params,
    });
  }

  getYearbookProfile(idx) {
    const base = 1128 + idx * 7;
    return {
      idx,
      name: this.str(base),
      nickname: this.str(base + 1),
      role: this.str(base + 2),
      scoop: this.str(base + 3),
      loves: this.str(base + 4),
      hates: this.str(base + 5),
      quote: this.str(base + 6),
    };
  }

  getCharacterSprite(archetype, variant = 0) {
    const base = this.charSprites.get(archetype) || this.charSprites.get(3);
    if (!base) return null;
    const pal = getCharacterPalette(archetype, variant);
    base.setPalette(Math.min(pal, Math.max(0, base.nPalettes - 1)));
    const mmIdx = getMmEntryIndex(archetype, variant);
    const mmList = this.mmEntries.get(archetype);
    if (mmList && mmList[mmIdx] && mmList[mmIdx].length > 0) {
      base.setModuleMap(0, mmList[mmIdx]);
      base.curModuleMap = 0;
    } else {
      base.curModuleMap = -1;
    }
    return base;
  }

  /** Port of f.java:10377-10451 — 3×3px color buffer per room from real tileset modules. */
  getMinimapColors(roomId) {
    if (this.minimapCache.has(roomId)) return this.minimapCache.get(roomId);
    const room = this.rooms.get(roomId);
    const ts = room ? this.tilesets.get(room.tilesetIdx) : null;
    if (!room || !ts) return null;

    const paletteAvg = new Map();
    const out = new Array(room.w * room.h);
    for (let i = 0; i < out.length; i++) {
      const fid = room.tiles[i];
      if (fid === 255 || fid >= ts.frames.length) {
        out[i] = '#141826';
        continue;
      }
      if (!paletteAvg.has(fid)) {
        const modId = ts.fmodules[ts.frames[fid].firstFm]?.modIdLo ?? 0;
        const argb = ts.decodeModuleARGB(modId, 0);
        if (argb && argb.length > 0) {
          let r = 0, g = 0, b = 0;
          for (let p = 0; p < argb.length; p++) {
            r += (argb[p] >> 16) & 0xff;
            g += (argb[p] >> 8) & 0xff;
            b += argb[p] & 0xff;
          }
          const n = argb.length;
          paletteAvg.set(fid, `rgb(${(r / n) | 0},${(g / n) | 0},${(b / n) | 0})`);
        } else {
          paletteAvg.set(fid, '#303850');
        }
      }
      out[i] = paletteAvg.get(fid);
    }
    this.minimapCache.set(roomId, out);
    return out;
  }

  startChapter(chapterIdx, { gender = this.gender, playerName = this.playerName } = {}) {
    this.gender = gender | 0;
    this.playerName = playerName || (this.gender === 0 ? 'Lena' : 'Ben');
    this.chapterIdx = Math.max(0, Math.min(CHAPTERS.length - 1, chapterIdx));
    const ch = CHAPTERS[this.chapterIdx];
    this.player.archetype = this.gender === 0 ? 3 : 2;
    this.player.variant = 0;

    this.objectives = ch.diaIds.map((dId, i) => ({
      diaId: dId,
      label: CONVERSATION_LIST.find((c) => c.diaId === dId)?.titleEn || `Encounter #${dId}`,
      done: this.completedDia.has(dId),
      order: i,
    }));

    this.enterRoom(ch.room, null, null);
  }

  /** Place player safely on a walkable tile near target point in `roomId`. */
  enterRoom(roomId, targetX = null, targetY = null) {
    const rid = this.rooms.has(roomId) ? roomId : 5;
    this.roomId = rid;
    const room = this.rooms.get(rid);
    const ch = CHAPTERS[this.chapterIdx] || CHAPTERS[0];

    let sx = targetX ?? Math.floor(room.pxW / 2);
    let sy = targetY ?? Math.floor(room.pxH / 2);
    if (targetX === null && rid === ch.room) {
      sx = ch.startTile.x;
      sy = ch.startTile.y;
    }

    const safe = this.findNearestWalkable(rid, sx, sy);
    this.player.x = safe.x;
    this.player.y = safe.y;
    this.player.prevX = safe.x;
    this.player.prevY = safe.y;
    this.player.interpValid = false; // Zero ghosting across room transitions

    this._populateRoomEntities(room, ch);
    this.updateCamera(true);
  }

  _populateRoomEntities(room, ch) {
    this.npcs = [];
    const ents = this.chapterScripts?.get(ch.pack) || [];
    const chNpcs = ents.filter((e) => e.type === 4 && e.zone === room.id);
    const src = chNpcs.length > 0 ? chNpcs : room.rawNpcs;

    // Assign cast archetypes & real /DIA encounters cleanly to NPCs in room
    const defaultArchetypes = [3, 2, 4, 5, 6];
    let diaCursor = 0;
    const count = Math.max(Math.min(src.length, 6), src.length === 0 ? 2 : 0);

    for (let i = 0; i < count; i++) {
      const raw = src[i];
      let arch = 3;
      let variant = 0;
      let castId = (i + 1) % 12;
      let nx = raw ? raw.x : Math.floor(room.pxW * (0.35 + i * 0.25));
      let ny = raw ? raw.y : Math.floor(room.pxH * 0.5);

      if (raw && raw.args.length >= 14) {
        const useMale = this.gender === 1 && raw.args[7] !== -1;
        arch = useMale ? raw.args[5] : raw.args[0];
        if (arch < 2 || arch > 6) arch = defaultArchetypes[i % defaultArchetypes.length];
        variant = Math.max(0, useMale ? raw.args[7] : raw.args[2]);
        castId = Math.max(1, (useMale ? raw.args[8] : raw.args[3]) || ((i + 1) % 12));
      } else {
        arch = defaultArchetypes[i % defaultArchetypes.length];
        variant = (i * 3) % 12;
      }

      const safePos = this.findNearestWalkable(room.id, nx, ny);
      const assignedDia = ch.diaIds[diaCursor % ch.diaIds.length];
      diaCursor++;

      const nameGid = 563 + Math.min(12, Math.max(0, castId));
      this.npcs.push({
        id: raw ? raw.id : 900 + i,
        name: this.str(nameGid) || `Student ${i + 1}`,
        castIdx: castId % YEARBOOK_COUNT,
        archetype: arch,
        variant,
        x: safePos.x,
        y: safePos.y,
        dir: i % 2 === 0 ? 0 : 2,
        diaId: assignedDia,
        flirted: this.completedDia.has(assignedDia),
        patrolSeed: i * 17,
      });
    }

    // Spawn 2 collectible popularity hearts/items per room on walkable spots
    this.collectibles = [];
    for (let k = 0; k < 2; k++) {
      const cx = Math.floor(room.pxW * (0.28 + k * 0.44));
      const cy = Math.floor(room.pxH * (0.42 + k * 0.18));
      const pos = this.findNearestWalkable(room.id, cx, cy);
      this.collectibles.push({
        id: `${room.id}:${k}`,
        x: pos.x,
        y: pos.y,
        collected: false,
        itemName: k === 0 ? 'Popularity Star' : 'Love Note',
      });
    }

    this.roomProps = room.props;
    this.activePortals = room.portals;
  }

  isTileBlocked(roomId, tx, ty) {
    const room = this.rooms.get(roomId);
    if (!room) return true;
    if (tx <= 0 || tx >= room.w - 1 || ty <= 0 || ty >= room.h - 1) return true;
    return (room.colMap[ty * room.w + tx] & 7) !== 0;
  }

  isPixelBlocked(roomId, px, py) {
    const tx = Math.floor(px / 12);
    const ty = Math.floor(py / 12);
    return this.isTileBlocked(roomId, tx, ty);
  }

  findNearestWalkable(roomId, px, py) {
    const room = this.rooms.get(roomId);
    if (!room) return { x: 100, y: 100 };
    const startTx = Math.max(2, Math.min(room.w - 3, Math.floor(px / 12)));
    const startTy = Math.max(2, Math.min(room.h - 3, Math.floor(py / 12)));
    if (!this.isTileBlocked(roomId, startTx, startTy)) {
      return { x: startTx * 12 + 6, y: startTy * 12 + 6 };
    }
    for (let r = 1; r < Math.max(room.w, room.h); r++) {
      for (let dy = -r; dy <= r; dy++) {
        for (let dx = -r; dx <= r; dx++) {
          const tx = startTx + dx;
          const ty = startTy + dy;
          if (!this.isTileBlocked(roomId, tx, ty)) {
            return { x: tx * 12 + 6, y: ty * 12 + 6 };
          }
        }
      }
    }
    return { x: Math.floor(room.pxW / 2), y: Math.floor(room.pxH / 2) };
  }

  /** Step player movement + animation + portal checks + collectibles (1 J2ME 66ms tick). */
  stepWorldTick(dx, dy) {
    const p = this.player;
    p.prevX = p.x;
    p.prevY = p.y;
    p.interpValid = true;

    const speed = 4;
    let moved = false;
    if (dx !== 0 || dy !== 0) {
      if (Math.abs(dx) >= Math.abs(dy)) {
        p.dir = dx < 0 ? 2 : 3;
      } else {
        p.dir = dy < 0 ? 1 : 0;
      }
      const nx = p.x + dx * speed;
      const ny = p.y + dy * speed;
      if (!this.isPixelBlocked(this.roomId, nx, p.y)) {
        p.x = nx;
        moved = true;
      }
      if (!this.isPixelBlocked(this.roomId, p.x, ny)) {
        p.y = ny;
        moved = true;
      }
    }
    p.walking = moved;
    p.animTimer += 66;
    if (p.animTimer >= 180) {
      p.animTimer = 0;
      p.animFrame = (p.animFrame + 1) % 4;
    }

    // Check collectibles pickup
    for (const c of this.collectibles) {
      if (!c.collected && Math.hypot(p.x - c.x, p.y - c.y) <= 18) {
        c.collected = true;
        this.inventory.push(c.itemName);
        this.addPopularity(15);
        this.showToast(`+15 ★ ${c.itemName}`);
      }
    }

    // Check portal transitions
    for (const portal of this.activePortals) {
      if (
        p.x >= portal.x && p.x <= portal.x + portal.w &&
        p.y >= portal.y && p.y <= portal.y + portal.h
      ) {
        if (this.rooms.has(portal.destRoom)) {
          this.enterRoom(portal.destRoom, portal.destX, portal.destY);
          const rName = ROOM_NAMES[this.roomId]?.en || `Room ${this.roomId}`;
          this.showToast(rName);
          return { warped: true, roomId: this.roomId };
        }
      }
    }

    this.updateCamera(false);
    if (this.toast.timerMs > 0) this.toast.timerMs = Math.max(0, this.toast.timerMs - 66);
    if (this.flirtStats.timerMs > 0) this.flirtStats.timerMs = Math.max(0, this.flirtStats.timerMs - 66);
    return { warped: false, roomId: this.roomId };
  }

  updateCamera(snap = false) {
    const room = this.rooms.get(this.roomId);
    if (!room) return;
    this.cam.prevX = this.cam.x;
    this.cam.prevY = this.cam.y;
    const maxCamX = Math.max(0, room.pxW - VIEW_W);
    const maxCamY = Math.max(0, room.pxH - GAME_VIEW_H);
    const tx = Math.max(0, Math.min(maxCamX, this.player.x - (VIEW_W >> 1)));
    const ty = Math.max(0, Math.min(maxCamY, this.player.y - (GAME_VIEW_H >> 1) - 10));
    this.cam.x = tx;
    this.cam.y = ty;
    if (snap) {
      this.cam.prevX = tx;
      this.cam.prevY = ty;
      this.cam.interpValid = false;
    } else {
      this.cam.interpValid = true;
    }
  }

  getInterpolatedPlayer(alpha) {
    if (!this.player.interpValid) return { x: this.player.x, y: this.player.y };
    return {
      x: lerpCoordRound(this.player.prevX, this.player.x, alpha),
      y: lerpCoordRound(this.player.prevY, this.player.y, alpha),
    };
  }

  getInterpolatedCamera(alpha) {
    if (!this.cam.interpValid) return { x: this.cam.x, y: this.cam.y };
    return {
      x: lerpCoordRound(this.cam.prevX, this.cam.x, alpha),
      y: lerpCoordRound(this.cam.prevY, this.cam.y, alpha),
    };
  }

  findNearbyNpc(maxDist = 32) {
    let best = null;
    let bestD = maxDist;
    for (const npc of this.npcs) {
      const d = Math.hypot(npc.x - this.player.x, npc.y - this.player.y);
      if (d < bestD) {
        bestD = d;
        best = npc;
      }
    }
    return best;
  }

  startDiaEncounter(diaId, npc = null) {
    const buf = this.diaBank.get(diaId);
    if (!buf) return false;
    this.activeNpc = npc;
    this.activeDiaId = diaId;
    this.flirtStats = { best: 0, good: 0, bad: 0, lastQuality: null, lastDelta: 0, timerMs: 0 };
    this.diaVm.loadBuffer(buf, { gender: this.gender, entryIndex: 0 });
    this.activeDiaState = this.diaVm.getCurrentState(this.banks, (s) => this.strFromRaw(s));
    return true;
  }

  strFromRaw(raw) {
    return resolveGameString(raw, {
      gender: this.gender,
      playerName: this.playerName,
      counters: [this.popularity, this.level + 1, this.chapterIdx + 1, this.completedDia.size, 0, 0, 0],
    });
  }

  advanceOrPickDia(choiceIdx = -1) {
    if (!this.activeDiaState) return { done: true, won: false };
    if (this.activeDiaState.choices.length > 0) {
      const idx = choiceIdx >= 0 ? choiceIdx : 0;
      const res = this.diaVm.choose(idx);
      if (res.ok) {
        if (res.quality === 'best') this.flirtStats.best++;
        else if (res.quality === 'good') this.flirtStats.good++;
        else this.flirtStats.bad++;
        this.flirtStats.lastQuality = res.quality;
        this.flirtStats.lastDelta = res.delta;
        this.flirtStats.timerMs = 1500;
      }
      this.activeDiaState = this.diaVm.getCurrentState(this.banks, (s) => this.strFromRaw(s));
      return { done: this.activeDiaState.finished, won: this.activeDiaState.won, picked: res };
    }
    const stepped = this.diaVm.step();
    this.activeDiaState = this.diaVm.getCurrentState(this.banks, (s) => this.strFromRaw(s));
    if (!stepped && this.activeDiaState.choices.length === 0) {
      const won = this.activeDiaState.won;
      if (won && this.activeDiaId >= 0) {
        this.completedDia.add(this.activeDiaId);
        if (this.activeNpc) this.activeNpc.flirted = true;
        for (const ob of this.objectives) {
          if (ob.diaId === this.activeDiaId) ob.done = true;
        }
        const leveled = this.addPopularity(35);
        return { done: true, won: true, leveled };
      }
      return { done: true, won };
    }
    return { done: false, won: this.activeDiaState.won };
  }

  addPopularity(amount) {
    const prevThreshold = (this.level + 1) * 50;
    this.popularity = Math.min(this.maxPopularity, this.popularity + amount);
    this.xp += amount;
    if (this.xp >= prevThreshold && this.level < 19) {
      this.level++;
      return true;
    }
    return false;
  }

  getLevelTitle() {
    return this.str(1684 + Math.min(19, this.level));
  }

  showToast(text, durationMs = 1800) {
    this.toast = { text, timerMs: durationMs };
  }
}
