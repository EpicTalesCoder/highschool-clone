// Port of d.java, g.java & f.java:940-10451 (Tilemaps, collision nibbles, /40..56 scripts, doors, portals, G=52 camera zones, G=18 compass, modular *_MM NPCs, progression)
import {
  VIEW_W, VIEW_H, HUD_H, GAME_VIEW_H,
  u16LE, s16LE, lerpCoordRound,
} from './midp-graphics.js';
import { BSprite } from './bsprite-loader.js';
import {
  parseGameloftPack, decodeStringBanks, getBankString, resolveGameString, stripFormatMarkers,
} from './pack-loader.js';
import { DialogueVM, loadDiaBank } from './dialogue-vm.js';

export const ROOM_COUNT = 8; // /32..39 (rooms 1..8)
// f.java:388 S[] — Room 8 (/39) maxTileId=76 uses Tileset 1 (79 frames) palette 3 since /TILESETS[2] is 0 bytes in this JAR
export const TILESET_FOR_ROOM = [-1, 0, 0, 4, 0, 1, 0, 0, 1, 1];
export const MM_PACK_NAMES = ['', '', 'SKINNYGUY_MM', 'SKINNYGIRL_MM', 'CHUBBYGIRL_MM', 'STRONGGUY_MM', 'GIANTGUY_MM'];

// d.java:98 f[] — exact cumulative popularity thresholds for levels 0..20
export const LEVEL_THRESHOLDS = [
  100, 200, 300, 400, 500, 600, 700, 800, 900, 1000,
  1100, 1200, 1300, 1400, 1500, 1600, 1700, 1800, 1900, 2000, 9999,
];

// EN[1109..1116] (f.java:10685, 10958)
export const ROOM_NAMES = {
  1: { en: 'Classrooms', vi: 'Phòng học A' },
  2: { en: 'Classrooms (Wing B)', vi: 'Phòng học B' },
  3: { en: 'Gym', vi: 'Nhà thể chất' },
  4: { en: 'Cafeteria', vi: 'Căn tin' },
  5: { en: 'Campus', vi: 'Sân trường' },
  6: { en: 'Auditorium', vi: 'Hội trường' },
  7: { en: 'Library', vi: 'Thư viện' },
  8: { en: 'Home', vi: 'Nhà riêng' },
};

// f.java:11685-11801 (L(int) 12-chapter list, EN[155..166] + EN[519..524, 1536..1547])
// Note: In this compact 176x208 JAR, /51, /52, /55, /56 + /40 i[0..4] carry the 7 playable episodes,
// while /53, /54, /57 are 0-entry stubs; stub chapters fall back gracefully to playable packs.
export const CHAPTERS = [
  { id: 11, bG: 0, titleGid: 155, introGid: 519, pack: '51', fallbackPack: '51', subChapterIdx: -1, playable: true, room: 5, diaIds: [0, 1, 22, 2], startTile: { x: 315, y: 429 } },
  { id: 11, bG: 1, titleGid: 156, introGid: 1537, pack: '51', fallbackPack: '51', subChapterIdx: 0, playable: true, room: 5, diaIds: [0, 1, 22, 2], startTile: { x: 315, y: 429 } },
  { id: 17, bG: 2, titleGid: 166, introGid: 1540, pack: '57', fallbackPack: '51', subChapterIdx: -1, playable: false, room: 5, diaIds: [1, 2], startTile: { x: 315, y: 429 } },
  { id: 12, bG: 3, titleGid: 157, introGid: 520, pack: '52', fallbackPack: '52', subChapterIdx: -1, playable: true, room: 5, diaIds: [5], startTile: { x: 315, y: 429 } },
  { id: 12, bG: 4, titleGid: 158, introGid: 1539, pack: '52', fallbackPack: '52', subChapterIdx: 1, playable: true, room: 5, diaIds: [5, 15], startTile: { x: 315, y: 429 } },
  { id: 13, bG: 5, titleGid: 159, introGid: 521, pack: '53', fallbackPack: '52', subChapterIdx: -1, playable: false, room: 4, diaIds: [13, 14], startTile: { x: 150, y: 174 } },
  { id: 13, bG: 6, titleGid: 160, introGid: 1542, pack: '53', fallbackPack: '52', subChapterIdx: 2, playable: false, room: 6, diaIds: [13, 15], startTile: { x: 100, y: 280 } },
  { id: 14, bG: 7, titleGid: 161, introGid: 522, pack: '54', fallbackPack: '55', subChapterIdx: -1, playable: false, room: 6, diaIds: [16], startTile: { x: 100, y: 280 } },
  { id: 14, bG: 8, titleGid: 162, introGid: 1544, pack: '54', fallbackPack: '55', subChapterIdx: 3, playable: false, room: 5, diaIds: [14, 16], startTile: { x: 315, y: 429 } },
  { id: 15, bG: 9, titleGid: 163, introGid: 523, pack: '55', fallbackPack: '55', subChapterIdx: -1, playable: true, room: 5, diaIds: [13, 14, 16], startTile: { x: 315, y: 429 } },
  { id: 15, bG: 10, titleGid: 164, introGid: 1546, pack: '55', fallbackPack: '55', subChapterIdx: 4, playable: true, room: 5, diaIds: [13, 14, 16], startTile: { x: 315, y: 429 } },
  { id: 16, bG: 11, titleGid: 165, introGid: 524, pack: '56', fallbackPack: '56', subChapterIdx: -1, playable: true, room: 5, diaIds: [17, 18, 19, 20], startTile: { x: 315, y: 429 } },
];

export const CONVERSATION_LIST = [
  { diaId: 0, titleEn: 'First Day — Hallway', titleVi: 'Ngày đầu — Hành lang', npcIdx: 2 },
  { diaId: 1, titleEn: 'Campus Icebreaker', titleVi: 'Làm quen sân trường', npcIdx: 4 },
  { diaId: 2, titleEn: 'Library Flirts Invite', titleVi: 'Lời mời ở thư viện', npcIdx: 6 },
  { diaId: 5, titleEn: 'Valentine Encounter', titleVi: 'Cuộc hẹn Valentine', npcIdx: 9 },
  { diaId: 13, titleEn: 'V.I.P. Rumor Mill', titleVi: 'Tin đồn nhóm V.I.P.', npcIdx: 5 },
  { diaId: 14, titleEn: 'Popularity Secrets', titleVi: 'Bí quyết nổi tiếng', npcIdx: 1 },
  { diaId: 15, titleEn: 'The Magic Word', titleVi: 'Mật khẩu bí mật', npcIdx: 3 },
  { diaId: 16, titleEn: 'Party Crowd Charm', titleVi: 'Thu hút giữa buổi tiệc', npcIdx: 10 },
  { diaId: 17, titleEn: 'Prom Date Spark', titleVi: 'Rung động trước Prom', npcIdx: 12 },
  { diaId: 18, titleEn: 'Fashionably Late', titleVi: 'Đến trễ có duyên', npcIdx: 11 },
  { diaId: 19, titleEn: 'Slow Dance Moment', titleVi: 'Điệu nhảy lãng mạn', npcIdx: 2 },
  { diaId: 20, titleEn: 'Starry Night Confession', titleVi: 'Tỏ tình Đêm Đầy Sao', npcIdx: 4 },
  { diaId: 22, titleEn: 'Gym Hallway Clash', titleVi: 'Chạm trán ở nhà thể chất', npcIdx: 3 },
];

export const YEARBOOK_COUNT = 12; // indices 0..11 -> EN[1128 + idx*7 .. +6]

const SIT_ANIMS = new Set([26, 27, 30, 31, 32, 33, 60, 83, 84, 85]);
const PLAYER_HITBOX_HALF = 4; // d.java:67, 3070, 3223 (B - f.a(k.a) = 6 - 2 = 4)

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
      if (variant >= 21 && variant <= 32) return variant - 21;
      if (variant === 33) return 19;
      return variant;
    case 6:
      return variant === 2 ? 0 : variant;
    default:
      return variant;
  }
}

