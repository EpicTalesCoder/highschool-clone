// Port of f.java:13643-14226 (Gameloft pack reader, serialized arrays & EN string banks)
import { u16LE, u32LE, s8, s16LE, s32LE } from './midp-graphics.js';

/**
 * Parse a Gameloft pack (either single-part or split into base + `.1` chunk).
 * Port of f.java:13643-13845
 */
export function parseGameloftPack(part0Buffer, part1Buffer = null, { stripTypeTag = false } = {}) {
  const b0 = part0Buffer instanceof Uint8Array ? part0Buffer : new Uint8Array(part0Buffer);
  const totalCount = u16LE(b0, 0);
  const numParts = u32LE(b0, 2);
  const rawEntries = [];

  if (numParts <= 1) {
    for (let i = 0; i < totalCount; i++) {
      const start = u32LE(b0, 6 + i * 4);
      const end = u32LE(b0, 6 + (i + 1) * 4);
      rawEntries.push(b0.subarray(start, end));
    }
  } else {
    const p0Count = u16LE(b0, 6);
    for (let i = 0; i < p0Count; i++) {
      const start = u32LE(b0, 8 + i * 4);
      const end = u32LE(b0, 8 + (i + 1) * 4);
      rawEntries.push(b0.subarray(start, end));
    }
    const rem = totalCount - p0Count;
    if (part1Buffer) {
      const b1 = part1Buffer instanceof Uint8Array ? part1Buffer : new Uint8Array(part1Buffer);
      for (let i = 0; i < rem; i++) {
        const start = u32LE(b1, i * 4);
        const end = u32LE(b1, (i + 1) * 4);
        rawEntries.push(b1.subarray(start, end));
      }
    } else {
      for (let i = 0; i < rem; i++) rawEntries.push(new Uint8Array(0));
    }
  }

  if (!stripTypeTag) return rawEntries;
  return rawEntries.map((entry) => {
    if (!entry || entry.length === 0) return { type: -1, data: new Uint8Array(0) };
    return { type: entry[0] & 0xff, data: entry.subarray(1) };
  });
}

/**
 * Port of f.java:13945-14036 (f.a(InputStream) serialized primitive/nested array decoder)
 */
export function readSerializedArray(bytes, startPos = 0) {
  const buf = bytes instanceof Uint8Array ? bytes : new Uint8Array(bytes);
  let p = startPos;

  function readRec() {
    const hdr = buf[p++] & 0xff;
    const widthFlag = hdr >> 4;
    const typeCode = hdr & 7;
    const len = (hdr & 8) !== 0 ? u16LE(buf, (p += 2) - 2) : buf[p++] & 0xff;

    if (typeCode === 0) {
      const out = new Array(len);
      for (let i = 0; i < len; i++) out[i] = s8(buf[p++]);
      return out;
    }
    if (typeCode === 1) {
      const out = new Array(len);
      if (widthFlag === 0) {
        for (let i = 0; i < len; i++) out[i] = s8(buf[p++]);
      } else {
        for (let i = 0; i < len; i++) {
          out[i] = s16LE(buf, p);
          p += 2;
        }
      }
      return out;
    }
    if (typeCode === 2) {
      const out = new Array(len);
      if (widthFlag === 0) {
        for (let i = 0; i < len; i++) out[i] = s8(buf[p++]);
      } else if (widthFlag === 1) {
        for (let i = 0; i < len; i++) {
          out[i] = s16LE(buf, p);
          p += 2;
        }
      } else {
        for (let i = 0; i < len; i++) {
          out[i] = s32LE(buf, p);
          p += 4;
        }
      }
      return out;
    }
    const nested = new Array(len);
    for (let i = 0; i < len; i++) nested[i] = readRec();
    return nested;
  }

  return readRec();
}

/**
 * Decode all 39 UTF-8 string banks from /EN + /EN.1.
 * Port of f.java:14110-14174
 */
export function decodeStringBanks(en0Buffer, en1Buffer) {
  const entries = parseGameloftPack(en0Buffer, en1Buffer, { stripTypeTag: true });
  const decoder = new TextDecoder('utf-8');
  const banks = new Map();

  for (const entry of entries) {
    if (!entry || entry.data.length < 5) continue;
    const b = entry.data;
    const bankId = b[0] & 0xff;
    const rawCount = u32LE(b, 1);
    const count = Math.min(512, rawCount);
    const offsets = new Uint32Array(count + 1);
    offsets[0] = 0;
    for (let i = 1; i <= count; i++) {
      offsets[i] = u32LE(b, 5 + (i - 1) * 4);
    }
    const base = 5 + count * 4;
    const list = new Array(count);
    for (let i = 0; i < count; i++) {
      const s = offsets[i];
      const e = offsets[i + 1];
      list[i] = e > s ? decoder.decode(b.subarray(base + s, base + e)) : '';
    }
    banks.set(bankId, list);
  }

  return banks;
}

