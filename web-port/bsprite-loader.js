// Port of h.java:109-1257, 1905-1998 & g.java:102-129 (Gameloft BSprite v2 0x05df decoder & renderer)
import {
  s8, u8, u16LE, s16LE, u32LE, s32LE,
  drawRectMIDP, drawLineMIDP, argbIntToCss, rgbIntToCss,
} from './midp-graphics.js';

// Port of g.java:102-129: J2ME/MIDP transform -> BSprite transform
export const MIDP_TO_BS_TRANS = [0, 2, 1, 3, 5, 4, 7, 6];
// Port of h.java:91-94: flag composition tables
const FLAG_FLIP_X = [1, 0, 3, 2, 6, 7, 4, 5];
const FLAG_FLIP_Y = [2, 3, 0, 1, 5, 4, 7, 6];
const FLAG_ROT_90 = [4, 5, 6, 7, 3, 2, 1, 0];

/**
 * Port of h.java:699-777: decode palette table (ARGB8888 / ARGB4444 / ARGB1555 / RGB565).
 */
function decodePalette(bytes, pos, palFmt, nColors) {
  const pal = new Uint32Array(nColors);
  let hasAlpha = false;
  let hasTranslucent = false;

  if (palFmt === -30584) {
    // 0x8888 ARGB8888
    for (let i = 0; i < nColors; i++) {
      const c = u32LE(bytes, pos);
      pos += 4;
      const a = c >>> 24;
      if (a !== 0xff) {
        hasAlpha = true;
        if (a !== 0) hasTranslucent = true;
      }
      pal[i] = c >>> 0;
    }
  } else if (palFmt === 17476) {
    // 0x4444 ARGB4444
    for (let i = 0; i < nColors; i++) {
      const v = u16LE(bytes, pos);
      pos += 2;
      const a = (v & 0xf000) >>> 12;
      if (a !== 0x0f) {
        hasAlpha = true;
        if (a !== 0) hasTranslucent = true;
      }
      pal[i] = (
        ((v & 0xf000) << 16) | ((v & 0xf000) << 12) |
        ((v & 0x0f00) << 12) | ((v & 0x0f00) << 8) |
        ((v & 0x00f0) << 8) | ((v & 0x00f0) << 4) |
        ((v & 0x000f) << 4) | (v & 0x000f)
      ) >>> 0;
    }
  } else if (palFmt === 21781) {
    // 0x5515 ARGB1555
    for (let i = 0; i < nColors; i++) {
      const v = u16LE(bytes, pos);
      pos += 2;
      let a = 0xff000000;
      if ((v & 0x8000) === 0) {
        a = 0;
        hasAlpha = true;
      }
      let rgb = ((v & 0x7c00) << 9) | ((v & 0x03e0) << 6) | ((v & 0x001f) << 3);
      if (rgb === 0xf800f8) rgb = 0xff00ff;
      pal[i] = (a | rgb) >>> 0;
    }
  } else if (palFmt === 25861) {
    // 0x6505 RGB565 (0xF81F transparent)
    for (let i = 0; i < nColors; i++) {
      const v = u16LE(bytes, pos);
      pos += 2;
      let a = 0xff000000;
      if (v === 63519) {
        a = 0;
        hasAlpha = true;
      }
      let rgb = ((v & 0xf800) << 8) | ((v & 0x07e0) << 5) | ((v & 0x001f) << 3);
      if (rgb === 0xf800f8) rgb = 0xff00ff;
      pal[i] = (a | rgb) >>> 0;
    }
  } else {
    throw new Error(`Unsupported BSprite palFmt 0x${(palFmt & 0xffff).toString(16)}`);
  }

  return { pal, pos, hasAlpha, hasTranslucent };
}

/**
 * Port of h.java:1144-1257: decode indexed module pixels.
 */