/** Port of d.java:1834-1937 — remaps cast portrait/name index N */
export function remapCastId(castId, variantOrHead = 0) {
  switch (castId) {
    case 0:
    case 2:
    case 7:
      return variantOrHead === 2 ? 0 : variantOrHead;
    case 1:
    case 3:
    case 4:
    case 11:
    case 12:
      return (variantOrHead === 1 || variantOrHead === 2) ? 0 : variantOrHead;
    case 5:
    case 6:
    case 8:
    case 10:
      return variantOrHead === 1 ? 0 : variantOrHead;
    default:
      return variantOrHead;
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

/**
 * Port of f.java:10344-10375 — parse /40 item & sub-chapter tables (h[6][9], i[6][11]).
 */
function parseTable40(bytes) {
  const itemTables = Array.from({ length: 6 }, () => new Array(9).fill(0));
  const subChapterTables = Array.from({ length: 6 }, () => new Array(11).fill(-1));
  if (!bytes || bytes.length === 0) return { itemTables, subChapterTables };

  let p = 0;
  while (p < bytes.length) {
    const type = bytes[p++] & 0xff;
    if (p + 2 > bytes.length) break;
    const count = s16LE(bytes, p);
    p += 2;
    const vals = new Array(count);
    for (let i = 0; i < count && p + 2 <= bytes.length; i++) {
      vals[i] = s16LE(bytes, p);
      p += 2;
    }
    if (type === 200 && vals[0] >= 0 && vals[0] < 6) {
      for (let j = 0; j < vals.length - 1 && j < 9; j++) {
        itemTables[vals[0]][j] = vals[j + 1];
      }
    } else if (type === 201 && vals[0] >= 1 && vals[0] <= 6) {
      for (let j = 0; j < vals.length - 1 && j < 11; j++) {
        subChapterTables[vals[0] - 1][j] = vals[j + 1];
      }
    }
  }
  return { itemTables, subChapterTables };
}

/**
 * Port of f.java:7888-8075, 9921-10244 — parse entity stream + inline 101..167 bytecode scripts.
 */
function parseEntityAndScriptStream(bytes, { idOffset = 0 } = {}) {
  const entities = [];
  const scripts = new Map();
  let p = 0;
  let currentZone = -1;
  let activeScriptId = null;

  while (p < bytes.length) {
    const type = bytes[p++] & 0xff;
    if (type >= 101) {
      if (type === 101) {
        if (p + 3 > bytes.length) break;
        const rawGid = u16LE(bytes, p);
        p += 2;
        const len = bytes[p++] & 0xff;
        p += len;
        activeScriptId = rawGid + idOffset;
        if (!scripts.has(activeScriptId)) scripts.set(activeScriptId, []);
      } else {
        if (p >= bytes.length) break;
        const len = bytes[p++] & 0xff;
        const args = [];
        for (let i = 0; i < len && p + 2 <= bytes.length; i++) {
          args.push(s16LE(bytes, p));
          p += 2;
        }
        if (activeScriptId !== null) {
          scripts.get(activeScriptId).push({ op: type, args });
        }
      }
      continue;
    }

    activeScriptId = null;
    if (p + 8 > bytes.length) break;
    const rawId = s16LE(bytes, p); p += 2;
    const x = s16LE(bytes, p); p += 2;
    const y = s16LE(bytes, p); p += 2;
    const nArgs = s16LE(bytes, p); p += 2;
    const args = [];
    for (let i = 0; i < nArgs && p + 2 <= bytes.length; i++) {
      args.push(s16LE(bytes, p));
      p += 2;
    }
    if (type === 21 && args.length >= 1) {
      currentZone = args[0];
    }
    entities.push({
      type,
      id: rawId + idOffset,
      rawId,
      x,
      y,
      args,
      zone: currentZone,
    });
  }

  return { entities, scripts };
}

/**
 * Port of f.java:5667-5837 — decode cutscene metadata header from /51[1], /52[1], /55[1], /56[1].
 */
function parseCutscenePack(bytes) {
  if (!bytes || bytes.length < 4) return [];
  let p = 0;
  const sceneCount = bytes[p++] & 0xff;
  const scenes = [];
  for (let i = 0; i < sceneCount && p + 3 <= bytes.length; i++) {
    const id = u16LE(bytes, p);
    p += 2;
    const stepCount = bytes[p++] & 0xff;
    scenes.push({ id, stepCount });
  }
  return scenes;
}

function buildDoorRecord(ent) {
  return {
    id: ent.id,
    x: ent.x,
    y: ent.y,
    spriteIdx: ent.args[0] ?? 1,
    openAnim: ent.args[1] ?? 6,
    closeAnim: ent.args[2] ?? 7,
    animIdx: ent.args[2] ?? 7,
    locked: (ent.args[3] ?? 0) === 1,
    msgGid: ent.args[4] ?? 0,
    reqLevel: ent.args[5] ?? 0,
    open: false,
    state: 0, // 0=closed, 1=open, 2=closing (d.java:3981)
    animTimer: 0,
  };
}

function buildPropRecord(ent) {
  const isAnim = ent.type === 17;
  const yOff = isAnim ? (ent.args[8] || 0) : (ent.args[7] || 0);
  const priorityP = ent.args[4] ?? 100;
  return {
    id: ent.id,
    animated: isAnim,
    hidden: (ent.args[0] ?? 1) === 0,
    x: ent.x,
    y: ent.y,
    rawY: ent.y + yOff,
    yOffset: yOff,
    spriteIdx: ent.args[1] ?? 5,
    frameOrAnim: ent.args[2] ?? 0,
    solid: (ent.args[3] ?? 0) !== 0,
    priorityP,
    speechGid: isAnim ? (ent.args[6] ?? 0) : (ent.args[5] ?? 0),
    scriptId: isAnim ? (ent.args[7] ?? 0) : (ent.args[6] ?? 0),
    overdraw: priorityP > 100 || (!isAnim && (ent.args[10] ?? 0) === 1),
  };
}

function buildPortalRecord(ent) {
  return {
    id: ent.id,
    x: ent.x,
    y: ent.y,
    w: Math.max(16, ent.args[1] || 36),
    h: Math.max(16, ent.args[2] || 24),
    enabled: (ent.args[0] ?? 1) === 1,
    destRoom: ent.args[3] ?? 5,
    destX: ent.args[4] ?? 180,
    destY: ent.args[5] ?? 220,
    labelOx: ent.args[6] ?? 0,
    labelOy: ent.args[7] ?? 0,
    compassLink: ent.args[8] ?? 0,
    wasInside: false,
  };
}

function buildTriggerRecord(ent) {
  if (ent.type === 53) {
    return {
      kind: 'box',
      type: 53,
      id: ent.id,
      x: ent.x,
      y: ent.y,
      w: Math.max(8, ent.args[1] || 24),
      h: Math.max(8, ent.args[2] || 24),
      active: (ent.args[0] ?? 0) === 1,
      scriptId: ent.args[3] ?? -1,
      wasInside: false,
    };
  }
  if (ent.type === 54) {
    return {
      kind: 'timer',
      type: 54,
      id: ent.id,
      x: ent.x,
      y: ent.y,
      active: (ent.args[0] ?? 0) === 1,
      durationSec: ent.args[1] ?? 5,
      timerMs: (ent.args[1] ?? 5) * 1000,
      scriptId: ent.args[2] ?? -1,
    };
  }
  return {
    kind: 'examine',
    type: 55,
    id: ent.id,
    x: ent.x,
    y: ent.y,
    w: Math.max(12, ent.args[3] || 32),
    h: Math.max(12, ent.args[4] || 32),
    active: (ent.args[0] ?? 0) !== 0,
    actionId: ent.args[1] ?? -1,
    scriptId: ent.args[2] ?? -1,
    altScriptId: ent.args[5] ?? -1,
  };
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

    this.rooms = new Map();        // roomId 1..8 -> room metadata
    this.itemTables = [];          // /40 h[6][9]
    this.subChapterTables = [];    // /40 i[6][11]
    this.chapterScripts = new Map();
    this.chapterCutscenes = new Map();

    // Active game/campaign state
    this.gender = 0; // 0 = Lena, 1 = Ben
    this.playerName = 'Lena';
    this.chapterIdx = 0; // index into CHAPTERS (0..11)
    this.unlockedChapterMax = 0; // highest unlocked index in CHAPTERS
    this.roomId = 5;
    this.level = 0; // d.Z -> title 1684 + level
    this.xp = 0;
    this.popularity = 20;
    this.maxPopularity = LEVEL_THRESHOLDS[0];
    this.popularityDelta = 0;
    this.seasonPalette = 0; // f.cm
    this.tilesetPalette = 0;
    this.storyStep = 0; // f.cg
    this.vars = new Array(17).fill(0); // f.N[17]
    this.achievements = 0; // f.bu bitmask

    // Player coordinates (fixed integer pixel space + previous tick for 60fps lerp)
    this.player = {
      x: 315,
      y: 429,
      prevX: 315,
      prevY: 429,
      interpValid: false,
      dir: 1, // d.java:2814-2827: 0=up, 1=down(front), 2=left, 3=right
      walking: false,
      animFrame: 0,
      animTimer: 0,
      archetype: 3, // 3=SKINNYGIRL (Lena), 2=SKINNYGUY (Ben)
      variant: 0,
    };

    this.cam = { x: 0, y: 0, prevX: 0, prevY: 0, interpValid: false };

    // Active room actors, props, doors, portals, triggers, compass
    this.npcs = [];
    this.collectibles = [];
    this.portals = [];
    this.activePortals = this.portals; // backward-compat alias
    this.doors = [];
    this.triggers = [];
    this.roomProps = [];
    this.roomLogicNodes = new Map();
    this.roomScriptMap = new Map();

    this.inventory = [];
    this.friends = [];
    this.completedDia = new Set();
    this.completedChapters = new Set();
    this.collectedIds = new Set();
    this.objectives = [];
    this.activeObjIdx = 0;

    this.compass = {
      visible: false,
      worldX: 0,
      worldY: 0,
      screenX: 88,
      screenY: 104,
      animDir: 29,
      targetRoom: 5,
      atTarget: false,
    };

    // Active Flirt / Dialogue Box / Cutscene / Toast state
    this.activeNpc = null;
    this.activeDiaId = -1;
    this.activeDiaState = null;
    this.flirtStats = { best: 0, good: 0, bad: 0, lastQuality: null, lastDelta: 0, timerMs: 0 };
    this.speech = { speaker: '', text: '', pages: [], pageIdx: 0 };
    this.activeDialogueBox = null;
    this.activeCutscene = null;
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

    // /40 global tables (f.java:755-758, 10344-10375)
    if (rawPacks['40']) {
      const p40 = parseGameloftPack(rawPacks['40'], null, { stripTypeTag: true });
      const parsed40 = parseTable40(p40[0]?.data);
      this.itemTables = parsed40.itemTables;
      this.subChapterTables = parsed40.subChapterTables;
    }

    // Rooms 1..8 (/32..39 + /41..47, 49) — f.java:389-390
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
      const parsedObj = objPack[0]?.data
        ? parseEntityAndScriptStream(objPack[0].data, { idOffset: 10000 })
        : { entities: [], scripts: new Map() };
      const nibbleBytes = objPack[1]?.data || new Uint8Array(0);
      const nibbles = new Uint8Array(nibbleBytes.length * 2);
      for (let i = 0; i < nibbleBytes.length; i++) {
        nibbles[i * 2] = (nibbleBytes[i] >> 4) & 0x0f;
        nibbles[i * 2 + 1] = nibbleBytes[i] & 0x0f;
      }

      const baseColMap = new Uint8Array(w * h);
      for (let ty = 0; ty < h; ty++) {
        for (let tx = 0; tx < w; tx++) {
          const tileId = tiles[ty * w + tx] ?? 255;
          baseColMap[ty * w + tx] = tileId < nibbles.length ? mapCollisionNibble(nibbles[tileId]) : 0;
        }
      }

      const props = [];
      const doors = [];
      const portals = [];
      const triggers = [];
      const bounds = [];
      const rawNpcs = [];
      const rawPaths = [];
      const rawCollectibles = [];
      const logicNodes = [];

      for (const ent of parsedObj.entities) {
        if (ent.type === 16 || ent.type === 17) props.push(buildPropRecord(ent));
        else if (ent.type === 6) doors.push(buildDoorRecord(ent));
        else if (ent.type === 56) portals.push(buildPortalRecord(ent));
        else if (ent.type === 53 || ent.type === 54 || ent.type === 55) triggers.push(buildTriggerRecord(ent));
        else if (ent.type === 52) {
          bounds.push({
            x: ent.x,
            y: ent.y,
            w: ent.args[0] || w * 12,
            h: ent.args[1] || h * 12,
            ox: ent.args[2] || 0,
            oy: ent.args[3] || 0,
            isFallback: (ent.args[10] ?? 0) === 1,
          });
        } else if (ent.type === 4) rawNpcs.push(ent);
        else if (ent.type === 20) rawPaths.push(ent);
        else if (ent.type === 26) rawCollectibles.push(ent);
        else if (ent.type === 3 || ent.type === 5) logicNodes.push(ent);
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
        baseColMap,
        colMap: new Uint8Array(baseColMap),
        tilesetIdx: tsIdx,
        props,
        doors,
        portals,
        triggers,
        bounds,
        rawNpcs,
        rawPaths,
        rawCollectibles,
        logicNodes,
        scripts: parsedObj.scripts,
      });
    }

    // Chapter packs (/51, /52, /55, /56)
    this.chapterScripts = new Map();
    this.chapterCutscenes = new Map();
    for (const packName of ['51', '52', '55', '56']) {
      if (!rawPacks[packName]) continue;
      const pk = parseGameloftPack(rawPacks[packName], null, { stripTypeTag: true });
      const parsed = pk[0]?.data
        ? parseEntityAndScriptStream(pk[0].data, { idOffset: 0 })
        : { entities: [], scripts: new Map() };
      this.chapterScripts.set(packName, parsed);
      if (pk[1]?.data && pk[1].data.length > 0) {
        this.chapterCutscenes.set(packName, parseCutscenePack(pk[1].data));
      }
    }
  }

  str(gid, params = null, stripFormatting = false) {
    const raw = getBankString(this.banks, gid);
    return resolveGameString(raw, {
      gender: this.gender,
      playerName: this.playerName,
      counters: this._getCounters(),
      params,
      stripFormatting,
    });
  }

  strFromRaw(raw, stripFormatting = false) {
    return resolveGameString(raw, {
      gender: this.gender,
      playerName: this.playerName,
      counters: this._getCounters(),
      stripFormatting,
    });
  }

  _getCounters() {
    const c = this.vars.slice(0, 7);
    c[0] = c[0] || this.popularity;
    c[1] = c[1] || (this.level + 1);
    c[2] = c[2] || (this.chapterIdx + 1);
    c[3] = c[3] || this.completedDia.size;
    return c;
  }

  getYearbookProfile(idx) {
    const base = 1128 + idx * 7;
    return {
      idx,
      name: this.str(base, null, true),
      nickname: this.str(base + 1, null, true),
      role: this.str(base + 2, null, true),
      scoop: this.str(base + 3, null, true),
      loves: this.str(base + 4, null, true),
      hates: this.str(base + 5, null, true),
      quote: this.str(base + 6, null, true),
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

    const palIdx = this._computeRoomTilesetPalette(roomId);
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
        const argb = ts.decodeModuleARGB(modId, Math.min(palIdx, Math.max(0, ts.nPalettes - 1)));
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

  /** Port of f.java:940-954 — per-room & season tileset palette selection. */
  _computeRoomTilesetPalette(roomId) {
    const ch = CHAPTERS[this.chapterIdx] || CHAPTERS[0];
    if (roomId === 8 || roomId === 9) return 3;
    if (roomId === 5) return Math.max(0, Math.min(5, this.seasonPalette));
    if (roomId === 3 && ch.id === 16) return 1;
    return 0;
  }

  /** Port of f.java:392 U[] + f.java:10843 — Campus Room 5 uses track 3, all other rooms track 2. */
  roomMusicSlot(roomId = this.roomId) {
    return roomId === 5 ? 3 : 2;
  }

  startChapter(chapterIdx, { gender = this.gender, playerName = this.playerName } = {}) {
    this.gender = gender | 0;
    this.playerName = playerName || (this.gender === 0 ? 'Lena' : 'Ben');
    this.chapterIdx = Math.max(0, Math.min(CHAPTERS.length - 1, chapterIdx));
    if (this.chapterIdx > this.unlockedChapterMax) {
      this.unlockedChapterMax = this.chapterIdx;
    }

    const ch = CHAPTERS[this.chapterIdx];
    const packKey = this.chapterScripts.has(ch.pack) ? ch.pack : ch.fallbackPack;
    const chParsed = this.chapterScripts.get(packKey);
    const spawnHint = chParsed?.entities.find((e) => e.type === 1);

    // f.java:9933-9946 + f.java:11804-11810
    this.seasonPalette = spawnHint ? (spawnHint.args[1] ?? 0) : 0;
    this.storyStep = 0;
    this.vars.fill(0);
    let targetRoom = ch.room;
    let targetX = spawnHint ? spawnHint.x : ch.startTile.x;
    let targetY = spawnHint ? spawnHint.y : ch.startTile.y;

    if (ch.subChapterIdx >= 0 && this.subChapterTables[ch.subChapterIdx]) {
      const row = this.subChapterTables[ch.subChapterIdx];
      if (row[10] > 0 && this.rooms.has(row[10])) targetRoom = row[10];
      if (row[2] >= 0) this.storyStep = row[2];
      if (row[8] >= 0) this.seasonPalette = row[8];
      if (row[0] >= 0 && row[1] >= 0) {
        targetX = row[0];
        targetY = row[1];
      }
    }

    this.player.archetype = this.gender === 0 ? 3 : 2;
    this.player.variant = 0;

    // Seed chapter objectives (will also be enriched by script op 126 on room entry)
    this.objectives = ch.diaIds.map((dId, i) => ({
      id: dId,
      diaId: dId,
      label: CONVERSATION_LIST.find((c) => c.diaId === dId)?.titleEn || `Encounter #${dId}`,
      done: this.completedDia.has(dId),
      order: i,
      targets: [],
    }));
    this.activeObjIdx = 0;
    this.activeDialogueBox = null;
    this.activeCutscene = null;

    this.enterRoom(targetRoom, targetX, targetY, { runEntryScript: true });
  }

  /** Place player safely on a walkable tile near target point in `roomId`, loading doors/props/portals/triggers/NPCs. */
  enterRoom(roomId, targetX = null, targetY = null, { runEntryScript = true } = {}) {
    const rid = this.rooms.has(roomId) ? roomId : 5;
    this.roomId = rid;
    const room = this.rooms.get(rid);
    const ch = CHAPTERS[this.chapterIdx] || CHAPTERS[0];
    this.tilesetPalette = this._computeRoomTilesetPalette(rid);
    this.minimapCache.delete(rid);

    // Load chapter entities for this room
    const packKey = this.chapterScripts.has(ch.pack) ? ch.pack : ch.fallbackPack;
    const chParsed = this.chapterScripts.get(packKey);
    const chEnts = chParsed ? chParsed.entities.filter((e) => e.zone === rid) : [];
    const zoneMarker = chEnts.find((e) => e.type === 21);
    const bE = zoneMarker && zoneMarker.args.length >= 2 ? zoneMarker.args[1] : -1;

    // Determine exact target spawn (f.java:842-861, 10037-10058)
    let sx = targetX;
    let sy = targetY;
    if (sx === null || sy === null) {
      const g15 = chEnts.find((e) => e.type === 15);
      if (g15 && g15.x >= 12 && g15.y >= 12 && g15.x < room.pxW - 12 && g15.y < room.pxH - 12) {
        sx = g15.x;
        sy = g15.y;
      } else if (rid === ch.room) {
        sx = ch.startTile.x;
        sy = ch.startTile.y;
      } else if (room.portals.length > 0) {
        // Place near entry portal inside room rather than random center wall
        const pt = room.portals[0];
        sx = pt.x + (pt.w >> 1);
        sy = pt.y - 24;
      } else {
        sx = Math.floor(room.pxW / 2);
        sy = Math.floor(room.pxH / 2);
      }
    }

    // Clone room entities for mutable per-visit state
    this.roomProps = room.props.map((p) => ({ ...p }));
    for (const ent of chEnts) {
      if (ent.type === 16 || ent.type === 17) this.roomProps.push(buildPropRecord(ent));
    }

    this.doors = room.doors.map((d) => ({ ...d }));
    for (const ent of chEnts) {
      if (ent.type === 6) this.doors.push(buildDoorRecord(ent));
    }

    this.portals = room.portals.map((p) => ({ ...p, wasInside: false }));
    for (const ent of chEnts) {
      if (ent.type === 56) this.portals.push({ ...buildPortalRecord(ent), wasInside: false });
    }
    this.activePortals = this.portals;

    this.triggers = room.triggers.map((t) => ({ ...t }));
    for (const ent of chEnts) {
      if (ent.type === 53 || ent.type === 54 || ent.type === 55) this.triggers.push(buildTriggerRecord(ent));
    }

    // Collectibles G=26 (d.java:812-834)
    this.collectibles = [];
    const colEnts = [...room.rawCollectibles, ...chEnts.filter((e) => e.type === 26)];
    for (const ent of colEnts) {
      const colId = `${rid}:${ent.id}`;
      const already = this.collectedIds.has(colId);
      const tableIdx = ent.args[2] ?? 0;
      const itemIdx = (ent.args[3] ?? 1) - 1;
      const label = this.str(1269 + tableIdx, null, true) || `Item #${itemIdx + 1}`;
      this.collectibles.push({
        id: colId,
        rawId: ent.id,
        x: ent.x,
        y: ent.y,
        spriteIdx: ent.args[1] ?? 5,
        frameIdx: ent.args[4] ?? 0,
        tableIdx,
        itemIdx,
        itemName: label,
        scriptId: ent.args[9] ?? -1,
        collected: already,
        hidden: (ent.args[0] ?? 1) === 0 || already,
      });
    }

    // Build logic & script lookup for this room + chapter
    this.roomLogicNodes = new Map();
    for (const ln of [...room.logicNodes, ...chEnts.filter((e) => e.type === 3 || e.type === 5)]) {
      this.roomLogicNodes.set(ln.id, ln);
    }
    this.roomScriptMap = new Map(room.scripts);
    if (chParsed) {
      for (const [sid, ops] of chParsed.scripts.entries()) {
        this.roomScriptMap.set(sid, ops);
      }
    }

    // Rebuild static tile collision + solid props/doors bit 4 (f.java:7641-7685)
    this._rebuildRoomCollision(room);

    // Pre-position player near target before populating NPCs & running bE setup scripts
    this.player.x = sx;
    this.player.y = sy;
    this._populateRoomEntities(room, ch, chEnts);

    // Execute room entry script bE non-blocking setup (op 126 objectives, op 115 actor placements, etc.)
    if (runEntryScript && bE > 0) {
      this._runScript(bE, { suppressBlockingUi: true });
    }

    // If chapter zone has no visible NPCs yet (e.g. /56 staging actors), pull in-bounds cast from /51 for this room
    if (!this.npcs.some((n) => !n.hidden) && packKey !== '51' && this.chapterScripts.has('51')) {
      const base51 = this.chapterScripts.get('51').entities.filter((e) => e.zone === rid);
      if (base51.some((e) => e.type === 4)) {
        this._populateRoomEntities(room, ch, base51);
      }
    }

    // Seed room's opening op 126 objective for compass guidance if none active yet
    if (!this.objectives.some((o) => !o.done && o.targets && o.targets.some(Boolean)) && chParsed) {
      const localIds = new Set(this.triggers.map((t) => t.scriptId).filter((id) => id > 0));
      let seeded = false;
      for (const sid of localIds) {
        const ops = chParsed.scripts.get(sid);
        const op126 = ops?.find((s) => s.op === 126);
        if (op126) {
          this._applyOp126(op126.args);
          seeded = true;
          break;
        }
      }
      if (!seeded) {
        for (const ops of chParsed.scripts.values()) {
          const op126 = ops.find((s) => s.op === 126);
          if (op126) {
            this._applyOp126(op126.args);
            break;
          }
        }
      }
    }

    // Resolve safe walkable player spawn AFTER props, doors, and NPCs so player never wedges (p2_room_5 fix)
    this._syncBlockingNpcTiles(room);
    const safe = this.findNearestWalkable(rid, sx, sy, { preferBounds: true, requireOpenNeighbors: true });
    this.player.x = safe.x;
    this.player.y = safe.y;
    this.player.prevX = safe.x;
    this.player.prevY = safe.y;
    this.player.interpValid = false; // Zero ghosting across room transitions

    // Mark portals player spawns inside so they don't immediately ping-pong back (d.java:4134-4150)
    for (const portal of this.portals) {
      if (this._isInsideRect(this.player.x, this.player.y, portal)) {
        portal.wasInside = true;
      }
    }

    this._syncBlockingNpcTiles(room);
    this._updateCompass();
    this.updateCamera(true);
  }

  /** Port of f.java:7641-7685 — mark solid G=16/17 props and closed G=6 doors with colMap bit 4. */
  _rebuildRoomCollision(room = this.rooms.get(this.roomId)) {
    if (!room) return;
    room.colMap.set(room.baseColMap);

    for (const pr of this.roomProps) {
      if (pr.hidden || !pr.solid) continue;
      if (!pr.animated && pr.priorityP !== 100) continue; // f.java:7652
      const spr = this.uiSprites.get(pr.spriteIdx);
      let b = null;
      if (spr) {
        b = pr.animated ? spr.computeAnimFrameBounds(pr.frameOrAnim, 0) : spr.computeFrameBounds(pr.frameOrAnim);
      }
      if (!b || b.w <= 0 || b.h <= 0) continue;
      const minTx = Math.floor((pr.x + b.x) / 12);
      const maxTx = Math.floor((pr.x + b.x + b.w) / 12);
      const minTy = Math.floor((pr.rawY + b.y) / 12) + 1;
      const maxTy = Math.floor((pr.rawY + b.y + b.h) / 12);
      for (let ty = minTy; ty <= maxTy; ty++) {
        for (let tx = minTx; tx <= maxTx; tx++) {
          if (tx >= 0 && ty >= 0 && tx < room.w && ty < room.h) {
            room.colMap[ty * room.w + tx] |= 4;
          }
        }
      }
    }

    for (const door of this.doors) {
      if (door.open) continue;
      const minTx = Math.floor(door.x / 12);
      const maxTx = Math.floor((door.x + 10) / 12);
      const minTy = Math.floor(door.y / 12);
      const maxTy = Math.floor((door.y + 15) / 12);
      for (let ty = minTy; ty <= maxTy; ty++) {
        for (let tx = minTx; tx <= maxTx; tx++) {
          if (tx >= 0 && ty >= 0 && tx < room.w && ty < room.h) {
            room.colMap[ty * room.w + tx] |= 4;
          }
        }
      }
    }
  }

  /** Port of f.java:7624-7639 — stationary blocking G=4 NPCs (e[8]==1) mark tile bit 2. */
  _syncBlockingNpcTiles(room = this.rooms.get(this.roomId)) {
    if (!room) return;
    for (let i = 0; i < room.colMap.length; i++) {
      room.colMap[i] &= ~2;
    }
    const pTx = Math.floor(this.player.x / 12);
    const pTy = Math.floor(this.player.y / 12);
    for (const npc of this.npcs) {
      if (npc.hidden || !npc.blocksTile || npc.behavior === 'walk') continue;
      const tx = Math.floor(npc.x / 12);
      const ty = Math.floor(npc.y / 12);
      if (tx === pTx && ty === pTy) continue;
      if (tx >= 0 && ty >= 0 && tx < room.w && ty < room.h) {
        room.colMap[ty * room.w + tx] |= 2;
      }
    }
  }

  _isSegmentWalkable(roomId, ax, ay, bx, by) {
    const dist = Math.hypot(bx - ax, by - ay);
    const steps = Math.max(2, Math.ceil(dist / 8));
    for (let s = 0; s <= steps; s++) {
      const t = s / steps;
      const sx = Math.round(ax + (bx - ax) * t);
      const sy = Math.round(ay + (by - ay) * t);
      if (this.isPixelBlocked(roomId, sx, sy, { ignoreActors: true })) return false;
    }
    return true;
  }

  _extractWalkableWaypoints(room, chPaths, idx, anchor) {
    const pts = [];
    const pathEnt = chPaths.length > 0 ? chPaths[idx % chPaths.length] : null;
    if (pathEnt && pathEnt.args && pathEnt.args.length >= 8) {
      for (let k = 0; k + 1 < pathEnt.args.length && k < 16; k += 4) {
        const wx = pathEnt.args[k];
        const wy = pathEnt.args[k + 1];
        const waitAnim = pathEnt.args[k + 2] ?? 0;
        const pauseMs = pathEnt.args[k + 3] ?? 0;
        if (wx > 12 && wy > 12 && wx < room.pxW - 12 && wy < room.pxH - 12) {
          const safe = this.findNearestWalkable(room.id, wx, wy);
          pts.push({ x: safe.x, y: safe.y, waitAnim, pauseMs });
        }
      }
    }
    const uniq = [];
    for (const pt of pts) {
      const prev = uniq.length > 0 ? uniq[uniq.length - 1] : anchor;
      if (
        !uniq.some((u) => Math.hypot(u.x - pt.x, u.y - pt.y) < 16) &&
        this._isSegmentWalkable(room.id, prev.x, prev.y, pt.x, pt.y)
      ) {
        uniq.push(pt);
      }
    }
    if (uniq.length >= 2) return uniq;

    const dirs = [
      [48, 0], [-48, 0], [0, 36], [0, -36],
      [36, 0], [-36, 0], [0, 24], [0, -24],
    ];
    for (const [ox, oy] of dirs) {
      const cx = anchor.x + ox;
      const cy = anchor.y + oy;
      if (cx < 18 || cy < 18 || cx > room.pxW - 18 || cy > room.pxH - 18) continue;
      if (this._isSegmentWalkable(room.id, anchor.x, anchor.y, cx, cy)) {
        return [
          { x: anchor.x, y: anchor.y, waitAnim: 0, pauseMs: 700 },
          { x: cx, y: cy, waitAnim: 0, pauseMs: 700 },
        ];
      }
    }
    return null;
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

  _resolveNpcName(castRaw, altFlag, arch) {
    // f.java:7225-7228 exact formula (no <=12 "Ty" clamp!)
    const candidates = [];
    if (castRaw > 13 && castRaw < 34 && altFlag === 1) {
      candidates.push(563 + castRaw + 36);
    }
    candidates.push(563 + castRaw);
    if (castRaw > 13 && castRaw < 34) {
      candidates.push(563 + castRaw + 36);
    }
    for (const gid of candidates) {
      const rawName = this.str(gid, null, true);
      if (rawName && rawName.trim().length > 0) return rawName.trim();
    }
    // Clean role fallback without numbered "Student N" placeholders
    if (arch === 6) return 'Staff';
    return 'Classmate';
  }

  _populateRoomEntities(room, ch, chEnts = null) {
    this.npcs = [];
    const packKey = this.chapterScripts.has(ch.pack) ? ch.pack : ch.fallbackPack;
    const chParsed = this.chapterScripts.get(packKey);
    const zoneEnts = chEnts || (chParsed ? chParsed.entities.filter((e) => e.zone === room.id) : []);

    let chNpcs = zoneEnts.filter((e) => e.type === 4);
    let chPaths = zoneEnts.filter((e) => e.type === 20).concat(room.rawPaths || []);

    // If current chapter has 0 NPCs in an explored side room, fall back to /51's zone NPCs for that room
    if (chNpcs.length === 0 && packKey !== '51' && this.chapterScripts.has('51')) {
      const base51 = this.chapterScripts.get('51').entities.filter((e) => e.zone === room.id);
      chNpcs = base51.filter((e) => e.type === 4);
      chPaths = chPaths.concat(base51.filter((e) => e.type === 20));
    }

    const combined = [...room.rawNpcs, ...chNpcs];
    const seenIds = new Set();
    const deduped = [];
    for (const ent of combined) {
      if (seenIds.has(ent.id)) continue;
      seenIds.add(ent.id);
      deduped.push(ent);
    }

    const inBounds = (e) => e.x >= 12 && e.y >= 12 && e.x < room.pxW - 12 && e.y < room.pxH - 12;
    let walkerBudget = 0;
    let sitterBudget = 0;
    let diaCursor = 0;

    for (let i = 0; i < deduped.length; i++) {
      const raw = deduped[i];
      const args = raw.args || [];
      if (args.length < 12) continue;

      // d.java:620-665 exact field layout
      const useMale = this.gender === 1 && args[7] !== -1 && args[5] >= 2 && args[5] <= 6;
      let arch = useMale ? args[5] : args[0];
      if (arch < 2 || arch > 6) arch = 3;
      const rawAnim = useMale ? args[6] : args[1];
      const variant = Math.max(0, useMale ? args[7] : args[2]);
      const castRaw = Math.max(0, useMale ? args[8] : args[3]);
      const altFlag = useMale ? (args[9] ?? 0) : (args[4] ?? 0);

      const scriptId = args[10] ?? 0;
      const altScriptId = args[11] ?? 0;
      const blocksTile = (args[12] ?? 1) === 1;
      const minimapMarker = (args[14] ?? 0) === 1;
      const rawDiaId = args[15] ?? 0;
      const isWalkerFlag = (args[18] ?? 0) === 1;
      const friendBit = (args[19] ?? 0) - 1;

      const hidden = !inBounds(raw);
      const startPos = hidden
        ? { x: raw.x, y: raw.y }
        : (!this.isPixelBlocked(room.id, raw.x, raw.y, { ignoreActors: true })
            ? { x: raw.x, y: raw.y }
            : this.findNearestWalkable(room.id, raw.x, raw.y));

      let behavior = 'stand';
      let waypoints = null;
      const distFromSpawn = Math.hypot(startPos.x - this.player.x, startPos.y - this.player.y);
      if (SIT_ANIMS.has(rawAnim)) {
        behavior = 'sit';
        sitterBudget++;
      } else if (isWalkerFlag && !hidden) {
        waypoints = this._extractWalkableWaypoints(room, chPaths, i, startPos);
        if (waypoints) {
          behavior = 'walk';
          walkerBudget++;
        }
      } else if (!hidden && scriptId === 0 && rawDiaId === 0) {
        // Generic peripheral students walk along unobstructed paths or sit naturally
        if (walkerBudget < 2 && distFromSpawn >= 36) {
          waypoints = this._extractWalkableWaypoints(room, chPaths, i, startPos);
          if (waypoints) {
            behavior = 'walk';
            walkerBudget++;
          }
        }
        if (behavior === 'stand' && sitterBudget < 1 && this._hasValidAnim(arch, 26)) {
          behavior = 'sit';
          sitterBudget++;
        }
      }

      const dir = (rawAnim >= 0 && rawAnim <= 3) ? rawAnim : (i % 4);
      const sitAnim = this._pickValidAnim(arch, SIT_ANIMS.has(rawAnim) ? [rawAnim, 26, 27, 30, 31] : [26, 27, 30, 31], dir);
      const chatAnim = this._pickValidAnim(arch, [22, 23, 24, 25, 28, 29, 83], dir);
      const spawnPos = waypoints ? waypoints[0] : startPos;

      const assignedDia = rawDiaId > 0
        ? rawDiaId
        : (scriptId === 0 && ch.diaIds.length > 0 ? ch.diaIds[diaCursor++ % ch.diaIds.length] : -1);

      const npcName = this._resolveNpcName(castRaw, altFlag, arch);
      const castIdx = castRaw < YEARBOOK_COUNT ? castRaw : undefined;

      this.npcs.push({
        id: raw.id,
        name: npcName,
        castRaw,
        castIdx,
        archetype: arch,
        variant,
        x: spawnPos.x,
        y: spawnPos.y,
        prevX: spawnPos.x,
        prevY: spawnPos.y,
        interpValid: false,
        dir,
        behavior,
        walking: false,
        hidden,
        blocksTile,
        hasObjectiveMarker: minimapMarker,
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
        scriptId,
        altScriptId,
        friendBit,
        diaId: assignedDia,
        flirted: assignedDia >= 0 && this.completedDia.has(assignedDia),
        interactable: scriptId > 0 || assignedDia >= 0,
        walkTarget: null,
      });
    }
  }

  _isInsideRect(px, py, rect) {
    return px >= rect.x && px < rect.x + rect.w && py >= rect.y && py < rect.y + rect.h;
  }

  /** Port of f.java:7611-7622 — tile blocking check (bit 0=wall, bit 1=NPC, bit 2=prop/door). */
  isTileBlocked(roomId, tx, ty, { ignoreActors = false } = {}) {
    const room = this.rooms.get(roomId);
    if (!room) return true;
    if (tx <= 0 || tx >= room.w - 1 || ty <= 0 || ty >= room.h - 1) return true;
    const mask = ignoreActors ? 5 : 7;
    return (room.colMap[ty * room.w + tx] & mask) !== 0;
  }

  isPixelBlocked(roomId, px, py, opts = {}) {
    const tx = Math.floor(px / 12);
    const ty = Math.floor(py / 12);
    return this.isTileBlocked(roomId, tx, ty, opts);
  }

  /** Port of d.java:3199-3324 — check ±halfW hitbox corners around (px, py). */
  isHitboxBlocked(roomId, px, py, halfW = PLAYER_HITBOX_HALF, opts = {}) {
    return (
      this.isPixelBlocked(roomId, px, py, opts) ||
      this.isPixelBlocked(roomId, px - halfW, py - halfW, opts) ||
      this.isPixelBlocked(roomId, px + halfW, py - halfW, opts) ||
      this.isPixelBlocked(roomId, px - halfW, py + halfW, opts) ||
      this.isPixelBlocked(roomId, px + halfW, py + halfW, opts)
    );
  }

  findNearestWalkable(roomId, px, py, { preferBounds = false, requireOpenNeighbors = false } = {}) {
    const room = this.rooms.get(roomId);
    if (!room) return { x: 100, y: 100 };
    const startTx = Math.max(1, Math.min(room.w - 2, Math.floor(px / 12)));
    const startTy = Math.max(1, Math.min(room.h - 2, Math.floor(py / 12)));

    const isGood = (cx, cy, strictBounds, checkOpen) => {
      if (this.isHitboxBlocked(roomId, cx, cy, PLAYER_HITBOX_HALF)) return false;
      if (strictBounds && room.bounds.length > 0) {
        if (!room.bounds.some((b) => this._isInsideRect(cx, cy, b))) return false;
      }
      if (checkOpen) {
        if (this.npcs.some((n) => !n.hidden && Math.hypot(cx - n.x, cy - n.y) < 18)) return false;
        let openCardinals = 0;
        for (const [ox, oy] of [[-12, 0], [12, 0], [0, -12], [0, 12]]) {
          if (!this.isHitboxBlocked(roomId, cx + ox, cy + oy, PLAYER_HITBOX_HALF)) openCardinals++;
        }
        if (openCardinals < 2) return false;
      }
      return true;
    };

    const startCx = startTx * 12 + 6;
    const startCy = startTy * 12 + 6;
    if (isGood(startCx, startCy, preferBounds, requireOpenNeighbors)) {
      return { x: startCx, y: startCy };
    }

    const passes = requireOpenNeighbors
      ? [[preferBounds, true], [false, true], [false, false]]
      : (preferBounds ? [[true, false], [false, false]] : [[false, false]]);

    for (const [strict, checkOpen] of passes) {
      for (let r = 1; r < Math.max(room.w, room.h); r++) {
        for (let dy = -r; dy <= r; dy++) {
          for (let dx = -r; dx <= r; dx++) {
            if (Math.abs(dx) !== r && Math.abs(dy) !== r) continue;
            const tx = startTx + dx;
            const ty = startTy + dy;
            if (tx <= 0 || ty <= 0 || tx >= room.w - 1 || ty >= room.h - 1) continue;
            const cx = tx * 12 + 6;
            const cy = ty * 12 + 6;
            if (isGood(cx, cy, strict, checkOpen)) return { x: cx, y: cy };
          }
        }
      }
    }
    return { x: Math.floor(room.pxW / 2), y: Math.floor(room.pxH / 2) };
  }

  /** Step player movement with B=6/var5=4 hitbox sliding + doors + portals + triggers + NPC AI. */
  stepWorldTick(dx, dy) {
    const p = this.player;
    p.prevX = p.x;
    p.prevY = p.y;
    p.interpValid = true;

    const speed = 4;
    let moved = false;
    let bumpedLockedDoor = null;

    if (dx !== 0 || dy !== 0) {
      if (Math.abs(dx) >= Math.abs(dy)) {
        p.dir = dx < 0 ? 2 : 3;
      } else {
        p.dir = dy < 0 ? 0 : 1; // 0=up, 1=down(front) per d.java:2814-2827
      }

      if (dx !== 0) {
        const nx = p.x + dx * speed;
        if (!this.isHitboxBlocked(this.roomId, nx, p.y, PLAYER_HITBOX_HALF)) {
          p.x = nx;
          moved = true;
        } else {
          // Corner sliding along Y (d.java:3139-3188)
          const nudge = !this.isHitboxBlocked(this.roomId, nx, p.y - 4, PLAYER_HITBOX_HALF) ? -2
            : (!this.isHitboxBlocked(this.roomId, nx, p.y + 4, PLAYER_HITBOX_HALF) ? 2 : 0);
          if (nudge !== 0 && !this.isHitboxBlocked(this.roomId, p.x, p.y + nudge, PLAYER_HITBOX_HALF)) {
            p.y += nudge;
            moved = true;
          }
        }
      }

      if (dy !== 0) {
        const ny = p.y + dy * speed;
        if (!this.isHitboxBlocked(this.roomId, p.x, ny, PLAYER_HITBOX_HALF)) {
          p.y = ny;
          moved = true;
        } else {
          // Corner sliding along X (d.java:3077-3131)
          const nudge = !this.isHitboxBlocked(this.roomId, p.x - 4, ny, PLAYER_HITBOX_HALF) ? -2
            : (!this.isHitboxBlocked(this.roomId, p.x + 4, ny, PLAYER_HITBOX_HALF) ? 2 : 0);
          if (nudge !== 0 && !this.isHitboxBlocked(this.roomId, p.x + nudge, p.y, PLAYER_HITBOX_HALF)) {
            p.x += nudge;
            moved = true;
          }
        }
      }
    }

    p.walking = moved;
    p.animTimer += 66;
    if (p.animTimer >= 165) {
      p.animTimer = 0;
      p.animFrame = (p.animFrame + 1) % 6;
    }

    // Update G=6 doors (auto-open/close & locked check)
    bumpedLockedDoor = this._stepDoors(dx !== 0 || dy !== 0);

    // Step NPCs + refresh blocking NPC tiles
    this.stepNpcs(66);
    this._syncBlockingNpcTiles();

    // Check G=26 collectibles pickup
    let pickedUp = null;
    for (const c of this.collectibles) {
      if (!c.collected && !c.hidden && Math.hypot(p.x - c.x, p.y - c.y) <= 18) {
        c.collected = true;
        c.hidden = true;
        this.collectedIds.add(c.id);
        this.inventory.push(c.itemName);
        const leveled = this.addPopularity(15);
        this.showToast(`+15 ★ ${c.itemName}`);
        pickedUp = { item: c, leveled };
        if (c.scriptId > 0) this._runScript(c.scriptId);
      }
    }

    // Check G=56 portal transitions (d.java:4111-4155)
    for (const portal of this.portals) {
      if (!portal.enabled) continue;
      const inside = this._isInsideRect(p.x, p.y, portal);
      if (inside && !portal.wasInside) {
        portal.wasInside = true;
        if (this.rooms.has(portal.destRoom)) {
          this.enterRoom(portal.destRoom, portal.destX, portal.destY);
          const rName = ROOM_NAMES[this.roomId]?.en || `Room ${this.roomId}`;
          this.showToast(rName);
          return { warped: true, roomId: this.roomId, pickedUp, triggerAction: null };
        }
      } else if (!inside) {
        portal.wasInside = false;
      }
    }

    // Check G=53 script trigger boxes & G=54 timer triggers (d.java:4071-4183)
    let triggerAction = null;
    for (const trig of this.triggers) {
      if (!trig.active) continue;
      if (trig.kind === 'box') {
        const inside = this._isInsideRect(p.x, p.y, trig);
        if (inside && !trig.wasInside) {
          trig.wasInside = true;
          if (trig.scriptId >= 0) {
            const act = this._runScript(trig.scriptId);
            if (act) triggerAction = act;
          }
        } else if (!inside) {
          trig.wasInside = false;
        }
      } else if (trig.kind === 'timer') {
        trig.timerMs -= 66;
        if (trig.timerMs <= 0) {
          trig.active = false;
          if (trig.scriptId >= 0) {
            const act = this._runScript(trig.scriptId);
            if (act) triggerAction = act;
          }
        }
      }
    }

    if (!triggerAction && bumpedLockedDoor && !moved && (dx !== 0 || dy !== 0)) {
      const msg = this._getLockedDoorMessage(bumpedLockedDoor);
      triggerAction = { type: 'locked_door', door: bumpedLockedDoor, text: msg };
    }

    this._updateCompass();
    this.updateCamera(false);
    if (this.toast.timerMs > 0) this.toast.timerMs = Math.max(0, this.toast.timerMs - 66);
    if (this.flirtStats.timerMs > 0) this.flirtStats.timerMs = Math.max(0, this.flirtStats.timerMs - 66);
    if (this.popularityDelta > 0 && this.toast.timerMs === 0) this.popularityDelta = 0;

    return { warped: false, roomId: this.roomId, pickedUp, triggerAction };
  }

  /** Port of d.java:3980-4053 — auto-open unlocked G=6 doors within range, gate by level >= reqLevel. */
  _stepDoors(playerTryingToMove = false) {
    let changed = false;
    let lockedHit = null;
    const px = this.player.x;
    const py = this.player.y;

    for (const door of this.doors) {
      const inRange = Math.abs(door.x - px) <= 30 && (door.y > py ? door.y - py <= 40 : py - door.y <= 45);
      const isGateLocked = door.locked || this.level < door.reqLevel;

      if (inRange) {
        if (!isGateLocked && !door.open) {
          door.open = true;
          door.state = 1;
          door.animIdx = door.openAnim;
          changed = true;
        } else if (isGateLocked && playerTryingToMove && Math.hypot(door.x - px, door.y - py) <= 22) {
          lockedHit = door;
        }
      } else if (door.open) {
        door.open = false;
        door.state = 0;
        door.animIdx = door.closeAnim;
        changed = true;
      }
    }

    if (changed) {
      this._rebuildRoomCollision();
    }
    return lockedHit;
  }

  _getLockedDoorMessage(door) {
    if (door.msgGid > 0) {
      const s = this.str(door.msgGid, null, true);
      if (s) return s;
    }
    if (this.level < door.reqLevel) {
      return `Requires Popularity Level ${door.reqLevel + 1}.`;
    }
    return this.str(1089, null, true) || 'This door is locked!';
  }

  /** Port of d.java:3337-3438 — player interacts with nearest NPC, door, prop, collectible, or G=55 examine zone. */
  interact() {
    const px = this.player.x;
    const py = this.player.y;

    // 1. Check nearby G=26 collectible
    for (const c of this.collectibles) {
      if (!c.collected && !c.hidden && Math.hypot(px - c.x, py - c.y) <= 28) {
        c.collected = true;
        c.hidden = true;
        this.collectedIds.add(c.id);
        this.inventory.push(c.itemName);
        const leveled = this.addPopularity(15);
        this.showToast(`+15 ★ ${c.itemName}`);
        return { type: 'pickup', item: c, leveled };
      }
    }

    // 2. Check nearby G=4 NPC
    const npc = this.findNearbyNpc(34);
    if (npc) {
      // Turn NPC toward player (d.java:3728-3745)
      if (Math.abs(px - npc.x) > Math.abs(py - npc.y)) {
        npc.dir = px < npc.x ? 2 : 3;
      } else {
        npc.dir = py < npc.y ? 0 : 1;
      }
      npc.poseAnim = npc.dir;

      if (npc.friendBit >= 0) {
        this._addFriend(npc);
      }

      if (npc.scriptId > 0) {
        const res = this._runScript(npc.scriptId, { npc });
        if (res) return res;
      }
      if (npc.diaId >= 0 && this.diaBank.has(npc.diaId)) {
        this.startDiaEncounter(npc.diaId, npc);
        return { type: 'flirt', npc, diaId: npc.diaId };
      }
      const line = this.str(634, null, true) || `Hi ${this.playerName}!`;
      this.openDialogueBox({ speakerId: npc.castIdx, speakerName: npc.name, archetype: npc.archetype, variant: npc.variant, text: line });
      return { type: 'dialogue', npc, box: this.activeDialogueBox };
    }

    // 3. Check locked/level-gated G=6 door
    for (const door of this.doors) {
      if ((door.locked || this.level < door.reqLevel) && Math.hypot(px - door.x, py - door.y) <= 34) {
        const msg = this._getLockedDoorMessage(door);
        this.openDialogueBox({ speakerName: this.playerName, archetype: this.player.archetype, variant: this.player.variant, text: msg });
        return { type: 'locked_door', door, text: msg, box: this.activeDialogueBox };
      }
    }

    // 4. Check G=55 examine zone
    for (const trig of this.triggers) {
      if (trig.kind === 'examine' && trig.active && this._isInsideRect(px, py, trig)) {
        if (trig.scriptId > 0) {
          const res = this._runScript(trig.scriptId);
          if (res) return res;
        }
      }
    }

    // 5. Check interactable G=16/17 prop
    for (const pr of this.roomProps) {
      if (pr.hidden) continue;
      if ((pr.speechGid > 0 || pr.scriptId > 0) && Math.hypot(px - pr.x, py - pr.rawY) <= 34) {
        if (pr.speechGid > 0) {
          const text = this.str(pr.speechGid, null, true);
          if (text) {
            this.openDialogueBox({ speakerName: this.playerName, archetype: this.player.archetype, variant: this.player.variant, text });
            return { type: 'dialogue', prop: pr, box: this.activeDialogueBox };
          }
        }
        if (pr.scriptId > 0) {
          const res = this._runScript(pr.scriptId);
          if (res) return res;
        }
      }
    }

    return { type: 'none' };
  }

  openDialogueBox({ speakerId = -1, speakerName = '', archetype = 3, variant = 0, text = '', onDone = null } = {}) {
    const clean = stripFormatMarkers(text);
    const pages = clean.split('\n').reduce((acc, para) => {
      if (acc.length === 0 || acc[acc.length - 1].length + para.length > 110) acc.push(para);
      else acc[acc.length - 1] += `\n${para}`;
      return acc;
    }, []);
    this.activeDialogueBox = {
      speakerId,
      speakerName: speakerName || this.playerName,
      portraitArch: archetype,
      portraitVar: variant,
      pages: pages.length > 0 ? pages : [''],
      pageIdx: 0,
      onDone,
    };
    this.speech = {
      speaker: this.activeDialogueBox.speakerName,
      text: clean,
      pages: this.activeDialogueBox.pages,
      pageIdx: 0,
    };
    return this.activeDialogueBox;
  }

  advanceDialogueBox() {
    if (!this.activeDialogueBox) return { done: true, nextAction: null };
    if (this.activeDialogueBox.pageIdx + 1 < this.activeDialogueBox.pages.length) {
      this.activeDialogueBox.pageIdx++;
      this.speech.pageIdx = this.activeDialogueBox.pageIdx;
      return { done: false, nextAction: null };
    }
    const cb = this.activeDialogueBox.onDone;
    this.activeDialogueBox = null;
    const nextAction = typeof cb === 'function' ? cb() : null;
    return { done: true, nextAction };
  }

  stepCutscene(dtMs = 66, skipPressed = false) {
    if (!this.activeCutscene) return { done: true };
    this.activeCutscene.elapsedMs += dtMs;
    if (skipPressed || this.activeCutscene.elapsedMs >= this.activeCutscene.durationMs) {
      const doneScript = this.activeCutscene.onDone;
      this.activeCutscene = null;
      if (typeof doneScript === 'function') doneScript();
      return { done: true };
    }
    return { done: false };
  }

  _applyOp126(a) {
    if (!a || a.length < 4) return;
    const titleGid = a[0];
    const label = this.str(titleGid, null, true) || `Objective ${titleGid}`;
    const targets = [];
    if (a[2] > 0 || a[3] > 0) targets.push({ x: a[2], y: a[3], roomId: a[4] > 0 ? a[4] : this.roomId });
    if (a[6] > 0 || a[7] > 0) targets.push({ x: a[6], y: a[7], roomId: a[8] > 0 ? a[8] : this.roomId });
    if (a[9] > 0 || a[10] > 0) targets.push({ x: a[9], y: a[10], roomId: a[11] > 0 ? a[11] : this.roomId });
    const existing = this.objectives.find((o) => o.id === titleGid);
    if (!existing) {
      this.objectives.unshift({
        id: titleGid,
        diaId: -1,
        label,
        done: false,
        order: -1,
        targets,
      });
      this.activeObjIdx = 0;
    } else {
      existing.targets = targets;
      existing.done = false;
    }
  }

  /** Port of f.java:8150-8536 & 6709-6726 — execute room/chapter script nodes & opcodes 101..167. */
  _runScript(scriptId, ctx = {}, depth = 0) {
    if (depth > 8 || scriptId === undefined || scriptId === null || scriptId < 0) return null;

    // f.java:6718-6723: check G=3 / G=5 logic dispatch node if no 101 script matches
    let ops = this.roomScriptMap.get(scriptId);
    if (!ops) {
      const node = this.roomLogicNodes.get(scriptId);
      if (node && node.type === 3) {
        const val = this._evalScriptVar(node.args[0] ?? 0);
        const nextId = node.args[1 + Math.max(0, Math.min(val, node.args.length - 2))];
        if (nextId > 0) return this._runScript(nextId, ctx, depth + 1);
        return null;
      }
      if (node && node.type === 5) {
        const val = this._evalScriptVar(node.args[0] ?? 0);
        const cmp = node.args[1] ?? 0;
        const rhs = node.args[2] ?? 0;
        let ok = false;
        if (cmp === 0) ok = val === rhs;
        else if (cmp === 1) ok = val !== rhs;
        else if (cmp === 2) ok = val < rhs;
        else if (cmp === 3) ok = val > rhs;
        const nextId = ok ? node.args[3] : node.args[4];
        if (nextId > 0) return this._runScript(nextId, ctx, depth + 1);
        return null;
      }
      return null;
    }

    let uiAction = null;
    for (const step of ops) {
      const a = step.args;
      switch (step.op) {
        case 110: { // setAnim(actorId, anim)
          const actor = this._findActorById(a[0]);
          if (actor && actor.poseAnim !== undefined) actor.poseAnim = a[1];
          break;
        }
        case 111: // setTriggerOrDoor?
        case 112:
        case 113: { // enable/disable trigger or portal (f.java:8669)
          const trig = this.triggers.find((t) => t.id === a[0]);
          if (trig) trig.active = a[1] === 1;
          const pt = this.portals.find((p) => p.id === a[0]);
          if (pt) pt.enabled = a[1] === 1;
          break;
        }
        case 114: { // call sub-script
          const sub = this._runScript(a[0], ctx, depth + 1);
          if (sub && !uiAction) uiAction = sub;
          break;
        }
        case 115: { // teleport actor (f.java:8692)
          const actorId = a[0];
          const tx = a[1];
          const ty = a[2];
          const actor = this._findActorById(actorId);
          if (actor) {
            const room = this.rooms.get(this.roomId);
            const inRoom = room && tx >= 0 && ty >= 0 && tx < room.pxW && ty < room.pxH;
            if (actor === this.player) {
              if (inRoom) {
                const safe = this.findNearestWalkable(this.roomId, tx, ty);
                this.player.x = safe.x;
                this.player.y = safe.y;
                this.player.prevX = safe.x;
                this.player.prevY = safe.y;
                this.player.interpValid = false;
              }
            } else {
              actor.hidden = !inRoom;
              actor.x = tx;
              actor.y = ty;
              actor.prevX = tx;
              actor.prevY = ty;
              actor.interpValid = false;
            }
          }
          break;
        }
        case 118: // set story step cg >= a[0] (f.java:8717)
          if (this.storyStep <= (a[0] ?? 0)) this.storyStep = a[0] ?? 0;
          break;
        case 121: // add counter
          this.vars[7 + (a[0] ?? 0)] = (this.vars[7 + (a[0] ?? 0)] || 0) + 1;
          break;
        case 122: { // set entity visibility (f.java:8215)
          const vis = a[1] === 1;
          const pr = this.roomProps.find((p) => p.id === a[0]);
          if (pr) {
            pr.hidden = !vis;
            this._rebuildRoomCollision();
          }
          const npc = this.npcs.find((n) => n.id === a[0]);
          if (npc) npc.hidden = !vis;
          break;
        }
        case 123: // add popularity / run sub
          if (a[0] > 0) this.addPopularity(a[0]);
          break;
        case 126: // add objective + compass targets (f.java:8764)
          this._applyOp126(a);
          break;
        case 127: { // remove/complete objective (f.java:8849)
          const ob = this.objectives.find((o) => o.id === a[0]);
          if (ob) ob.done = true;
          break;
        }
        case 128: { // chapter / sub-chapter / room transition (f.java:8902)
          const destRoom = a[0] > 0 ? a[0] : this.roomId;
          const dx = a[1];
          const dy = a[2];
          const nextCj = a[3];
          const subIdx = a[4];
          if (!ctx.suppressBlockingUi) {
            if (nextCj > 0) {
              const idx = CHAPTERS.findIndex((c) => c.id === nextCj && c.subChapterIdx === -1);
              if (idx >= 0) {
                this.completedChapters.add(this.chapterIdx);
                this.unlockedChapterMax = Math.max(this.unlockedChapterMax, idx);
                uiAction = { type: 'chapter_complete', nextChapterIdx: idx, destRoom, destX: dx, destY: dy };
              }
            } else if (subIdx > 0) {
              const idx = CHAPTERS.findIndex((c) => c.id === CHAPTERS[this.chapterIdx].id && c.subChapterIdx >= 0);
              if (idx >= 0) {
                this.completedChapters.add(this.chapterIdx);
                this.unlockedChapterMax = Math.max(this.unlockedChapterMax, idx);
                uiAction = { type: 'chapter_complete', nextChapterIdx: idx, destRoom, destX: dx, destY: dy };
              }
            } else if (this.rooms.has(destRoom)) {
              this.enterRoom(destRoom, dx, dy);
              uiAction = { type: 'warped', roomId: destRoom };
            }
          }
          break;
        }
        case 129: { // player outfit remap E[] (f.java:8263)
          const variant = this.gender === 1 ? a[5] : a[1];
          if (variant >= 0) this.player.variant = variant;
          break;
        }
        case 132: { // call script id (f.java:8271)
          const sub = this._runScript(a[0], ctx, depth + 1);
          if (sub && !uiAction) uiAction = sub;
          break;
        }
        case 133: { // modify var N[a[0]] (f.java:8734)
          const idx = a[0];
          const mode = a[1];
          const val = a[2];
          if (idx >= 0 && idx < this.vars.length) {
            if (mode === 0) this.vars[idx] = val;
            else if (mode === 1) this.vars[idx] += val;
            else if (mode === 2) this.vars[idx] -= val;
          }
          break;
        }
        case 135: { // set door state (f.java:9023)
          const door = this.doors.find((d) => d.id === a[0]);
          if (door) {
            door.locked = a[1] === 1;
            this._rebuildRoomCollision();
          }
          break;
        }
        case 136: { // complete objective step (f.java:8876)
          const ob = this.objectives.find((o) => o.id === a[0]);
          if (ob) {
            if (ob.targets && ob.targets[a[1]]) ob.targets[a[1]] = null;
            if (!ob.targets || ob.targets.every((t) => !t)) ob.done = true;
          }
          break;
        }
        case 139: // unlock achievement (f.java:9032)
          if (a[0] >= 0 && a[0] < 31) this.achievements |= (1 << a[0]);
          break;
        case 143: { // add/remove friend (f.java:9048)
          const targetNpc = this._findActorById(a[0]);
          if (targetNpc && a[1] === 1) this._addFriend(targetNpc);
          break;
        }
        case 147: // ending credits (f.java:8309)
          if (!ctx.suppressBlockingUi) {
            uiAction = { type: 'ending_credits' };
          }
          break;
        case 151: { // dialogue box (f.java:9265)
          if (!ctx.suppressBlockingUi && !uiAction) {
            const text = this.str(a[0], null, true);
            const spk = this._findActorById(a[1]) || ctx.npc;
            const box = this.openDialogueBox({
              speakerId: spk?.castIdx ?? -1,
              speakerName: spk?.name || this.playerName,
              archetype: spk?.archetype ?? this.player.archetype,
              variant: spk?.variant ?? this.player.variant,
              text,
            });
            uiAction = { type: 'dialogue', box };
          }
          break;
        }
        case 154: { // start /DIA flirt encounter (f.java:9449)
          if (!ctx.suppressBlockingUi) {
            const diaId = a[0];
            if (this.diaBank.has(diaId)) {
              this.startDiaEncounter(diaId, ctx.npc || null);
              uiAction = { type: 'flirt', diaId, npc: ctx.npc || null };
            }
          }
          break;
        }
        case 157: { // walk actor to (a[1], a[2]) (f.java:9563)
          const actor = this._findActorById(a[0]);
          if (actor && actor !== this.player && a[1] >= 0 && a[2] >= 0) {
            const room = this.rooms.get(this.roomId);
            if (room && a[1] < room.pxW && a[2] < room.pxH) {
              actor.hidden = false;
              actor.walkTarget = { x: a[1], y: a[2] };
              actor.behavior = 'walk';
            }
          }
          break;
        }
        default:
          break;
      }
    }
    return uiAction;
  }

  _evalScriptVar(code) {
    if (code === 1) return this.storyStep;
    if (code >= 3 && code <= 9) return this.vars[code - 3] || 0;
    if (code >= 11 && code <= 18) return this.vars[code - 4] || 0;
    if (code === 19) return (CHAPTERS[this.chapterIdx]?.id ?? 11) - 10;
    if (code === 21 || code === 22) return this.vars[code - 6] || 0;
    return 0;
  }

  _findActorById(actorId) {
    if (actorId === -2) return this.player;
    return this.npcs.find((n) => n.id === actorId || n.id === actorId + 10000) || null;
  }

  _addFriend(npc) {
    if (!npc) return;
    const keyName = npc.name || '';
    const existing = this.friends.find((f) => (
      (npc.castIdx !== undefined && f.castIdx === npc.castIdx && f.name === keyName) ||
      (keyName && f.name === keyName)
    ));
    if (!existing) {
      this.friends.push({
        id: npc.id,
        castIdx: npc.castIdx,
        name: keyName,
        archetype: npc.archetype,
        variant: npc.variant,
        flirted: Boolean(npc.flirted),
      });
    } else if (npc.flirted) {
      existing.flirted = true;
    }
  }

  /** Port of f.java:5419-5482 (S()) & d.java:976-1093 — update G=18 objective compass arrow. */
  _updateCompass() {
    const activeObj = this.objectives.find((o) => !o.done && o.targets && o.targets.some(Boolean));
    if (!activeObj) {
      this.compass.visible = false;
      return;
    }
    const tgt = activeObj.targets.find(Boolean);
    if (!tgt) {
      this.compass.visible = false;
      return;
    }

    let wx = tgt.x;
    let wy = tgt.y;
    let targetRoom = tgt.roomId || this.roomId;

    if (targetRoom !== this.roomId) {
      // S() portal routing: exact room match -> Campus (5) -> any enabled portal
      const exact = this.portals.find((p) => p.enabled && p.destRoom === targetRoom);
      const viaCampus = this.portals.find((p) => p.enabled && p.destRoom === 5);
      const anyP = this.portals.find((p) => p.enabled);
      const chosen = exact || viaCampus || anyP;
      if (!chosen) {
        this.compass.visible = false;
        return;
      }
      wx = chosen.x + (chosen.w >> 1);
      wy = chosen.y + (chosen.h >> 1);
    }

    const sxRaw = wx - this.cam.x;
    const syRaw = HUD_H + wy - this.cam.y;
    const onScreen = sxRaw >= 0 && sxRaw <= VIEW_W && syRaw >= HUD_H && syRaw <= VIEW_H;
    const atTarget = onScreen && Math.abs(wx - this.player.x) < 36 && Math.abs(wy - this.player.y) < 36;

    let screenX = sxRaw;
    let screenY = syRaw;
    let animDir = 28; // bounce on target

    if (!onScreen) {
      screenX = Math.max(10, Math.min(166, sxRaw));
      screenY = Math.max(70, Math.min(200, syRaw));
      if (screenX < 53 && screenY > 168) screenY = 168;

      if (screenX > 10 && screenX < 166) {
        animDir = screenY < this.player.y ? 29 : 33;
      } else if (screenY > 70 && screenY < 200) {
        animDir = screenX > this.player.x ? 31 : 35;
      } else if (screenX > this.player.x) {
        animDir = screenY < this.player.y ? 30 : 32;
      } else {
        animDir = screenY < this.player.y ? 36 : 34;
      }
    }

    this.compass = {
      visible: true,
      worldX: wx,
      worldY: wy,
      screenX,
      screenY,
      animDir,
      targetRoom,
      atTarget,
    };
  }

  /** Step walking, standing/chatting, and sitting classmates cleanly (port of d.java:3632-3735). */
  stepNpcs(dtMs = 66) {
    const px = this.player.x;
    const py = this.player.y;

    for (const npc of this.npcs) {
      if (npc.hidden) continue;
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

      // Scripted walkTarget (op 157) or G=20 patrol waypoints
      const target = npc.walkTarget || (npc.waypoints && npc.waypoints.length >= 2
        ? npc.waypoints[npc.wpIdx % npc.waypoints.length]
        : null);

      if (!target) {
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

      const vx = target.x - npc.x;
      const vy = target.y - npc.y;
      const d = Math.hypot(vx, vy);
      if (d <= 3) {
        npc.x = target.x;
        npc.y = target.y;
        if (npc.walkTarget) {
          npc.walkTarget = null;
          npc.behavior = 'stand';
          npc.walking = false;
          npc.poseAnim = npc.dir;
        } else {
          npc.wpIdx = (npc.wpIdx + 1) % npc.waypoints.length;
          npc.pauseTimerMs = target.pauseMs || (1500 + ((npc.id * 37 + npc.wpIdx * 410) % 1800));
          npc.walking = false;
          npc.poseAnim = target.waitAnim > 0 ? target.waitAnim : npc.dir;
        }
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
      if (!this.isPixelBlocked(this.roomId, nx, ny, { ignoreActors: true })) {
        npc.x = nx;
        npc.y = ny;
        npc.walking = true;
        npc.poseAnim = 4 + npc.dir;
      } else {
        npc.wpIdx = npc.waypoints ? (npc.wpIdx + 1) % npc.waypoints.length : 0;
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

  /** Port of d.java:2464-2506 (H()) & f.java:10329-10342 — find active G=52 camera bounds zone. */
  getActiveBounds(room = this.rooms.get(this.roomId), px = this.player.x, py = this.player.y) {
    if (!room) return { x: 0, y: 0, w: VIEW_W, h: GAME_VIEW_H };
    if (room.bounds && room.bounds.length > 0) {
      const specific = room.bounds.find((b) => !b.isFallback && this._isInsideRect(px, py, b));
      if (specific) return specific;
      const fallback = room.bounds.find((b) => b.isFallback);
      if (fallback) return fallback;
    }
    return { x: 0, y: 0, w: room.pxW, h: room.pxH };
  }

  updateCamera(snap = false, viewW = VIEW_W, gameViewH = GAME_VIEW_H) {
    const room = this.rooms.get(this.roomId);
    if (!room) return;
    this.cam.prevX = this.cam.x;
    this.cam.prevY = this.cam.y;

    const b = this.getActiveBounds(room, this.player.x, this.player.y);
    const bx = b.x + (b.ox || 0);
    const by = b.y + (b.oy || 0);
    const bw = Math.max(1, b.w);
    const bh = Math.max(1, b.h);

    // d.java:2479-2505: center when viewport >= zone dim, else clamp inside [bx, bx + bw - viewW]
    let tx;
    if (viewW >= bw) {
      tx = bx + ((bw - viewW) >> 1);
    } else {
      tx = Math.max(bx, Math.min(bx + bw - viewW, this.player.x - (viewW >> 1)));
    }

    let ty;
    if (gameViewH >= bh) {
      ty = by + ((bh - gameViewH) >> 1);
    } else {
      ty = Math.max(by, Math.min(by + bh - gameViewH, this.player.y - (gameViewH >> 1)));
    }

    this.cam.x = Math.round(tx);
    this.cam.y = Math.round(ty);
    if (snap) {
      this.cam.prevX = this.cam.x;
      this.cam.prevY = this.cam.y;
      this.cam.interpValid = false;
    } else {
      this.cam.interpValid = true;
    }
    this._updateCompass();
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
      if (npc.hidden) continue;
      const d = Math.hypot(npc.x - this.player.x, npc.y - this.player.y);
      if (d < bestD) {
        bestD = d;
        best = npc;
      }
    }
    return best;
  }

  findNearbyPortal() {
    for (const portal of this.portals) {
      if (!portal.enabled) continue;
      if (this._isInsideRect(this.player.x, this.player.y, portal) ||
          Math.hypot(this.player.x - (portal.x + portal.w / 2), this.player.y - (portal.y + portal.h / 2)) <= 36) {
        return portal;
      }
    }
    return null;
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
        if (this.activeNpc) {
          this.activeNpc.flirted = true;
          this._addFriend(this.activeNpc);
        }
        for (const ob of this.objectives) {
          if (ob.diaId === this.activeDiaId) ob.done = true;
        }
        const leveled = this.addPopularity(35);
        this._updateCompass();
        return { done: true, won: true, leveled };
      }
      return { done: true, won };
    }
    return { done: false, won: this.activeDiaState.won };
  }

  /** Port of d.java:1675-1704 — award popularity & advance level against LEVEL_THRESHOLDS (d.f[]). */
  addPopularity(amount) {
    this.popularity += amount;
    this.xp += amount;
    this.popularityDelta = amount;
    const threshold = LEVEL_THRESHOLDS[Math.min(20, this.level)];
    this.maxPopularity = threshold;
    if (this.popularity >= threshold && this.level < 19) {
      this.level++;
      this.maxPopularity = LEVEL_THRESHOLDS[Math.min(20, this.level)];
      return true;
    }
    return false;
  }

  getLevelTitle() {
    return this.str(1684 + Math.min(19, this.level), null, true);
  }

  showToast(text, durationMs = 1800) {
    this.toast = { text: stripFormatMarkers(text), timerMs: durationMs };
  }

  serializeState() {
    return {
      gender: this.gender,
      playerName: this.playerName,
      chapterIdx: this.chapterIdx,
      unlockedChapterMax: this.unlockedChapterMax,
      roomId: this.roomId,
      playerX: this.player.x,
      playerY: this.player.y,
      playerDir: this.player.dir,
      level: this.level,
      xp: this.xp,
      popularity: this.popularity,
      achievements: this.achievements,
      completedDia: Array.from(this.completedDia),
      completedChapters: Array.from(this.completedChapters),
      collectedIds: Array.from(this.collectedIds),
      inventory: [...this.inventory],
      friends: this.friends.map((f) => ({ ...f })),
      objectives: this.objectives.map((o) => ({ ...o })),
      vars: [...this.vars],
    };
  }

  restoreState(save) {
    if (!save || typeof save !== 'object') return;
    this.gender = save.gender | 0;
    this.playerName = save.playerName || (this.gender === 0 ? 'Lena' : 'Ben');
    this.unlockedChapterMax = Math.max(0, save.unlockedChapterMax | 0);
    this.level = Math.max(0, Math.min(19, save.level | 0));
    this.xp = Math.max(0, save.xp | 0);
    this.popularity = Math.max(0, save.popularity ?? 20);
    this.maxPopularity = LEVEL_THRESHOLDS[Math.min(20, this.level)];
    this.achievements = save.achievements | 0;
    this.completedDia = new Set(Array.isArray(save.completedDia) ? save.completedDia : []);
    this.completedChapters = new Set(Array.isArray(save.completedChapters) ? save.completedChapters : []);
    this.collectedIds = new Set(Array.isArray(save.collectedIds) ? save.collectedIds : []);
    this.inventory = Array.isArray(save.inventory) ? [...save.inventory] : [];
    this.friends = Array.isArray(save.friends) ? save.friends.map((f) => ({ ...f })) : [];
    if (Array.isArray(save.vars) && save.vars.length === 17) this.vars = [...save.vars];

    const chIdx = Math.max(0, Math.min(CHAPTERS.length - 1, save.chapterIdx | 0));
    this.startChapter(chIdx, { gender: this.gender, playerName: this.playerName });
    if (save.roomId && this.rooms.has(save.roomId)) {
      const tx = Number.isFinite(save.playerX) ? save.playerX : null;
      const ty = Number.isFinite(save.playerY) ? save.playerY : null;
      this.enterRoom(save.roomId, tx, ty, { runEntryScript: true });
      if (Number.isFinite(save.playerDir)) this.player.dir = save.playerDir & 3;
    }
    if (Array.isArray(save.objectives) && save.objectives.length > 0) {
      this.objectives = save.objectives.map((o) => ({ ...o }));
    }
    this._updateCompass();
  }
}
