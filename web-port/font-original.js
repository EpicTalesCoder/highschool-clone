// Port of h.java:1259-1825 & f.java:2852-2980 (Gameloft BSprite bitmap font + NFD Vietnamese diacritic renderer)
import { LEFT, TOP, HCENTER, VCENTER, RIGHT, BOTTOM, argbIntToCss } from './midp-graphics.js';
import { BSprite } from './bsprite-loader.js';
import { parseGameloftPack, readSerializedArray } from './pack-loader.js';

export const NFD_MARK = {
  ACUTE: '\u0301',
  GRAVE: '\u0300',
  HOOK: '\u0309',
  TILDE: '\u0303',
  DOT_BELOW: '\u0323',
  CIRCUMFLEX: '\u0302',
  BREVE: '\u0306',
  HORN: '\u031B',
};

const PUNCT_FALLBACK = {
  '\u00b7': '-', // middle dot
  '\u2022': '-', // bullet
  '\u2013': '-', // en dash
  '\u2014': '-', // em dash
  '\u2018': "'",
  '\u2019': "'",
  '\u201c': '"',
  '\u201d': '"',
  '\u2026': '...',
  '\u00a0': ' ',
};

/**
 * Port of h.java:1259-1325: builds open-addressing hash lookup table from serialized short[] in /2[0].
 */
export function buildGlyphLut(lutShorts) {
  const buckets = lutShorts[0] | 0;
  const table = new Array(buckets);
  let p = 1;
  for (let b = 0; b < buckets; b++) {
    table[b] = [lutShorts[p++] | 0, lutShorts[p++] | 0];
  }
  while (p < lutShorts.length) {
    const bucketIdx = lutShorts[p++] | 0;
    const count = lutShorts[p++] | 0;
    const base = table[bucketIdx] || [0, 0];
    const row = [base[0], base[1]];
    for (let j = 0; j < count; j++) {
      row.push(lutShorts[p++] | 0, lutShorts[p++] | 0);
    }
    table[bucketIdx] = row;
  }
  return { buckets, table };
}

export class OriginalFont {
  /**
   * @param {BSprite} sprite Font BSprite (/2[1] or /2[2])
   * @param {{ buckets: number, table: number[][] }} lut Shared /2[0] glyph hash table
   */
  constructor(sprite, lut) {
    this.sprite = sprite;
    this.lut = lut;
    this.curPal = 0;
    this.bold = false;
    this.underline = false;
    this.charSpacing = 0;

    // Port of h.java:1310-1325
    this.topOffset = -this.sprite.getFrameModuleOffsetY(0, 0);
    this.charHeight = this.topOffset + this.sprite.getFrameModuleOffsetY(0, 1);
    if (this.charHeight <= 0) this.charHeight = 10;
    this.lineGap = this.sprite.getFrameModuleOffsetY(0, 2) - this.sprite.getFrameModuleOffsetY(0, 1);
    this.spaceWidth = this.sprite.getFrameModuleOffsetX(this.lookupFrame(32), 0) || 3;
    this.underscoreFrame = this.lookupFrame(95);
    this.underscoreWidth = this.getFrameAdvance(this.underscoreFrame);
  }

  get lineStep() {
    return this.charHeight + this.lineGap;
  }

  setPalette(palIdx) {
    const cnt = this.sprite.getPaletteCount();
    if (palIdx >= 0 && palIdx < cnt) {
      this.curPal = palIdx;
    }
  }

  /** Port of h.java:1290-1308 */
  lookupFrame(charCode) {
    const row = this.lut.table[charCode % this.lut.buckets];
    if (!row) return 1;
    if (row[0] === charCode) return row[1];
    for (let i = 2; i < row.length; i += 2) {
      if (row[i] === charCode) return row[i + 1];
    }
    return 1;
  }

  getFrameAdvance(frameIdx) {
    if (frameIdx < 0 || frameIdx >= this.sprite.getFrameCount()) return this.spaceWidth;
    const adv = this.sprite.getFrameModuleOffsetX(frameIdx, 0);
    return adv > 0 ? adv : 4;
  }