export function decodeModulePixels(pixFmt, data, pal, w, h, maskT, shiftU) {
  const total = w * h;
  const out = new Uint32Array(total);
  let di = 0;
  let si = 0;

  if (pixFmt === 25840 || pixFmt === -22976) {
    while (di < total && si < data.length) {
      const b = data[si++] & 0xff;
      const col = pal[b & maskT];
      let run = b >> shiftU;
      while (run-- >= 0 && di < total) {
        out[di++] = col;
      }
    }
  } else if (pixFmt === 10225) {
    while (di < total && si < data.length) {
      const b = data[si++] & 0xff;
      if (b > 127) {
        const col = pal[data[si++] & 0xff];
        let run = b - 128;
        while (run-- > 0 && di < total) out[di++] = col;
      } else {
        out[di++] = pal[b];
      }
    }
  } else if (pixFmt === 22258) {
    while (di < total && si < data.length) {
      let c = s8(data[si++]);
      if (c < 0) {
        c += 128;
        do {
          out[di++] = pal[data[si++] & 0xff];
        } while (--c > 0 && di < total);
      } else {
        const col = pal[data[si++] & 0xff];
        do {
          out[di++] = col;
        } while (--c > 0 && di < total);
      }
    }
  } else if (pixFmt === 5632) {
    let nBytes = (total + ((total & 1) === 0 ? 0 : 2)) >> 1;
    while (--nBytes >= 0 && si < data.length) {
      const b = data[si++];
      if (di < total) out[di++] = pal[(b >> 4) & 15];
      if (di < total) out[di++] = pal[b & 15];
    }
  } else if (pixFmt === 1024) {
    let nBytes = (total + ((total & 3) === 0 ? 0 : 4)) >> 2;
    while (--nBytes >= 0 && si < data.length) {
      const b = data[si++];
      if (di < total) out[di++] = pal[(b >> 6) & 3];
      if (di < total) out[di++] = pal[(b >> 4) & 3];
      if (di < total) out[di++] = pal[(b >> 2) & 3];
      if (di < total) out[di++] = pal[b & 3];
    }
  } else if (pixFmt === 512) {
    let nBytes = (total + ((total & 7) === 0 ? 0 : 8)) >> 3;
    while (--nBytes >= 0 && si < data.length) {
      const b = data[si++];
      for (let bit = 7; bit >= 0 && di < total; bit--) {
        out[di++] = pal[(b >> bit) & 1];
      }
    }
  } else if (pixFmt === 22018) {
    while (di < total && si < data.length) {
      out[di++] = pal[data[si++] & 0xff];
    }
  } else {
    throw new Error(`Unsupported BSprite pixFmt ${pixFmt}`);
  }
  return out;
}

/**
 * Port of h.java:1905-1989: transform ARGB pixel buffer by BSprite transform code (0..7).
 */
export function transformArgbBuffer(src, w, h, trans) {
  const t = trans & 7;
  if (t === 0) return { data: src, w, h };
  const dst = new Uint32Array(w * h);
  let di = 0;
  let si = 0;

  switch (t) {
    case 1: // flip X
      for (let y = 0; y < h; y++) {
        const row = y * w;
        for (let x = 0; x < w; x++) dst[row + (w - 1 - x)] = src[row + x];
      }
      return { data: dst, w, h };
    case 2: // flip Y
      for (let y = 0; y < h; y++) {
        const srcRow = (h - 1 - y) * w;
        const dstRow = y * w;
        for (let x = 0; x < w; x++) dst[dstRow + x] = src[srcRow + x];
      }
      return { data: dst, w, h };
    case 3: // rot 180
      si = w * h - 1;
      while (si >= 0) dst[di++] = src[si--];
      return { data: dst, w, h };
    case 4: {
      // h.java:1939-1950 + f.java:13910-13917 (var1=dstW=h, var2=dstH=w)
      di = w * h;
      for (let x = w - 1; x >= 0; x--) {
        let k = x;
        for (let y = h - 1; y >= 0; y--, k += w) dst[--di] = src[k];
      }
      return { data: dst, w: h, h: w };
    }
    case 5: {
      // h.java:1951-1962 + f.java:13910-13917 (TRANS_ROT90)
      di = w * h;
      for (let x = 0; x < w; x++) {
        let k = x;
        for (let y = h - 1; y >= 0; y--, k += w) dst[--di] = src[k];
      }
      return { data: dst, w: h, h: w };
    }
    case 6: {
      // h.java:1963-1974 + f.java:13910-13917 (TRANS_ROT270)
      di = w * h;
      si = w * h - 1;
      for (let x = w - 1; x >= 0; x--) {
        let k = si--;
        for (let y = h - 1; y >= 0; y--, k -= w) dst[--di] = src[k];
      }
      return { data: dst, w: h, h: w };
    }
    case 7: {
      // h.java:1975-1986 + f.java:13910-13917
      di = w * h;
      let base = w * h - w;
      for (let x = w - 1; x >= 0; x--) {
        let k = base++;
        for (let y = h - 1; y >= 0; y--, k -= w) dst[--di] = src[k];
      }
      return { data: dst, w: h, h: w };
    }
  }
  return { data: src, w, h };
}