/**
 * Port of f.java:14164-14174 & f.java:2661-2795: resolve global string ID and inline tokens.
 * - `\{female|male}` -> branches on gender (0=Lena/female, 1=Ben/male)
 * - `%l` / `%b` -> protagonist custom name or default Lena / Ben
 * - `\%A`..`\%G` -> numeric counters N[0..6]
 * - `%s0` -> parameter substitution
 * - `\[a|b|c]` -> inline portrait emote tags (stripped for clean display)
 */
export function getBankString(banks, gid) {
  if (!banks || gid < 0) return '';
  const bankId = gid >> 9;
  const idx = gid & 0x1ff;
  const list = banks.get(bankId);
  if (!list || idx >= list.length) return '';
  return list[idx] || '';
}

/**
 * Strip J2ME inline formatting tokens (`\^`, `\_`, `\0..\9`, bare `_`, `\[...]`)
 * for clean plain-text UI rendering (f.java:2661-2800, h.java:1349).
 */
export function stripFormatMarkers(str) {
  if (!str) return '';
  return String(str)
    .replace(/\\\[[^\]]*\]/g, '')
    .replace(/\\[\^_0-9]/g, '')
    .replace(/(^|[^\\])_/g, '$1');
}

export function resolveGameString(raw, {
  gender = 0,
  playerName = '',
  lenaName = 'Lena',
  benName = 'Ben',
  counters = null,
  params = null,
  stripEmoteTags = true,
  stripFormatting = false,
} = {}) {
  if (!raw) return '';
  let str = String(raw);

  // \%A .. \%G counters (f.java:2705-2773)
  if (str.includes('\\%')) {
    str = str.replace(/\\%([A-Ga-g])/g, (_, ch) => {
      const idx = ch.toUpperCase().charCodeAt(0) - 65;
      return counters && idx >= 0 && idx < counters.length ? String(counters[idx]) : '0';
    });
  }

  // \{female|male} gender branch (f.java:2663-2677)
  while (true) {
    const start = str.indexOf('\\{');
    if (start === -1) break;
    const bar = str.indexOf('|', start + 2);
    const end = bar !== -1 ? str.indexOf('}', bar + 1) : -1;
    if (bar === -1 || end === -1) break;
    const picked = gender === 0 ? str.slice(start + 2, bar) : str.slice(bar + 1, end);
    str = str.slice(0, start) + picked + str.slice(end + 1);
  }

  // %l / %b / %n protagonist names (f.java:2683-2697; EN[1717])
  const activeLena = gender === 0 && playerName ? playerName : lenaName;
  const activeBen = gender === 1 && playerName ? playerName : benName;
  const activeName = gender === 0 ? activeLena : activeBen;
  str = str.replace(/%l/g, activeLena).replace(/%b/g, activeBen).replace(/%n/g, activeName);

  // %s0..%s9 substitutions (f.java:14194-14226)
  if (params && params.length > 0) {
    str = str.replace(/%s(\d)/g, (m, d) => {
      const idx = Number(d);
      return idx < params.length ? String(params[idx]) : m;
    });
  }

  // Bare '_' is a zero-width line-wrap hint in J2ME BSprite font (h.java:1349) — never printed
  str = str.replace(/(^|[^\\])_/g, '$1');

  // Optional strip \[0|0|4] inline emote tokens (f.java:2775-2801)
  if (stripEmoteTags) {
    str = str.replace(/\\\[[^\]]*\]/g, '');
  }

  if (stripFormatting) {
    str = str.replace(/\\[\^_0-9]/g, '');
  }

  return str;
}

/**
 * Decode a PackLoader helper that fetches all packs in parallel from assets/packs/.
 */
export async function loadAllPacks(baseUrl = './assets/packs', fetcher = null) {
  const packNames = [
    '0', '2', '3', '4', '5', '6', '7', '999',
    '32', '33', '34', '35', '36', '37', '38', '39',
    '40', '41', '42', '43', '44', '45', '46', '47', '48', '49',
    '51', '52', '55', '56',
    'CHARACTERS', 'CHARACTERS.1',
    'CHUBBYGIRL_MM', 'DIA', 'EN', 'EN.1',
    'GIANTGUY_MM', 'SKINNYGIRL_MM', 'SKINNYGUY_MM', 'STRONGGUY_MM', 'TILESETS',
  ];

  const loadOne = fetcher || (async (name) => {
    const res = await fetch(`${baseUrl}/${name}`);
    if (!res.ok) throw new Error(`Failed to fetch pack ${name}: ${res.status}`);
    return new Uint8Array(await res.arrayBuffer());
  });

  const raw = {};
  await Promise.all(packNames.map(async (name) => {
    raw[name] = await loadOne(name);
  }));

  return raw;
}
