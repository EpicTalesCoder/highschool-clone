// Port of f.java:399-400, 13853-13925 & h.java:1905-1989 (MIDP 2.0 176x208 viewport & graphics primitives)

export const VIEW_W = 176;
export const VIEW_H = 208;
export const HUD_H = 30;
export const GAME_VIEW_H = VIEW_H - HUD_H; // f.java:344 cf = cx - 30 = 178
export const GAMEPLAY_VIEW_W = 240;
export const GAMEPLAY_VIEW_H = 284;
export const GAMEPLAY_WORLD_H = GAMEPLAY_VIEW_H - HUD_H - 13;

// J2ME Graphics anchor bitmasks
export const HCENTER = 1;
export const VCENTER = 2;
export const LEFT = 4;
export const RIGHT = 8;
export const TOP = 16;
export const BOTTOM = 32;

// J2ME Sprite transform constants
export const TRANS_NONE = 0;
export const TRANS_MIRROR_ROT180 = 1;
export const TRANS_MIRROR = 2;
export const TRANS_ROT180 = 3;
export const TRANS_MIRROR_ROT270 = 4;
export const TRANS_ROT90 = 5;
export const TRANS_ROT270 = 6;
export const TRANS_MIRROR_ROT90 = 7;

export function s8(v) {
  return (v << 24) >> 24;
}

export function u8(buf, pos) {
  return buf[pos] & 0xff;
}

export function u16LE(buf, pos) {
  return (buf[pos] & 0xff) | ((buf[pos + 1] & 0xff) << 8);
}

export function s16LE(buf, pos) {
  const v = u16LE(buf, pos);
  return v >= 0x8000 ? v - 0x10000 : v;
}

export function u32LE(buf, pos) {
  return (
    (buf[pos] & 0xff) |
    ((buf[pos + 1] & 0xff) << 8) |
    ((buf[pos + 2] & 0xff) << 16) |
    ((buf[pos + 3] & 0xff) << 24)
  ) >>> 0;
}

export function s32LE(buf, pos) {
  return u32LE(buf, pos) | 0;
}

export function idiv(a, b) {
  return Math.trunc(a / b);
}

export function floorDiv(a, b) {
  return Math.floor(a / b);
}

export function argbIntToCss(argb) {
  const a = ((argb >>> 24) & 0xff) / 255;
  const r = (argb >>> 16) & 0xff;
  const g = (argb >>> 8) & 0xff;
  const b = argb & 0xff;
  return `rgba(${r},${g},${b},${a.toFixed(3)})`;
}

export function rgbIntToCss(rgb) {
  const r = (rgb >>> 16) & 0xff;
  const g = (rgb >>> 8) & 0xff;
  const b = rgb & 0xff;
  return `rgb(${r},${g},${b})`;
}

export function applyAnchor(x, y, w, h, anchor = LEFT | TOP) {
  let dx = Math.round(x);
  let dy = Math.round(y);
  if (anchor & HCENTER) dx -= w >> 1;
  else if (anchor & RIGHT) dx -= w;
  if (anchor & VCENTER) dy -= h >> 1;
  else if (anchor & BOTTOM) dy -= h;
  return { x: dx, y: dy };
}

// Crisp 1px integer border matching MIDP Graphics.drawRect(x, y, w, h) -> (w+1) x (h+1)
export function drawRectMIDP(ctx, x, y, width, height, color) {
  const rx = Math.round(x);
  const ry = Math.round(y);
  const rw = Math.round(width);
  const rh = Math.round(height);
  if (rw < 0 || rh < 0) return;
  if (color) ctx.fillStyle = color;
  if (rw === 0 || rh === 0) {
    ctx.fillRect(rx, ry, rw + 1, rh + 1);
    return;
  }
  ctx.fillRect(rx, ry, rw + 1, 1);
  ctx.fillRect(rx, ry + rh, rw + 1, 1);
  ctx.fillRect(rx, ry + 1, 1, Math.max(0, rh - 1));
  ctx.fillRect(rx + rw, ry + 1, 1, Math.max(0, rh - 1));
}

export function drawLineMIDP(ctx, x1, y1, x2, y2, color) {
  if (color) ctx.fillStyle = color;
  let ix1 = Math.round(x1);
  let iy1 = Math.round(y1);
  const ix2 = Math.round(x2);
  const iy2 = Math.round(y2);
  if (ix1 === ix2) {
    const top = Math.min(iy1, iy2);
    ctx.fillRect(ix1, top, 1, Math.abs(iy2 - iy1) + 1);
    return;
  }
  if (iy1 === iy2) {
    const left = Math.min(ix1, ix2);
    ctx.fillRect(left, iy1, Math.abs(ix2 - ix1) + 1, 1);
    return;
  }
  // Bresenham 1px integer line
  const dx = Math.abs(ix2 - ix1);
  const sx = ix1 < ix2 ? 1 : -1;
  const dy = -Math.abs(iy2 - iy1);
  const sy = iy1 < iy2 ? 1 : -1;
  let err = dx + dy;
  while (true) {
    ctx.fillRect(ix1, iy1, 1, 1);
    if (ix1 === ix2 && iy1 === iy2) break;
    const e2 = 2 * err;
    if (e2 >= dy) {
      err += dy;
      ix1 += sx;
    }
    if (e2 <= dx) {
      err += dx;
      iy1 += sy;
    }
  }
}

export function drawRegionMIDP(ctx, img, sx, sy, sw, sh, transform, dx, dy, anchor = LEFT | TOP) {
  if (!img || sw <= 0 || sh <= 0) return;
  const swapped = (transform & 4) !== 0;
  const dw = swapped ? sh : sw;
  const dh = swapped ? sw : sh;
  const pt = applyAnchor(dx, dy, dw, dh, anchor);

  if ((transform & 7) === 0) {
    ctx.drawImage(img, sx | 0, sy | 0, sw | 0, sh | 0, pt.x, pt.y, sw | 0, sh | 0);
    return;
  }

  ctx.save();
  ctx.translate(pt.x + dw / 2, pt.y + dh / 2);
  switch (transform & 7) {
    case 1:
      ctx.scale(1, -1); // TRANS_MIRROR_ROT180
      break;
    case 2:
      ctx.scale(-1, 1); // TRANS_MIRROR
      break;
    case 3:
      ctx.rotate(Math.PI); // TRANS_ROT180
      break;
    case 4:
      ctx.rotate(-Math.PI / 2);
      ctx.scale(-1, 1); // TRANS_MIRROR_ROT270
      break;
    case 5:
      ctx.rotate(Math.PI / 2); // TRANS_ROT90
      break;
    case 6:
      ctx.rotate(-Math.PI / 2); // TRANS_ROT270
      break;
    case 7:
      ctx.rotate(Math.PI / 2);
      ctx.scale(-1, 1); // TRANS_MIRROR_ROT90
      break;
  }
  ctx.drawImage(img, sx | 0, sy | 0, sw | 0, sh | 0, -sw / 2, -sh / 2, sw | 0, sh | 0);
  ctx.restore();
}

export function lerpCoordRound(prev, curr, alpha) {
  return Math.round(prev + (curr - prev) * alpha);
}