export class BSprite {
  constructor(data, spriteId = -1, { hasPackFlag = false } = {}) {
    this.spriteId = spriteId;
    this.flags = 0;
    this.curPal = 0;
    this.curModuleMap = -1;
    this.moduleMaps = new Map();
    this.modules = [];
    this.fmodules = [];
    this.frames = [];
    this.frameBounds = [];
    this.aframes = [];
    this.anims = [];
    this.palettes = [];
    this.nPalettes = 0;
    this.nColors = 0;
    this.pixFmt = 0;
    this.maskT = 1;
    this.shiftU = 0;
    this.hasAlpha = false;
    this.hasTranslucent = false;
    this.moduleData = [];
    this.sharedDataOwner = null;
    this._canvasCache = new Map();

    const bytes = data instanceof Uint8Array ? data : new Uint8Array(data);
    this._parse(bytes, hasPackFlag ? 1 : 0);
  }

  _parse(bytes, startPos) {
    // Port of h.java:113-399
    let pos = startPos;
    const ver = u16LE(bytes, pos);
    pos += 2;
    if (ver !== 0x05df) {
      throw new Error(`BSprite[${this.spriteId}]: expected 0x05df, got 0x${ver.toString(16)}`);
    }
    this.flags = u32LE(bytes, pos);
    pos += 4;

    // Modules (h.java:113-267)
    const nMod = u16LE(bytes, pos);
    pos += 2;
    for (let i = 0; i < nMod; i++) {
      const tag = bytes[pos++] & 0xff;
      const m = { kind: 0, color: 0, x: 0, y: 0, w: 0, h: 0, extra: null };
      let hasColor = false;
      let hasXY = false;
      let hasWH = false;
      let extraShorts = 0;

      if (tag === 0) {
        m.kind = 0;
        hasXY = true;
        hasWH = true;
      } else if (tag === 255) {
        m.kind = 1;
        hasColor = true;
        hasWH = true;
      } else if (tag === 254) {
        m.kind = 2;
        hasColor = true;
        hasWH = true;
      } else if (tag === 253) {
        m.kind = 5;
        hasWH = true;
      } else if (tag === 252 || tag === 251) {
        m.kind = tag === 252 ? 3 : 4;
        hasColor = true;
        hasWH = true;
        extraShorts = 2;
      } else if (tag === 250 || tag === 249) {
        m.kind = tag === 250 ? 6 : 7;
        hasColor = true;
        extraShorts = 4;
      }

      if (hasColor) {
        m.color = s32LE(bytes, pos);
        pos += 4;
      }
      if (hasXY && (this.flags & 32) !== 0) {
        m.x = s16LE(bytes, pos);
        m.y = s16LE(bytes, pos + 2);
        pos += 4;
      }
      if (hasWH) {
        m.w = bytes[pos++] & 0xff;
        m.h = bytes[pos++] & 0xff;
      }
      if (extraShorts > 0) {
        m.extra = [];
        for (let k = 0; k < extraShorts; k++) {
          m.extra.push(s16LE(bytes, pos));
          pos += 2;
        }
      }
      this.modules.push(m);
    }

    // FModules (h.java:269-286)
    const nFm = u16LE(bytes, pos);
    pos += 2;
    for (let i = 0; i < nFm; i++) {
      this.fmodules.push({
        modIdLo: bytes[pos++] & 0xff,
        ox: s8(bytes[pos++]),
        oy: s8(bytes[pos++]),
        flags: bytes[pos++] & 0xff,
      });
    }

    // Frames (h.java:288-301)
    const nFr = u16LE(bytes, pos);
    pos += 2;
    for (let i = 0; i < nFr; i++) {
      this.frames.push({
        fmCount: bytes[pos++] & 0xff,
        firstFm: u16LE(bytes, pos),
      });
      pos += 2;
    }

    // AFrames (h.java:303-322)
    const nAf = u16LE(bytes, pos);
    pos += 2;
    for (let i = 0; i < nAf; i++) {
      this.aframes.push({
        frameIdLo: bytes[pos++] & 0xff,
        time: bytes[pos++] & 0xff,
        ox: s8(bytes[pos++]),
        oy: s8(bytes[pos++]),
        flags: bytes[pos++] & 0xff,
      });
    }

    // Anims (h.java:324-337)
    const nAn = u16LE(bytes, pos);
    pos += 2;
    for (let i = 0; i < nAn; i++) {
      this.anims.push({
        afCount: bytes[pos++] & 0xff,
        firstAf: u16LE(bytes, pos),
      });
      pos += 2;
    }

    // Palettes & Pixel Bytes (h.java:693-827)
    if (nMod > 0 && (this.flags & 0x01000000) !== 0 && pos < bytes.length) {
      const palFmt = s16LE(bytes, pos);
      pos += 2;
      this.nPalettes = bytes[pos++] & 0xff;
      let nCols = bytes[pos++] & 0xff;
      if (nCols === 0) nCols = 256;
      this.nColors = nCols;

      for (let p = 0; p < this.nPalettes; p++) {
        const res = decodePalette(bytes, pos, palFmt, nCols);
        pos = res.pos;
        if (res.hasAlpha) this.hasAlpha = true;
        if (res.hasTranslucent) this.hasTranslucent = true;
        this.palettes.push(res.pal);
      }

      this.pixFmt = s16LE(bytes, pos);
      pos += 2;
      if (this.pixFmt === 25840 || this.pixFmt === -22976) {
        let maskBits = this.nColors - 1;
        this.maskT = 1;
        this.shiftU = 0;
        while (maskBits !== 0) {
          maskBits >>= 1;
          this.maskT <<= 1;
          this.shiftU++;
        }
        this.maskT--;
      }

      // h.java:813-822: each module has interleaved [length][pixelBytes]
      for (let i = 0; i < nMod; i++) {
        let len = 0;
        if ((this.flags & 128) !== 0) {
          len = u32LE(bytes, pos);
          pos += 4;
        } else {
          len = u16LE(bytes, pos);
          pos += 2;
        }
        this.moduleData.push(bytes.subarray(pos, pos + len));
        pos += len;
      }
    }

    // Precompute frame bounds (h.java:367-390)
    for (let f = 0; f < this.frames.length; f++) {
      this.frameBounds.push(this.computeFrameBounds(f));
    }
  }