  _getInkCss(palIdx) {
    const pal = this.sprite.palettes[palIdx] || this.sprite.palettes[0];
    if (!pal || pal.length < 2) return '#ffffff';
    return argbIntToCss(pal[1]);
  }

  /**
   * Normalize Unicode string for J2ME glyph lookup + NFD combining diacritics.
   * Strips any leftover `\[...]` emote tags if callers pass raw strings.
   */
  _tokenize(text) {
    const src = String(text ?? '');
    const tokens = [];
    for (let i = 0; i < src.length; i++) {
      const ch = src[i];
      if (ch === '\\') {
        const next = src[i + 1];
        if (next === undefined) break;
        if (next === '^') {
          tokens.push({ type: 'toggleBold' });
          i++;
          continue;
        }
        if (next === '_') {
          tokens.push({ type: 'toggleUnderline' });
          i++;
          continue;
        }
        if (next >= '0' && next <= '9') {
          tokens.push({ type: 'pal', pal: next.charCodeAt(0) - 48 });
          i++;
          continue;
        }
        if (next === '[') {
          const close = src.indexOf(']', i + 2);
          if (close !== -1) {
            i = close;
            continue;
          }
        }
      }
      if (ch === '\n') {
        tokens.push({ type: 'newline' });
        continue;
      }
      if (ch === ' ') {
        tokens.push({ type: 'space' });
        continue;
      }
      if (PUNCT_FALLBACK[ch]) {
        const fb = PUNCT_FALLBACK[ch];
        for (const fch of fb) {
          tokens.push({ type: 'glyph', char: fch, code: fch.charCodeAt(0), marks: [], crossbar: false });
        }
        continue;
      }
      const code = ch.charCodeAt(0);
      if (code < 32) continue;

      if (ch === '\u0110' || ch === '\u0111') {
        // Đ / đ -> D / d with 1px crossbar
        const base = ch === '\u0110' ? 'D' : 'd';
        tokens.push({ type: 'glyph', char: base, code: base.charCodeAt(0), marks: [], crossbar: true });
        continue;
      }

      // Check direct mapping in /2[0] LUT first for ASCII & native Latin-1 glyphs
      if (code <= 127) {
        tokens.push({ type: 'glyph', char: ch, code, marks: [], crossbar: false });
        continue;
      }

      // NFD decomposition for Vietnamese accented glyphs: 0 extra horizontal advance
      const nfd = ch.normalize('NFD');
      const base = nfd[0] || '?';
      const marks = [];
      for (let m = 1; m < nfd.length; m++) {
        marks.push(nfd[m]);
      }
      tokens.push({ type: 'glyph', char: base, code: base.charCodeAt(0), marks, crossbar: false });
    }
    return tokens;
  }

  measureWidth(text, { bold = false } = {}) {
    const tokens = this._tokenize(text);
    let maxW = 0;
    let curW = 0;
    let isBold = bold;
    for (const tk of tokens) {
      if (tk.type === 'toggleBold') {
        isBold = !isBold;
      } else if (tk.type === 'newline') {
        if (curW > maxW) maxW = curW;
        curW = 0;
      } else if (tk.type === 'space') {
        curW += this.spaceWidth;
      } else if (tk.type === 'glyph') {
        const fr = this.lookupFrame(tk.code);
        curW += this.getFrameAdvance(fr) + this.charSpacing + (isBold ? 1 : 0);
      }
    }
    if (curW > maxW) maxW = curW;
    return maxW > 0 ? maxW - this.charSpacing : 0;
  }

