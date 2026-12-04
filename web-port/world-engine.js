// Port of d.java, g.java & f.java:940-10451 (Tilemaps, collision nibbles, modular characters, NPCs, portals, yearbook, minimap)
import {
  VIEW_W, VIEW_H, HUD_H, GAME_VIEW_H,
  GAMEPLAY_VIEW_W, GAMEPLAY_VIEW_H, GAMEPLAY_WORLD_H,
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
      dir: 1, // d.java:2814-2827: 0=up, 1=down(front), 2=left, 3=right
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
      const rawPaths = [];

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
        } else if (ent.type === 20) {
          rawPaths.push(ent);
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
        rawPaths,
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

  _extractWalkableWaypoints(room, chPaths, idx, anchor) {
    const pts = [];
    const pathEnt = chPaths.length > 0 ? chPaths[idx % chPaths.length] : null;
    if (pathEnt && pathEnt.args && pathEnt.args.length >= 8) {
      for (let k = 0; k + 1 < pathEnt.args.length && k < 16; k += 4) {
        const wx = pathEnt.args[k];
        const wy = pathEnt.args[k + 1];
        if (wx > 12 && wy > 12 && wx < room.pxW - 12 && wy < room.pxH - 12) {
          pts.push(this.findNearestWalkable(room.id, wx, wy));
        }
      }
    }
    // Deduplicate identical points
    const uniq = [];
    for (const pt of pts) {
      if (!uniq.some((u) => Math.hypot(u.x - pt.x, u.y - pt.y) < 16)) uniq.push(pt);
    }
    if (uniq.length >= 2) return uniq;

    // Synthesize natural walkable corridor loop around anchor
    const offsets = idx % 2 === 0
      ? [[48, 0], [48, 36], [0, 36], [0, 0]]
      : [[-48, 0], [-48, -36], [0, -36], [0, 0]];
    const loop = [anchor];
    for (const [ox, oy] of offsets) {
      const candidate = this.findNearestWalkable(room.id, anchor.x + ox, anchor.y + oy);
      if (!loop.some((u) => Math.hypot(u.x - candidate.x, u.y - candidate.y) < 16)) {
        loop.push(candidate);
      }
    }
    return loop.length >= 2 ? loop : [anchor, this.findNearestWalkable(room.id, anchor.x + 36, anchor.y)];
  }

  _hasValidAnim(archetype, animId) {
    const spr = this.charSprites.get(archetype);
    if (!spr || animId < 0 || animId >= spr.anims.length) return false;
    const cnt = spr.getAFrameCount(animId);
    if (cnt <= 0) return false;
    const b = spr.computeAnimFrameBounds(animId, 0);
    return b.w > 0 && b.h > 0;
  }

  _pickValidAnim(archetype, candidates, fallback = 1) {
    for (const a of candidates) {
      if (this._hasValidAnim(archetype, a)) return a;
    }
    return fallback;
  }

  _populateRoomEntities(room, ch) {
    this.npcs = [];
    const ents = this.chapterScripts?.get(ch.pack) || [];
    const chNpcs = ents.filter((e) => e.type === 4 && e.zone === room.id);
    const chPaths = ents.filter((e) => e.type === 20 && e.zone === room.id).concat(room.rawPaths || []);

    const inBoundsFilter = (e) => e.x >= 12 && e.y >= 12 && e.x <= room.pxW - 12 && e.y <= room.pxH - 12;
    const rawPool = chNpcs.filter(inBoundsFilter);
    const src = rawPool.length > 0 ? rawPool : (room.rawNpcs.filter(inBoundsFilter));

    const defaultArchetypes = [3, 2, 4, 5, 6];
    let diaCursor = 0;
    const targetCount = Math.max(Math.min(src.length, 14), 5);
    const sitAnims = new Set([26, 27, 30, 31, 32, 33, 60, 83, 84, 85]);

    for (let i = 0; i < targetCount; i++) {
      const raw = src[i] || null;
      let arch = 3;
      let variant = 0;
      let castId = (i + 1) % 12;
      let rawAnim = 1;
      let nx = raw ? raw.x : Math.floor(this.player.x + ((i % 3) - 1) * 58);
      let ny = raw ? raw.y : Math.floor(this.player.y + (i < 3 ? -42 : 48));

      if (raw && raw.args.length >= 14) {
        const useMale = this.gender === 1 && raw.args[7] !== -1;
        arch = useMale ? raw.args[5] : raw.args[0];
        if (arch < 2 || arch > 6) arch = defaultArchetypes[i % defaultArchetypes.length];
        rawAnim = useMale ? raw.args[6] : raw.args[1];
        variant = Math.max(0, useMale ? raw.args[7] : raw.args[2]);
        castId = Math.max(1, (useMale ? raw.args[8] : raw.args[3]) || ((i + 1) % 12));
      } else {
        arch = defaultArchetypes[i % defaultArchetypes.length];
        variant = (i * 3) % 12;
        rawAnim = i % 3 === 0 ? 1 : (i % 3 === 1 ? 30 : 2);
      }

      // Ensure nearby classmates in starter corridor view as well as across the room
      if (i === 0 && !rawPool.some((e) => Math.hypot(e.x - this.player.x, e.y - this.player.y) < 110)) {
        nx = this.player.x - 46;
        ny = this.player.y - 24;
      }

      const safePos = this.findNearestWalkable(room.id, nx, ny);
      const assignedDia = ch.diaIds[diaCursor % ch.diaIds.length];
      diaCursor++;

      // Mixed authentic J2ME behaviors: walkers (~35%), sitters (~25%), standers/chatters (~40%)
      let behavior = 'stand';
      if (sitAnims.has(rawAnim)) {
        behavior = 'sit';
      } else if (i % 3 === 1) {
        behavior = 'walk';
      } else if (i % 5 === 2) {
        behavior = 'sit';
      }

      const dir = (rawAnim >= 0 && rawAnim <= 3) ? rawAnim : (i % 4);
      const sitAnim = this._pickValidAnim(arch, sitAnims.has(rawAnim) ? [rawAnim, 30, 31, 26, 32] : [30, 31, 26, 32], 1);
      const chatAnim = this._pickValidAnim(arch, [22, 23, 24, 25, 28, 29, 83], dir);
      const waypoints = behavior === 'walk' ? this._extractWalkableWaypoints(room, chPaths, i, safePos) : null;
      const startPos = waypoints ? waypoints[0] : safePos;

      const nameGid = 563 + Math.min(12, Math.max(0, castId));
      this.npcs.push({
        id: raw ? raw.id : 900 + i,
        name: this.str(nameGid) || `Student ${i + 1}`,
        castIdx: castId % YEARBOOK_COUNT,
        archetype: arch,
        variant,
        x: startPos.x,
        y: startPos.y,
        prevX: startPos.x,
        prevY: startPos.y,
        interpValid: false,
        dir,
        behavior,
        walking: false,
        animFrame: i % 4,
        animTimer: (i * 73) % 240,
        sitAnim,
        chatAnim,
        poseAnim: behavior === 'sit' ? sitAnim : dir,
        waypoints,
        wpIdx: 1,
        pauseTimerMs: 600 + (i % 4) * 550,
        chatTimerMs: 1400 + (i % 5) * 800,
        isChatting: false,
        diaId: assignedDia,
        flirted: this.completedDia.has(assignedDia),
      });
    }

    // Spawn 2 collectible popularity stars/items per room on walkable spots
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

  /** Step player movement + NPC AI + portal checks + collectibles (1 J2ME 66ms tick). */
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
        p.dir = dy < 0 ? 0 : 1; // 0=up, 1=down(front) per d.java:2814-2827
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
    if (p.animTimer >= 165) {
      p.animTimer = 0;
      p.animFrame = (p.animFrame + 1) % 6;
    }

    this.stepNpcs(66);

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

  /** Step walking, standing/chatting, and sitting classmates cleanly (port of d.java:3632-3735). */
  stepNpcs(dtMs = 66) {
    const px = this.player.x;
    const py = this.player.y;

    for (const npc of this.npcs) {
      npc.prevX = npc.x;
      npc.prevY = npc.y;
      npc.interpValid = true;
      npc.animTimer += dtMs;
      if (npc.animTimer >= 180) {
        npc.animTimer = 0;
        npc.animFrame = (npc.animFrame + 1) % 6;
      }

      if (npc.behavior === 'sit') {
        npc.walking = false;
        npc.poseAnim = npc.sitAnim;
        continue;
      }

      const distToPlayer = Math.hypot(px - npc.x, py - npc.y);

      if (npc.behavior === 'stand') {
        npc.walking = false;
        // Turn casually toward player if right beside them
        if (distToPlayer < 42) {
          if (Math.abs(px - npc.x) > Math.abs(py - npc.y)) {
            npc.dir = px < npc.x ? 2 : 3;
          } else {
            npc.dir = py < npc.y ? 0 : 1;
          }
          npc.poseAnim = npc.dir;
        } else {
          npc.chatTimerMs -= dtMs;
          if (npc.chatTimerMs <= 0) {
            npc.isChatting = !npc.isChatting;
            npc.chatTimerMs = npc.isChatting ? 1200 : (2200 + (npc.id % 5) * 600);
          }
          npc.poseAnim = npc.isChatting ? npc.chatAnim : npc.dir;
        }
        continue;
      }

      // Walkers (patrol along waypoints with natural pauses & player courtesy stop)
      if (!npc.waypoints || npc.waypoints.length < 2) {
        npc.walking = false;
        npc.poseAnim = npc.dir;
        continue;
      }

      // d.java:3675-3715: pause politely when player stands right next to NPC
      if (distToPlayer < 26) {
        npc.walking = false;
        if (Math.abs(px - npc.x) > Math.abs(py - npc.y)) {
          npc.dir = px < npc.x ? 2 : 3;
        } else {
          npc.dir = py < npc.y ? 0 : 1;
        }
        npc.poseAnim = npc.dir;
        continue;
      }

      if (npc.pauseTimerMs > 0) {
        npc.pauseTimerMs -= dtMs;
        npc.walking = false;
        npc.poseAnim = npc.dir;
        continue;
      }

      const target = npc.waypoints[npc.wpIdx % npc.waypoints.length];
      const vx = target.x - npc.x;
      const vy = target.y - npc.y;
      const d = Math.hypot(vx, vy);
      if (d <= 3) {
        npc.x = target.x;
        npc.y = target.y;
        npc.wpIdx = (npc.wpIdx + 1) % npc.waypoints.length;
        npc.pauseTimerMs = 1500 + ((npc.id * 37 + npc.wpIdx * 410) % 1800);
        npc.walking = false;
        npc.poseAnim = npc.dir;
        continue;
      }

      const speed = 2.4;
      let stepX = 0;
      let stepY = 0;
      if (Math.abs(vx) >= Math.abs(vy)) {
        stepX = Math.sign(vx) * Math.min(speed, Math.abs(vx));
        npc.dir = stepX < 0 ? 2 : 3;
      } else {
        stepY = Math.sign(vy) * Math.min(speed, Math.abs(vy));
        npc.dir = stepY < 0 ? 0 : 1;
      }

      const nx = Math.round(npc.x + stepX);
      const ny = Math.round(npc.y + stepY);
      if (!this.isPixelBlocked(this.roomId, nx, ny)) {
        npc.x = nx;
        npc.y = ny;
        npc.walking = true;
        npc.poseAnim = 4 + npc.dir;
      } else {
        // Blocked by wall -> move to next waypoint after short pause
        npc.wpIdx = (npc.wpIdx + 1) % npc.waypoints.length;
        npc.pauseTimerMs = 900;
        npc.walking = false;
        npc.poseAnim = npc.dir;
      }
    }
  }

  getInterpolatedNpc(npc, alpha) {
    if (!npc.interpValid) return { x: npc.x, y: npc.y };
    return {
      x: lerpCoordRound(npc.prevX, npc.x, alpha),
      y: lerpCoordRound(npc.prevY, npc.y, alpha),
    };
  }

  updateCamera(snap = false, viewW = GAMEPLAY_VIEW_W, gameViewH = GAMEPLAY_WORLD_H) {
    const room = this.rooms.get(this.roomId);
    if (!room) return;
    this.cam.prevX = this.cam.x;
    this.cam.prevY = this.cam.y;
    const maxCamX = Math.max(0, room.pxW - viewW);
    const maxCamY = Math.max(0, room.pxH - gameViewH);
    const tx = Math.max(0, Math.min(maxCamX, this.player.x - (viewW >> 1)));
    const ty = Math.max(0, Math.min(maxCamY, this.player.y - (gameViewH >> 1) - 10));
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