  /** Port of h.java:413-431 (register *_MM module map) */
  setModuleMap(mapId, mapBytes) {
    const arr = new Int16Array(this.modules.length);
    for (let i = 0; i < arr.length; i++) arr[i] = i;
    if (mapBytes && mapBytes.length > 0) {
      let p = 0;
      while (p + 3 < mapBytes.length) {
        const fromId = u16LE(mapBytes, p);
        const toId = u16LE(mapBytes, p + 2);
        p += 4;
        if (fromId < arr.length) arr[fromId] = toId;
      }
    }
    this.moduleMaps.set(mapId, arr);
  }

  shareDataFrom(other) {
    this.sharedDataOwner = other;
  }

  setPalette(palIdx) {
    if (palIdx >= 0 && palIdx < this.getPaletteCount()) {
      this.curPal = palIdx;
    }
  }

  getPaletteCount() {
    return this.sharedDataOwner ? this.sharedDataOwner.nPalettes : this.nPalettes;
  }

  setLineSpacing(s) {
    // compatibility helper
    this.lineSpacing = s;
  }

  getFrameCount() {
    return this.frames.length;
  }

  getAnimCount() {
    return this.anims.length;
  }

  getAFrameCount(animIdx) {
    const a = this.anims[animIdx];
    return a ? a.afCount : 0;
  }