  /**
   * Word-wrap text into lines fitting maxWidth pixels (port of h.java:1327-1468 semantics).
   * Preserves `\n`, `\0..\9`, `\^`, `\_` state across wrapped lines.
   */
  wrapText(text, maxWidth = 150) {
    const paragraphs = String(text ?? '').split('\n');
    const lines = [];
    let carryPal = null;
    let carryBold = false;
    let carryUnderline = false;

    for (const para of paragraphs) {
      const words = para.split(' ');
      let current = '';
      let currentW = 0;

      const prefixState = () => {
        let pfx = '';
        if (carryPal !== null) pfx += `\\${carryPal}`;
        if (carryBold) pfx += '\\^';
        if (carryUnderline) pfx += '\\_';
        return pfx;
      };

      const scanState = (segment) => {
        for (let i = 0; i < segment.length; i++) {
          if (segment[i] === '\\' && i + 1 < segment.length) {
            const n = segment[++i];
            if (n === '^') carryBold = !carryBold;
            else if (n === '_') carryUnderline = !carryUnderline;
            else if (n >= '0' && n <= '9') carryPal = n;
          }
        }
      };

      for (let wIdx = 0; wIdx < words.length; wIdx++) {
        const word = words[wIdx];
        const wordW = this.measureWidth(word, { bold: carryBold });
        const needSpace = current.length > 0;
        const addW = (needSpace ? this.spaceWidth : 0) + wordW;

        if (!needSpace || currentW + addW <= maxWidth) {
          current = needSpace ? `${current} ${word}` : `${prefixState()}${word}`;
          currentW = needSpace ? currentW + addW : wordW;
          scanState(word);
        } else {
          lines.push(current);
          current = `${prefixState()}${word}`;
          currentW = wordW;
          scanState(word);
        }
      }
      lines.push(current || prefixState());
    }
    return lines;
  }

  _drawDiacriticMarks(ctx, x, lineTopY, adv, baseChar, marks, crossbar, palIdx) {
    const css = this._getInkCss(palIdx);
    ctx.fillStyle = css;
    const cx = Math.round(x + Math.max(1, (adv >> 1)));
    const isUpper = baseChar >= 'A' && baseChar <= 'Z';
    // Exact top pixel row of base glyph in /2[1] (topOffset=5) and /2[2] (topOffset=8)
    const baseY = lineTopY + this.topOffset;
    const glyphTop = baseY + (isUpper ? -6 : -4);

    if (crossbar) {
      const barY = glyphTop + (isUpper ? 3 : 2);
      ctx.fillRect(Math.round(x) - 1, barY, Math.min(4, adv), 1);
    }

    let hasTopShape = false;
    for (const m of marks) {
      if (m === NFD_MARK.CIRCUMFLEX) {
        ctx.fillRect(cx - 1, glyphTop - 2, 1, 1);
        ctx.fillRect(cx, glyphTop - 3, 1, 1);
        ctx.fillRect(cx + 1, glyphTop - 2, 1, 1);
        hasTopShape = true;
      } else if (m === NFD_MARK.BREVE) {
        ctx.fillRect(cx - 1, glyphTop - 3, 1, 1);
        ctx.fillRect(cx, glyphTop - 2, 1, 1);
        ctx.fillRect(cx + 1, glyphTop - 3, 1, 1);
        hasTopShape = true;
      } else if (m === NFD_MARK.HORN) {
        const hx = Math.round(x + adv - 1);
        ctx.fillRect(hx, glyphTop - 1, 2, 1);
        ctx.fillRect(hx, glyphTop, 1, 1);
      }
    }

    const toneX = hasTopShape ? cx + 2 : cx;
    const toneY = hasTopShape ? glyphTop - 3 : glyphTop - 2;
    for (const m of marks) {
      if (m === NFD_MARK.ACUTE) {
        ctx.fillRect(toneX, toneY, 1, 1);
        ctx.fillRect(toneX + 1, toneY - 1, 1, 1);
      } else if (m === NFD_MARK.GRAVE) {
        ctx.fillRect(toneX - 1, toneY - 1, 1, 1);
        ctx.fillRect(toneX, toneY, 1, 1);
      } else if (m === NFD_MARK.HOOK) {
        ctx.fillRect(toneX, toneY - 1, 2, 1);
        ctx.fillRect(toneX, toneY, 1, 1);
      } else if (m === NFD_MARK.TILDE) {
        ctx.fillRect(toneX - 1, toneY, 2, 1);
        ctx.fillRect(toneX, toneY - 1, 2, 1);
      } else if (m === NFD_MARK.DOT_BELOW) {
        const dotY = (baseChar === 'y' || baseChar === 'Y') && !isUpper ? baseY + 3 : baseY + 2;
        ctx.fillRect(cx, dotY, 1, 1);
      }
    }
  }