  getAFrameDuration(animIdx, afIdx) {
    const a = this.anims[animIdx];
    if (!a) return 0;
    const af = this.aframes[a.firstAf + afIdx];
    return af ? af.time : 0;
  }

  getAFrameId(animIdx, afIdx) {
    const a = this.anims[animIdx];
    if (!a) return -1;
    const af = this.aframes[a.firstAf + afIdx];
    if (!af) return -1;
    return af.frameIdLo | ((af.flags & 0xc0) << 2);
  }

  getFrameModuleOffsetX(frameIdx, fmIdx) {
    const fr = this.frames[frameIdx];
    if (!fr) return 0;
    const fm = this.fmodules[fr.firstFm + fmIdx];
    return fm ? fm.ox : 0;
  }

  getFrameModuleOffsetY(frameIdx, fmIdx) {
    const fr = this.frames[frameIdx];
    if (!fr) return 0;
    const fm = this.fmodules[fr.firstFm + fmIdx];
    return fm ? fm.oy : 0;
  }

  getFrameBounds(frameIdx) {
    return this.frameBounds[frameIdx] || { x: 0, y: 0, w: 0, h: 0 };
  }

  computeFrameBounds(frameIdx, flags = 0) {
    const box = [0x7fffffff, 0x7fffffff, -0x7fffffff, -0x7fffffff];
    this._drawFrameInternal(null, frameIdx, 0, 0, flags, box);
    if (box[0] === 0x7fffffff) return { x: 0, y: 0, w: 0, h: 0 };
    return { x: box[0], y: box[1], w: box[2] - box[0], h: box[3] - box[1] };
  }

  computeAnimFrameBounds(animIdx, afIdx, flags = 0) {
    const a = this.anims[animIdx];
    if (!a || afIdx < 0 || afIdx >= a.afCount) return { x: 0, y: 0, w: 0, h: 0 };
    const af = this.aframes[a.firstAf + afIdx];
    const frameId = af.frameIdLo | ((af.flags & 0xc0) << 2);
    let ox = af.ox;
    let oy = af.oy;
    let t = af.flags & 15;
    if (flags & 1) {
      t = FLAG_FLIP_X[t & 7] | (t & ~7);
      ox = -ox;
    }
    if (flags & 2) {
      t = FLAG_FLIP_Y[t & 7] | (t & ~7);
      oy = -oy;
    }
    if (flags & 4) {
      t = FLAG_ROT_90[t & 7] | (t & ~7);
      const tmp = ox;
      ox = -oy;
      oy = tmp;
    }
    const box = [0x7fffffff, 0x7fffffff, -0x7fffffff, -0x7fffffff];
    this._drawFrameInternal(null, frameId, ox, oy, t, box);
    if (box[0] === 0x7fffffff) return { x: 0, y: 0, w: 0, h: 0 };
    return { x: box[0], y: box[1], w: box[2] - box[0], h: box[3] - box[1] };
  }

  decodeModuleARGB(modIdx, palIdx = this.curPal) {
    const owner = this.sharedDataOwner || this;
    const mod = owner.modules[modIdx];
    if (!mod || mod.kind !== 0 || mod.w <= 0 || mod.h <= 0) return null;
    const data = owner.moduleData[modIdx];
    const pal = owner.palettes[palIdx] || owner.palettes[0];
    if (!data || !pal) return null;
    return decodeModulePixels(owner.pixFmt, data, pal, mod.w, mod.h, owner.maskT, owner.shiftU);
  }

  _getModuleCanvas(modIdx, trans, palIdx) {
    const key = `${modIdx}:${palIdx}:${trans & 7}`;
    let c = this._canvasCache.get(key);
    if (c) return c;

    const owner = this.sharedDataOwner || this;
    const mod = owner.modules[modIdx];
    if (!mod || mod.kind !== 0 || mod.w <= 0 || mod.h <= 0) return null;
    const argb = this.decodeModuleARGB(modIdx, palIdx);
    if (!argb) return null;

    const tr = transformArgbBuffer(argb, mod.w, mod.h, trans & 7);
    if (typeof document === 'undefined') return null;

    c = document.createElement('canvas');
    c.width = tr.w;
    c.height = tr.h;
    const cctx = c.getContext('2d');
    const imgData = cctx.createImageData(tr.w, tr.h);
    const dst = imgData.data;
    const pixels = tr.data;
    for (let i = 0; i < pixels.length; i++) {
      const p = pixels[i];
      const o = i * 4;
      dst[o] = (p >>> 16) & 0xff;
      dst[o + 1] = (p >>> 8) & 0xff;
      dst[o + 2] = p & 0xff;
      dst[o + 3] = (p >>> 24) & 0xff;
    }
    cctx.putImageData(imgData, 0, 0);
    this._canvasCache.set(key, c);
    return c;
  }

  resolveModuleId(modIdx) {
    if (this.curModuleMap >= 0) {
      const map = this.moduleMaps.get(this.curModuleMap);
      if (map && modIdx >= 0 && modIdx < map.length) {
        const mapped = map[modIdx];
        if (mapped >= 0 && mapped < (this.sharedDataOwner || this).modules.length) {
          return mapped;
        }
      }
    }
    return modIdx;
  }

  getNonEmptyAnimFrame(animIdx, preferredAfIdx = 0) {
    const a = this.anims[animIdx];
    if (!a || a.afCount <= 0) return 0;
    const total = a.afCount;
    const start = ((preferredAfIdx % total) + total) % total;
    for (let step = 0; step < total; step++) {
      const cand = (start + step) % total;
      const af = this.aframes[a.firstAf + cand];
      if (!af) continue;
      const frId = af.frameIdLo | ((af.flags & 0xc0) << 2);
      const b = this.frameBounds[frId];
      if (b && b.w > 0 && b.h > 0) return cand;
    }
    return start;
  }