  /**
   * Draw string or pre-wrapped lines using MIDP anchor flags (LEFT|TOP default).
   * Port of h.java:1622-1806
   */
  drawString(ctx, text, x, y, anchor = LEFT | TOP, palIdx = this.curPal) {
    if (!ctx || text == null || text === '') return 0;
    const savedPal = this.curPal;
    const savedBold = this.bold;
    const savedUnderline = this.underline;
    this.setPalette(palIdx);

    const lines = String(text).split('\n');
    let drawY = Math.round(y);
    if (anchor & BOTTOM) {
      drawY -= this.lineStep * (lines.length - 1) + this.charHeight;
    } else if (anchor & VCENTER) {
      drawY -= (this.lineStep * (lines.length - 1) + this.charHeight) >> 1;
    }

    let maxLineW = 0;
    for (let li = 0; li < lines.length; li++) {
      const line = lines[li];
      const lineW = this.measureWidth(line, { bold: this.bold });
      if (lineW > maxLineW) maxLineW = lineW;

      let drawX = Math.round(x);
      if (anchor & RIGHT) drawX -= lineW;
      else if (anchor & HCENTER) drawX -= lineW >> 1;

      const lineTopY = drawY + li * this.lineStep;
      const glyphBaseY = lineTopY + this.topOffset;
      const tokens = this._tokenize(line);

      for (const tk of tokens) {
        if (tk.type === 'pal') {
          this.setPalette(tk.pal);
        } else if (tk.type === 'toggleBold') {
          this.bold = !this.bold;
        } else if (tk.type === 'toggleUnderline') {
          this.underline = !this.underline;
        } else if (tk.type === 'space') {
          if (this.underline && this.underscoreFrame > 0) {
            this.sprite.drawFrame(ctx, this.underscoreFrame, drawX + ((this.spaceWidth - this.underscoreWidth) >> 1), glyphBaseY, 0, this.curPal);
          }
          drawX += this.spaceWidth;
        } else if (tk.type === 'glyph') {
          const fr = this.lookupFrame(tk.code);
          const adv = this.getFrameAdvance(fr);
          this.sprite.drawFrame(ctx, fr, drawX, glyphBaseY, 0, this.curPal);
          if (this.bold) {
            this.sprite.drawFrame(ctx, fr, drawX + 1, glyphBaseY, 0, this.curPal);
          }
          if (this.underline && this.underscoreFrame > 0) {
            this.sprite.drawFrame(ctx, this.underscoreFrame, drawX + ((adv - this.underscoreWidth) >> 1), glyphBaseY, 0, this.curPal);
          }
          if (tk.crossbar || tk.marks.length > 0) {
            this._drawDiacriticMarks(ctx, drawX, lineTopY, adv, tk.char, tk.marks, tk.crossbar, this.curPal);
          }
          drawX += adv + this.charSpacing + (this.bold ? 1 : 0);
        }
      }
    }

    this.curPal = savedPal;
    this.bold = savedBold;
    this.underline = savedUnderline;
    return maxLineW;
  }
}

/**
 * Load both /2 fonts (small UI font at index 1, large header font at index 2) using /2[0] LUT.
 */
export function loadOriginalFonts(pack2Buffer) {
  const entries = parseGameloftPack(pack2Buffer, null, { stripTypeTag: true });
  const lutShorts = readSerializedArray(entries[0].data, 0);
  const lut = buildGlyphLut(lutShorts);
  const smallSprite = new BSprite(entries[1].data, 1);
  const largeSprite = entries[2] && entries[2].data.length > 0 ? new BSprite(entries[2].data, 2) : smallSprite;
  return {
    lut,
    small: new OriginalFont(smallSprite, lut),
    large: new OriginalFont(largeSprite, lut),
  };
}