  drawModule(ctx, modIdx, x, y, trans = 0, palIdx = this.curPal) {
    // Port of h.java:971-1068: map module ID once via curModuleMap
    const resolvedMod = this.resolveModuleId(modIdx);
    const owner = this.sharedDataOwner || this;
    const mod = owner.modules[resolvedMod];
    if (!mod) return;

    let w = mod.w;
    let h = mod.h;
    if (trans & 4) {
      const tmp = w;
      w = h;
      h = tmp;
    }

    if (mod.kind !== 0) {
      if (!ctx) return;
      // h.java:996-1003: MIDP Graphics treats alpha 0x00 and 0xff as opaque
      const aByte = (mod.color >>> 24) & 0xff;
      const css = (aByte === 0 || aByte === 0xff) ? rgbIntToCss(mod.color) : argbIntToCss(mod.color);
      ctx.fillStyle = css;
      if (mod.kind === 1) {
        drawRectMIDP(ctx, x, y, Math.max(0, w - 1), Math.max(0, h - 1), css);
      } else if (mod.kind === 2) {
        ctx.fillRect(Math.round(x), Math.round(y), w, h);
      } else if ((mod.kind === 3 || mod.kind === 4) && mod.extra) {
        // h.java:1005-1031: drawArc / fillArc
        let startDeg = mod.extra[0];
        let arcDeg = mod.extra[1];
        if (trans & 1) startDeg = 90 - startDeg;
        if (trans & 2) {
          startDeg = -startDeg;
          arcDeg = -arcDeg;
        }
        if (trans & 4) startDeg -= 90;
        const rx = w / 2;
        const ry = h / 2;
        if (rx > 0 && ry > 0 && arcDeg !== 0) {
          const cx = Math.round(x) + rx;
          const cy = Math.round(y) + ry;
          const a0 = (-startDeg * Math.PI) / 180;
          const a1 = (-(startDeg + arcDeg) * Math.PI) / 180;
          const ccw = arcDeg > 0;
          ctx.beginPath();
          if (mod.kind === 4) ctx.moveTo(cx, cy);
          ctx.ellipse(cx, cy, rx, ry, 0, a0, a1, ccw);
          if (mod.kind === 4) {
            ctx.closePath();
            ctx.fill();
          } else {
            ctx.strokeStyle = css;
            ctx.lineWidth = 1;
            ctx.stroke();
          }
        }
      } else if (mod.kind === 6 && mod.extra) {
        const [x1, y1, x2, y2] = mod.extra;
        drawLineMIDP(ctx, x, y, x + x1, y + y1, css);
        drawLineMIDP(ctx, x + x1, y + y1, x + x2, y + y2, css);
        drawLineMIDP(ctx, x, y, x + x2, y + y2, css);
      } else if (mod.kind === 7 && mod.extra) {
        const [x1, y1, x2, y2] = mod.extra;
        ctx.beginPath();
        ctx.moveTo(Math.round(x), Math.round(y));
        ctx.lineTo(Math.round(x + x1), Math.round(y + y1));
        ctx.lineTo(Math.round(x + x2), Math.round(y + y2));
        ctx.closePath();
        ctx.fill();
      }
      return;
    }

    if (!ctx || w <= 0 || h <= 0) return;
    const c = this._getModuleCanvas(resolvedMod, trans, palIdx);
    if (c) {
      ctx.drawImage(c, Math.round(x), Math.round(y));
    }
  }

  _drawFrameInternal(ctx, frameIdx, x, y, flags, box = null, palIdx = this.curPal) {
    const fr = this.frames[frameIdx];
    if (!fr) return;
    const owner = this.sharedDataOwner || this;
    for (let i = 0; i < fr.fmCount; i++) {
      const fm = this.fmodules[fr.firstFm + i];
      if (!fm) continue;
      let fFlags = fm.flags;
      const rawModId = fm.modIdLo | ((fFlags & 0xc0) << 2);
      const isSubFrame = (fFlags & 16) !== 0;

      // h.java:645-689: map once for width/height lookup, pass rawModId to drawModule (which maps once)
      const mappedId = isSubFrame ? rawModId : this.resolveModuleId(rawModId);
      const mod = !isSubFrame ? owner.modules[mappedId] : null;
      let w = mod ? mod.w : 0;
      let h = mod ? mod.h : 0;
      if (fFlags & 4) {
        const tmp = w;
        w = h;
        h = tmp;
      }

      let ox = fm.ox;
      let oy = fm.oy;
      if (flags & 1) {
        fFlags = FLAG_FLIP_X[fFlags & 7] | (fFlags & ~7);
        ox = -ox - w;
      }
      if (flags & 2) {
        fFlags = FLAG_FLIP_Y[fFlags & 7] | (fFlags & ~7);
        oy = -oy - h;
      }
      if (flags & 4) {
        fFlags = FLAG_ROT_90[fFlags & 7] | (fFlags & ~7);
        const tmp = ox;
        ox = -oy - h;
        oy = tmp;
      }

      const dx = x + ox;
      const dy = y + oy;

      if (isSubFrame) {
        this._drawFrameInternal(ctx, rawModId, dx, dy, fFlags & 15, box, palIdx);
      } else if (box) {
        if (mod && (w > 0 || h > 0)) {
          let bw = mod.w;
          let bh = mod.h;
          if ((fFlags & 4) !== 0) {
            const tmp = bw;
            bw = bh;
            bh = tmp;
          }
          if (dx < box[0]) box[0] = dx;
          if (dy < box[1]) box[1] = dy;
          if (dx + bw > box[2]) box[2] = dx + bw;
          if (dy + bh > box[3]) box[3] = dy + bh;
        }
      } else {
        this.drawModule(ctx, rawModId, dx, dy, fFlags & 15, palIdx);
      }
    }
  }

  drawFrame(ctx, frameIdx, x, y, flags = 0, palIdx = this.curPal) {
    this._drawFrameInternal(ctx, frameIdx, Math.round(x), Math.round(y), flags, null, palIdx);
  }

  /** Port of h.java:598-622 (paint animation frame) */
  drawAnimFrame(ctx, animIdx, afIdx, x, y, flags = 0, palIdx = this.curPal) {
    const a = this.anims[animIdx];
    if (!a || afIdx < 0 || afIdx >= a.afCount) return;
    const af = this.aframes[a.firstAf + afIdx];
    if (!af) return;
    const frameId = af.frameIdLo | ((af.flags & 0xc0) << 2);
    let ox = af.ox;
    let oy = af.oy;
    let t = af.flags & 15;
    if (flags & 1) {
      t = FLAG_FLIP_X[t & 7] | (t & ~7);
      ox = -ox;
    }
    if (flags & 2) {
      t = FLAG_FLIP_Y[t & 7] | (t & ~7);
      oy = -oy;
    }
    if (flags & 4) {
      t = FLAG_ROT_90[t & 7] | (t & ~7);
      const tmp = ox;
      ox = -oy;
      oy = tmp;
    }
    this.drawFrame(ctx, frameId, Math.round(x) + ox, Math.round(y) + oy, t, palIdx);
  }
}

/**
 * Port of g.java:4-182 (BSprite animation instance with 66ms tick unit).
 */
export class SpriteAnim {
  constructor(sprite = null, x = 0, y = 0) {
    this.x = x;
    this.y = y;
    this.sprite = sprite;
    this.anim = -1;
    this.frame = 0;
    this.timer = 0;
    this.loops = 1;
    this.finished = true;
    this.transform = 0;
    this.pal = -1;
  }

  setAnim(animIdx, loopCount = 1, force = false) {
    if (force) {
      this.anim = -1;
      this.loops = 1;
      this.finished = true;
    }
    if (this.finished || animIdx !== this.anim) {
      this.anim = animIdx;
      this.frame = 0;
      this.timer = 0;
      this.loops = loopCount - 1;
      this.finished = animIdx < 0;
    }
  }

  setTransform(midpTrans) {
    this.transform = MIDP_TO_BS_TRANS[midpTrans & 7] || 0;
  }

  update(dtMs) {
    if (this.finished || this.anim < 0 || !this.sprite) return;
    const count = this.sprite.getAFrameCount(this.anim);
    if (count <= 0) {
      this.finished = true;
      return;
    }
    let dur = Math.max(66, this.sprite.getAFrameDuration(this.anim, this.frame) * 66);
    while (this.timer >= dur) {
      this.timer -= dur;
      if (this.frame < count - 1) {
        this.frame++;
      } else {
        if (this.loops === 0) {
          this.finished = true;
          break;
        }
        if (this.loops > 0) this.loops--;
        this.frame = 0;
      }
      dur = Math.max(66, this.sprite.getAFrameDuration(this.anim, this.frame) * 66);
    }
    this.timer += dtMs;
  }

  draw(ctx, x = this.x, y = this.y) {
    if (!this.sprite || this.anim < 0) return;
    const palIdx = this.pal >= 0 ? this.pal : this.sprite.curPal;
    this.sprite.drawAnimFrame(ctx, this.anim, this.frame, x, y, this.transform, palIdx);
  }
}
