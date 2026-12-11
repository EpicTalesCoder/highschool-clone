// Port of f.java, c.java, d.java, g.java Canvas 2D renderer (J2ME 176x208 native sprites & UI)
import {
  VIEW_W, VIEW_H, HUD_H, GAME_VIEW_H,
  LEFT, RIGHT, TOP, BOTTOM, HCENTER, VCENTER,
  drawRectMIDP, drawLineMIDP, lerpCoordRound, rgbIntToCss,
} from './midp-graphics.js';
import {
  CHAPTERS, CONVERSATION_LIST, ROOM_NAMES, YEARBOOK_COUNT,
} from './world-engine.js';

// /2 font palette indices (verified from /2[1] & /2[2] BSprite palettes)
const FONT_BLACK = 0;  // #000000
const FONT_NAVY = 1;   // #104058
const FONT_GRAY = 2;   // #a8b0b0
const FONT_RED = 3;    // #d02020
const FONT_WHITE = 4;  // #f8f8f8
const FONT_BLUE = 5;   // #004870

// c.java:19-89 exact 10-row vertical gradient strips for popularity / attraction bars
const BAR_GRADIENTS = [
  // aa=0 gold/amber
  [16770651, 16770651, 16770651, 16770651, 16770651, 16759631, 16753920, 16753920, 16753920, 16759631],
  // aa=1 green
  [1485824, 7986944, 10420028, 7986944, 7986944, 7986944, 7986944, 7986944, 5620480, 1485824],
  // aa=2 pink/rose
  [10682625, 16749214, 16749214, 16749214, 15930379, 15930379, 15930379, 15930379, 10682625, 6885376],
];

// f.java:3876-3909 checkerboard menu background colors
const CHECKER_A = '#e9d1c9';     // 15323593
const CHECKER_B = '#a7d4e4';     // 10999012
const CHECKER_BORDER_A = '#ffffff';
const CHECKER_BORDER_B = '#94b6cc'; // 9746124
const HUD_STRIP_BG = '#99ccff';  // f.java:4200 (10079487)

export class OriginalRenderer {
  constructor(canvas, world, fonts, i18n) {
    this.canvas = canvas;
    this.ctx = canvas.getContext('2d');
    this.ctx.imageSmoothingEnabled = false;
    this.world = world;
    this.fonts = fonts;
    this.i18n = i18n;
    this.blinkPhase = 0;
  }

  _fSmall() {
    return this.fonts.small;
  }

  _fLarge() {
    return this.fonts.large || this.fonts.small;
  }

  _uiSprite(idx = 21) {
    return this.world?.uiSprites?.get(idx) || null;
  }

  /** Port of f.java:3876-3909 (H(): 32x32 pastel checkerboard menu backdrop) */
  _drawCheckerboard(ctx, vw = VIEW_W, vh = VIEW_H) {
    let c1 = CHECKER_A;
    let c2 = CHECKER_B;
    let b1 = CHECKER_BORDER_A;
    let b2 = CHECKER_BORDER_B;
    const cols = Math.floor(vw / 32) + 1;
    const rows = Math.floor(vh / 32) + 1;

    for (let r = 0; r < rows; r++) {
      let tmp = c1; c1 = c2; c2 = tmp;
      tmp = b1; b1 = b2; b2 = tmp;
      for (let col = 0; col < cols; col++) {
        const x = col * 32;
        const y = r * 32;
        ctx.fillStyle = (col & 1) === 0 ? c1 : c2;
        ctx.fillRect(x, y, 32, 32);
        drawRectMIDP(ctx, x + 1, y + 1, 29, 30, (col & 1) === 0 ? b1 : b2);
      }
    }
  }

  /** Crisp 1px framed light panel fallback when a specific sprite frame isn't loaded */
  _drawPanel(ctx, x, y, w, h, fill = '#f6ffff', border = '#6e9791') {
    ctx.fillStyle = fill;
    ctx.fillRect(x, y, w, h);
    drawRectMIDP(ctx, x, y, w - 1, h - 1, border);
  }

  /** Port of f.java:12985-12996: 4-way 1px outline text for overlays/title/softkeys */
  _drawOutlinedString(ctx, font, text, x, y, anchor, mainPal = FONT_BLACK, outlinePal = FONT_WHITE) {
    font.drawString(ctx, text, x - 1, y, anchor, outlinePal);
    font.drawString(ctx, text, x + 1, y, anchor, outlinePal);
    font.drawString(ctx, text, x, y - 1, anchor, outlinePal);
    font.drawString(ctx, text, x, y + 1, anchor, outlinePal);
    font.drawString(ctx, text, x, y, anchor, mainPal);
  }

  /** Port of f.java:1650-1739: /6[21] softkey icons (-6=43, -4=44, -3=42, -2=45) or outlined text */
  _drawSoftkeys(ctx, leftAction, rightAction) {
    const vw = ctx.canvas.width || VIEW_W;
    const vh = ctx.canvas.height || VIEW_H;
    const ui21 = this._uiSprite(21);
    const f = this._fLarge();

    const drawSide = (val, isRight) => {
      if (!val) return;
      if (typeof val === 'number' && val < 0 && ui21) {
        const frMap = { '-6': 43, '-4': 44, '-3': 42, '-2': 45 };
        const frId = frMap[String(val)];
        if (frId !== undefined) {
          ui21.drawFrame(ctx, frId, isRight ? vw - 1 : 1, vh - 1, isRight ? 1 : 0, 0);
          return;
        }
      }
      const label = String(val).toUpperCase();
      this._drawOutlinedString(
        ctx,
        f,
        label,
        isRight ? vw - 3 : 3,
        vh - 3,
        (isRight ? RIGHT : LEFT) | BOTTOM,
        FONT_BLACK,
        FONT_WHITE,
      );
    };

    drawSide(leftAction, false);
    drawSide(rightAction, true);
  }

  /** Port of c.java:19-89 + f.java:7323-7352 (10-row gradient fill inside bar) */
  _drawGradientBar(ctx, x, y, w, h, ratio, styleIdx = 2) {
    const grad = BAR_GRADIENTS[styleIdx % BAR_GRADIENTS.length];
    const fillW = Math.max(0, Math.min(w, Math.round(w * Math.max(0, Math.min(1, ratio)))));
    if (fillW <= 0) return;
    for (let row = 0; row < h; row++) {
      ctx.fillStyle = rgbIntToCss(grad[Math.min(grad.length - 1, row)]);
      ctx.fillRect(x, y + row, fillW, 1);
    }
  }

  /** Port of f.java:4200, 6977-7132, 7511-7546: 30px top HUD bar with /6[21] meter & star */
  _drawHudBar(ctx, title, subText = '', { showLevel = true, showBar = true } = {}) {
    const vw = ctx.canvas.width || VIEW_W;
    ctx.fillStyle = HUD_STRIP_BG;
    ctx.fillRect(0, 0, vw, HUD_H);
    drawLineMIDP(ctx, 0, HUD_H - 1, vw - 1, HUD_H - 1, '#5888b8');

    const fs = this._fSmall();
    const fl = this._fLarge();
    const ui21 = this._uiSprite(21);

    if (showBar && ui21 && ui21.frames.length > 68) {
      // f.java:7059-7066: frame 67 bar backdrop + gradient + frame 68 star icon
      const barCenterX = vw >> 1;
      const barRefY = 124; // 104 + 13 + 7 -> places fr[67] at y=9..23
      ui21.drawFrame(ctx, 67, barCenterX, barRefY, 0, 0);
      const ratio = Math.min(this.world.popularity, this.world.maxPopularity) / Math.max(1, this.world.maxPopularity);
      const barLeft = barCenterX - 85;
      const barW = 148;
      this._drawGradientBar(ctx, barLeft, 11, barW, 10, ratio, 2);
      const starX = Math.max(12, barLeft + Math.round(barW * ratio));
      ui21.drawFrame(ctx, 68, starX, barRefY, 0, 0);
      // Room + chapter cleanly above bar (y=1..8) and level number in right badge
      fs.drawString(ctx, title, 4, 1, LEFT | TOP, FONT_NAVY);
      if (subText) {
        fs.drawString(ctx, subText, vw - 4, 1, RIGHT | TOP, FONT_BLUE);
      }
      if (showLevel) {
        fl.drawString(ctx, `${this.world.level + 1}`, vw - 4, 11, RIGHT | TOP, FONT_BLACK);
      }
    } else {
      fs.drawString(ctx, title, 4, 3, LEFT | TOP, FONT_NAVY);
      if (subText) {
        fs.drawString(ctx, subText, 4, 15, LEFT | TOP, FONT_BLUE);
      }
      if (showLevel) {
        fl.drawString(ctx, `Lv.${this.world.level + 1}`, vw - 4, 3, RIGHT | TOP, FONT_BLACK);
        const popW = 46;
        const popX = vw - 4 - popW;
        ctx.fillStyle = '#394d5b';
        ctx.fillRect(popX, 17, popW, 8);
        const ratio = Math.min(this.world.popularity, this.world.maxPopularity) / Math.max(1, this.world.maxPopularity);
        this._drawGradientBar(ctx, popX + 1, 18, popW - 2, 6, ratio, 2);
        drawRectMIDP(ctx, popX, 17, popW - 1, 7, '#ffffff');
      }
    }
  }

  /** Port of f.java:2036-2266: draw /6[32] menu item pill centered at (cx, cy) */
  _drawMenuPill(ctx, cx, cy, label, isSelected, colorIdx = 0, { checked = null, font = null } = {}) {
    const ui32 = this._uiSprite(32);
    const ui21 = this._uiSprite(21);
    const f = font || this._fSmall();

    if (ui32 && ui32.frames.length >= 8) {
      if (isSelected) {
        ui32.drawFrame(ctx, 0, cx, cy, 0, 0);
        ui32.drawFrame(ctx, 3 + (colorIdx % 5), cx, cy, 0, 0);
      } else {
        ui32.drawFrame(ctx, 2, cx, cy, 0, 0);
      }
    } else {
      this._drawPanel(ctx, cx - 54, cy - 8, 108, 16, isSelected ? '#ff9999' : '#ffffff', '#6e9791');
    }

    if (checked !== null && ui21) {
      ui21.drawFrame(ctx, checked ? 10 : 11, cx - 50, cy - 1, 0, 0);
    }

    f.drawString(ctx, label, cx + 6, cy - (f.charHeight >> 1), HCENTER | TOP, isSelected ? FONT_BLACK : FONT_NAVY);
    return { x: cx - 60, y: cy - 9, w: 120, h: 18 };
  }

  render(appState, alpha = 1) {
    if (this.canvas.width !== VIEW_W || this.canvas.height !== VIEW_H) {
      this.canvas.width = VIEW_W;
      this.canvas.height = VIEW_H;
    }

    const ctx = this.ctx;
    ctx.imageSmoothingEnabled = false;
    this.blinkPhase = Math.floor(Date.now() / 512) % 2;
    if (appState) appState.choiceRects = [];

    switch (appState.screen) {
      case 'splash':
        this._renderSplash(ctx, appState);
        break;
      case 'title':
        this._renderTitle(ctx, appState);
        break;
      case 'main_menu':
        this._renderMainMenu(ctx, appState);
        break;
      case 'char_select':
        this._renderCharSelect(ctx, appState);
        break;
      case 'chapter_select':
        this._renderChapterSelect(ctx, appState);
        break;
      case 'chapter_intro':
        this._renderChapterIntro(ctx, appState);
        break;
      case 'gameplay':
        this._renderGameplay(ctx, appState, alpha);
        break;
      case 'dialogue_box':
        this._renderDialogueBox(ctx, appState, alpha);
        break;
      case 'cutscene':
        this._renderCutscene(ctx, appState, alpha);
        break;
      case 'flirt':
        this._renderFlirt(ctx, appState);
        break;
      case 'flirt_result':
        this._renderFlirtResult(ctx, appState);
        break;
      case 'level_up':
        this._renderLevelUp(ctx, appState, alpha);
        break;
      case 'ending_credits':
        this._renderEndingCredits(ctx, appState);
        break;
      case 'yearbook':
        this._renderYearbook(ctx, appState);
        break;
      case 'pause':
        this._renderPausePhone(ctx, appState, alpha);
        break;
      case 'minimap':
        this._renderMinimap(ctx, appState);
        break;
      case 'conversations':
        this._renderConversations(ctx, appState);
        break;
      case 'options':
        this._renderOptions(ctx, appState, alpha);
        break;
      case 'help':
        this._renderHelp(ctx, appState, alpha);
        break;
      case 'about':
        this._renderAbout(ctx, appState);
        break;
      case 'confirm':
        this._renderConfirm(ctx, appState, alpha);
        break;
      case 'mp_flirt':
        this._renderMpFlirt(ctx, appState);
        break;
      default:
        this._renderTitle(ctx, appState);
    }
  }

  _renderSplash(ctx) {
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const sp = this.world.splashSprite;
    if (sp && sp.frames.length > 0) {
      sp.drawFrame(ctx, 0, VIEW_W >> 1, VIEW_H >> 1, 0, 0);
    } else {
      this._fLarge().drawString(ctx, 'GAMELOFT', VIEW_W >> 1, VIEW_H >> 1, HCENTER | VCENTER, FONT_NAVY);
    }
  }

  /** Port of f.java:12981-12997 (U(): /3[0] cover + outlined blinking PRESS 5 + copyright) */
  _renderTitle(ctx) {
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const img = this.world.titleCoverImage;
    if (img && img.complete && img.naturalWidth > 0) {
      ctx.drawImage(img, 0, 0, VIEW_W, VIEW_H);
    } else {
      this._drawCheckerboard(ctx);
      this._fLarge().drawString(ctx, 'HIGH SCHOOL\nHOOK UPS', VIEW_W >> 1, 80, HCENTER | TOP, FONT_NAVY);
    }
    if (this.blinkPhase === 0) {
      const prompt = (this.i18n.t('press5') || 'PRESS 5').toUpperCase();
      this._drawOutlinedString(ctx, this._fLarge(), prompt, VIEW_W >> 1, VIEW_H - 38, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);
    }
    const copy = this.world.str(100) || '(c) 2010 Gameloft';
    this._drawOutlinedString(ctx, this._fSmall(), copy, VIEW_W >> 1, VIEW_H - 6, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);
  }

  /** Port of f.java:11260-11294 (I(): checkerboard + /6[21] fr[18] + /6[32] menu pills) */
  _renderMainMenu(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const frameY = (VIEW_H >> 1) - 20; // f.java:11264 cx>>1 - 20 = 84

    if (ui21) {
      ui21.drawFrame(ctx, 18, cx, frameY, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 33, VIEW_W - 16, 151);
    }

    const title = (this.world.str(60) || 'MAIN MENU').toUpperCase();
    this._fLarge().drawString(ctx, title, cx, frameY - 43, HCENTER | VCENTER, FONT_BLACK);

    const items = appState.menuItems || [];
    const sel = appState.menuIdx | 0;
    const perPage = 6;
    const startIdx = Math.max(0, Math.min(Math.max(0, items.length - perPage), sel - (perPage - 1)));
    const visible = Math.min(perPage, items.length);

    for (let i = 0; i < visible; i++) {
      const idx = startIdx + i;
      const item = items[idx];
      const py = 62 + i * 19;
      const rect = this._drawMenuPill(ctx, cx, py, item.label.toUpperCase(), idx === sel, idx);
      appState.choiceRects.push({ ...rect, idx });
    }

    if (ui21 && items.length > perPage) {
      if (startIdx > 0) ui21.drawFrame(ctx, 39, cx, 52, 0, 0);
      if (startIdx + perPage < items.length) ui21.drawFrame(ctx, 38, cx, 174, 0, 0);
    }

    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:11480-11552 (J(): Lena vs Ben + /6[21] fr[19] + anim 42 selector + name entry) */
  _renderCharSelect(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const frameY = (VIEW_H >> 2) - 4; // f.java:11483

    if (ui21) {
      ui21.drawFrame(ctx, 19, cx, frameY, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 12, VIEW_W - 16, 121);
    }

    const hdr = (this.world.str(154) || this.i18n.t('chooseChar')).toUpperCase();
    this._fLarge().drawString(ctx, hdr, cx, 22, HCENTER | VCENTER, FONT_BLACK);

    const gender = appState.draftGender | 0;
    const lenaSpr = this.world.getCharacterSprite(3, 0);
    const benSpr = this.world.getCharacterSprite(2, 0);

    // f.java:11324-11336: Lena at cx-48, Ben at cx+48, y=104
    if (lenaSpr) {
      const af = gender === 0 ? Math.floor(Date.now() / 180) % Math.max(1, lenaSpr.getAFrameCount(1)) : 0;
      lenaSpr.drawAnimFrame(ctx, 1, af, cx - 48, 104, 0);
    }
    if (benSpr) {
      const af = gender === 1 ? Math.floor(Date.now() / 180) % Math.max(1, benSpr.getAFrameCount(1)) : 0;
      benSpr.drawAnimFrame(ctx, 1, af, cx + 48, 104, 0);
    }

    // f.java:11337-11342: selection ring/crown anim 42 above chosen character
    if (ui21) {
      const selX = gender === 0 ? cx - 48 : cx + 48;
      ui21.drawAnimFrame(ctx, 42, 0, selX, 69, 0);
    }

    appState.choiceRects.push(
      { x: cx - 72, y: 40, w: 60, h: 80, idx: 0 },
      { x: cx + 12, y: 40, w: 60, h: 80, idx: 1 },
    );

    // Bottom speech / name entry card (/6[21] fr[0] or fr[5] pink/blue bubble)
    if (ui21) {
      ui21.drawFrame(ctx, gender === 0 ? 5 : 0, cx, 86, 0, 0);
    } else {
      this._drawPanel(ctx, 4, 136, VIEW_W - 8, 68, '#f6ffff', '#6e9791');
    }

    const fs = this._fSmall();
    const isNameMode = appState.charSubMode === 'name';
    if (isNameMode) {
      const promptPrefix = this.world.str(1721) || `${this.i18n.t('namePrompt')}: `;
      const baseName = appState.draftName ?? '';
      const pending = appState.t9PendingChar || '';
      const display = `${promptPrefix}${baseName}${pending}`;
      fs.drawString(ctx, display, 14, 162, LEFT | TOP, FONT_BLACK);
      if (this.blinkPhase === 0) {
        const w = fs.measureWidth(display);
        ctx.fillStyle = '#000000';
        ctx.fillRect(14 + w + 1, 170, 6, 2);
      }
      const hint = this.i18n.t('nameHint') || 'Type A-Z or 2-9 (T9)';
      fs.drawString(ctx, hint, cx, 180, HCENTER | TOP, FONT_NAVY);
    } else {
      const desc = this.world.str(gender === 0 ? 1119 : 1120) || (gender === 0 ? 'Lena' : 'Ben');
      const lines = fs.wrapText(desc, VIEW_W - 28);
      for (let i = 0; i < Math.min(4, lines.length); i++) {
        fs.drawString(ctx, lines[i], cx, 160 + i * 9, HCENTER | TOP, FONT_BLACK);
      }
    }

    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:11675-11906 (L(): 12 chapters list with /6[32] pills & scroll arrows) */
  _renderChapterSelect(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const frameY = (VIEW_H >> 1) - 20;

    if (ui21) {
      ui21.drawFrame(ctx, 18, cx, frameY, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 33, VIEW_W - 16, 151);
    }

    const hdr = (this.world.str(74) || this.i18n.t('chapters')).toUpperCase();
    this._fLarge().drawString(ctx, hdr, cx, frameY - 43, HCENTER | VCENTER, FONT_BLACK);

    const sel = appState.chapterCursor | 0;
    const perPage = 5;
    const maxScroll = Math.max(0, CHAPTERS.length - perPage);
    const scroll = Math.max(0, Math.min(maxScroll, appState.chapterScroll ?? Math.max(0, sel - (perPage - 1))));
    const unlockedMax = this.world.unlockedChapterMax ?? (CHAPTERS.length - 1);

    for (let i = 0; i < Math.min(perPage, CHAPTERS.length); i++) {
      const idx = scroll + i;
      const ch = CHAPTERS[idx];
      const py = 65 + i * 20;
      const locked = idx > unlockedMax;
      const title = this.world.str(ch.titleGid) || `Chapter ${idx + 1}`;
      const label = locked ? `${idx + 1}. [LOCKED]` : `${idx + 1}. ${title}`;
      const rect = this._drawMenuPill(ctx, cx, py, label.slice(0, 18), idx === sel, idx);
      appState.choiceRects.push({ ...rect, idx, locked });
    }

    if (ui21 && CHAPTERS.length > perPage) {
      if (scroll > 0) ui21.drawFrame(ctx, 39, cx, 53, 0, 0);
      if (scroll < maxScroll) ui21.drawFrame(ctx, 38, cx, 166, 0, 0);
    }

    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:10775-11077 (H(): checkerboard + /6[21] fr[110] campus map + anim 66 pin + progress bar) */
  _renderChapterIntro(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ch = CHAPTERS[this.world.chapterIdx] || CHAPTERS[0];
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;

    // White chapter banner band (f.java:10984-10993)
    ctx.fillStyle = '#94b6cc';
    ctx.fillRect(0, 53, VIEW_W, 2);
    ctx.fillRect(0, 120, VIEW_W, 2);
    ctx.fillStyle = '#ffffff';
    ctx.fillRect(0, 55, VIEW_W, 65);

    const title = (this.world.str(ch.titleGid) || `Chapter ${this.world.chapterIdx + 1}`).toUpperCase();
    this._drawOutlinedString(ctx, this._fLarge(), title, cx, 36, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);

    const intro = this.world.str(ch.introGid) || '';
    const fs = this._fSmall();
    const lines = fs.wrapText(intro, VIEW_W - 24);
    for (let i = 0; i < Math.min(6, lines.length); i++) {
      fs.drawString(ctx, lines[i], cx, 62 + i * 9, HCENTER | TOP, FONT_BLACK);
    }

    // f.java:10940: loading bar fr[110] + progress gradient + walking anim 26
    const progress = Math.max(0, Math.min(1, appState.loadingProgress ?? 1));
    if (ui21) {
      ui21.drawFrame(ctx, 110, cx, 148, 0, 0);
      this._drawGradientBar(ctx, cx - 76, 132, 152, 10, progress, 1);
      ui21.drawAnimFrame(ctx, 26, Math.floor(Date.now() / 180) % 2, cx - 76 + Math.round(152 * progress), 146, 0);
    }

    if (progress >= 1 && this.blinkPhase === 0) {
      const p5 = (this.i18n.t('press5') || 'PRESS 5').toUpperCase();
      this._drawOutlinedString(ctx, this._fLarge(), p5, cx, 182, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);
    } else if (progress < 1) {
      const loadingTxt = (this.world.str(36) || 'LOADING').toUpperCase();
      this._drawOutlinedString(ctx, this._fLarge(), loadingTxt, cx, 182, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);
    }
    this._drawSoftkeys(ctx, -4, '');
  }

  /** Shared world layer renderer for gameplay, dialogue_box, cutscene, pause, level_up (f.java:4038-4244) */
  _renderWorld(ctx, appState, alpha) {
    const vw = VIEW_W;
    const vh = VIEW_H;
    const worldH = GAME_VIEW_H;
    const room = this.world.rooms.get(this.world.roomId);
    const ts = room ? this.world.tilesets.get(room.tilesetIdx) : null;
    const tilePal = room?.tilesetPalette ?? this.world.tilesetPalette ?? 0;
    const cam = this.world.getInterpolatedCamera(alpha);
    const pPos = this.world.getInterpolatedPlayer(alpha);

    ctx.fillStyle = '#0d0e15';
    ctx.fillRect(0, HUD_H, vw, worldH);

    ctx.save();
    ctx.beginPath();
    ctx.rect(0, HUD_H, vw, worldH);
    ctx.clip();

    if (room && ts) {
      const startTx = Math.max(0, Math.floor(cam.x / 12));
      const endTx = Math.min(room.w - 1, Math.floor((cam.x + vw) / 12) + 1);
      const startTy = Math.max(0, Math.floor(cam.y / 12));
      const endTy = Math.min(room.h - 1, Math.floor((cam.y + worldH) / 12) + 1);

      // 1. Base tile layer (g.java:640-672)
      for (let ty = startTy; ty <= endTy; ty++) {
        for (let tx = startTx; tx <= endTx; tx++) {
          const idx = ty * room.w + tx;
          const tileId = room.tiles[idx];
          if (tileId === 255 || tileId >= ts.frames.length) continue;
          const flag = room.flags[idx] & 15;
          const ox = (flag & 1) !== 0 ? 12 : 0;
          const oy = (flag & 2) !== 0 ? 12 : 0;
          ts.drawFrame(ctx, tileId, tx * 12 - cam.x + ox, HUD_H + ty * 12 - cam.y + oy, flag, tilePal);
        }
      }

      const drawables = [];

      // 2. Collectibles (G=26) via real BSprite (never flat pink dots)
      const ui21 = this._uiSprite(21);
      for (const col of (this.world.collectibles || [])) {
        if (col.collected) continue;
        drawables.push({
          sortY: col.y,
          draw: () => {
            const sx = Math.round(col.x - cam.x);
            const sy = Math.round(HUD_H + col.y - cam.y);
            if (sx < -24 || sx > vw + 24 || sy < HUD_H - 24 || sy > vh + 24) return;
            const cspr = col.spriteIdx != null ? this.world.uiSprites.get(col.spriteIdx) : null;
            if (cspr && cspr.anims.length > 0 && col.animIdx != null) {
              const aIdx = Math.min(col.animIdx, cspr.anims.length - 1);
              const af = cspr.getNonEmptyAnimFrame(aIdx, Math.floor(Date.now() / 220));
              cspr.drawAnimFrame(ctx, aIdx, af, sx, sy, 0, col.palette ?? 0);
            } else if (cspr && col.frameIdx != null && col.frameIdx < cspr.frames.length) {
              cspr.drawFrame(ctx, col.frameIdx, sx, sy, 0, col.palette ?? 0);
            } else if (ui21) {
              ui21.drawFrame(ctx, 59, sx, sy - 6, 0, 0);
            }
          },
        });
      }

      // 3. Doors (G=6, d.java:280-290)
      for (const door of (this.world.doors || [])) {
        if (door.hidden) continue;
        const dspr = this.world.uiSprites.get(door.spriteIdx ?? 6);
        if (!dspr) continue;
        drawables.push({
          sortY: door.y,
          draw: () => {
            const sx = Math.round(door.x - cam.x);
            const sy = Math.round(HUD_H + door.y - cam.y);
            if (sx < -48 || sx > vw + 48 || sy < HUD_H - 48 || sy > vh + 48) return;
            const aIdx = Math.min(door.animIdx ?? 7, Math.max(0, dspr.anims.length - 1));
            const count = Math.max(1, dspr.getAFrameCount(aIdx));
            const rawAf = door.open ? 0 : (count - 1);
            const af = dspr.getNonEmptyAnimFrame(aIdx, rawAf);
            dspr.drawAnimFrame(ctx, aIdx, af, sx, sy, 0, door.palette ?? 0);
          },
        });
      }

      // 4. Props (G=16, 17, d.java:308-341)
      for (const pr of (this.world.roomProps || [])) {
        if (pr.hidden) continue;
        const spr = this.world.uiSprites.get(pr.spriteIdx);
        if (!spr) continue;
        drawables.push({
          sortY: (pr.rawY ?? pr.y) + (pr.overdraw ? 10 : 0),
          draw: () => {
            const sx = pr.x - cam.x;
            const sy = HUD_H + pr.y - cam.y;
            if (sx < -48 || sx > vw + 48 || sy < HUD_H - 48 || sy > vh + 48) return;
            const pal = pr.palette ?? 0;
            if (pr.animated && spr.anims.length > 0) {
              const aIdx = Math.min(Math.max(0, pr.frameOrAnim | 0), spr.anims.length - 1);
              const af = spr.getNonEmptyAnimFrame(aIdx, Math.floor(Date.now() / 260));
              spr.drawAnimFrame(ctx, aIdx, af, sx, sy, 0, pal);
            } else if (pr.frameOrAnim >= 0 && pr.frameOrAnim < spr.frames.length) {
              spr.drawFrame(ctx, pr.frameOrAnim, sx, sy, 0, pal);
            }
          },
        });
      }

      // 5. NPCs (G=4)
      for (const npc of (this.world.npcs || [])) {
        if (npc.hidden) continue;
        drawables.push({
          sortY: npc.y,
          draw: () => {
            const pos = this.world.getInterpolatedNpc(npc, alpha);
            const sx = pos.x - cam.x;
            const sy = HUD_H + pos.y - cam.y;
            if (sx < -32 || sx > vw + 32 || sy < HUD_H - 12 || sy > vh + 64) return;
            const spr = this.world.getCharacterSprite(npc.archetype, npc.variant);
            if (spr) {
              const animId = npc.poseAnim ?? [0, 1, 2, 3][npc.dir & 3];
              const afCount = Math.max(1, spr.getAFrameCount(animId));
              const af = (npc.walking || npc.isChatting) ? (npc.animFrame % afCount) : 0;
              spr.drawAnimFrame(ctx, animId, af, sx, sy, 0);
            }
            const dist = Math.hypot(pos.x - pPos.x, pos.y - pPos.y);
            if (ui21 && (npc.hasObjectiveMarker || dist < 44)) {
              const markerY = sy - 54;
              if (npc.flirted) {
                ui21.drawFrame(ctx, 155, sx, markerY, 0, 0);
              } else if (npc.hasObjectiveMarker || dist < 34) {
                ui21.drawFrame(ctx, this.blinkPhase === 0 ? 59 : 156, sx, markerY, 0, 0);
              }
            }
          },
        });
      }

      // 6. Remote Multiplayer peers
      if (appState.mpState && appState.mpState.mode === 'roam' && appState.mpState.peers) {
        for (const peer of appState.mpState.peers) {
          if (peer.roomId !== this.world.roomId) continue;
          drawables.push({
            sortY: peer.y,
            draw: () => {
              const sx = peer.x - cam.x;
              const sy = HUD_H + peer.y - cam.y;
              const spr = this.world.getCharacterSprite(peer.archetype || 3, peer.variant || 0);
              if (spr) {
                const anim = peer.walking ? [4, 5, 6, 7][(peer.dir || 1) & 3] : [0, 1, 2, 3][(peer.dir || 1) & 3];
                const af = peer.walking ? (Math.floor(Date.now() / 160) % Math.max(1, spr.getAFrameCount(anim))) : 0;
                spr.drawAnimFrame(ctx, anim, af, sx, sy, 0);
              }
              this._drawOutlinedString(ctx, this._fSmall(), peer.name || 'Peer', sx, sy - 56, HCENTER | TOP, FONT_BLACK, FONT_WHITE);
              if (peer.emote && peer.emoteUntil > Date.now()) {
                this._drawPanel(ctx, sx - 26, sy - 71, 52, 12, '#ffffff', '#000000');
                this._fSmall().drawString(ctx, peer.emote, sx, sy - 69, HCENTER | TOP, FONT_BLACK);
              }
            },
          });
        }
      }

      // 7. Local Player (G=15)
      drawables.push({
        sortY: pPos.y,
        draw: () => {
          const sx = pPos.x - cam.x;
          const sy = HUD_H + pPos.y - cam.y;
          const spr = this.world.getCharacterSprite(this.world.player.archetype, this.world.player.variant);
          if (spr) {
            const anim = this.world.player.walking
              ? [4, 5, 6, 7][this.world.player.dir & 3]
              : [0, 1, 2, 3][this.world.player.dir & 3];
            const af = this.world.player.walking
              ? (this.world.player.animFrame % Math.max(1, spr.getAFrameCount(anim)))
              : 0;
            spr.drawAnimFrame(ctx, anim, af, sx, sy, 0);
          }
          if (appState.mpState && appState.mpState.mode === 'roam') {
            this._drawOutlinedString(ctx, this._fSmall(), this.world.playerName, sx, sy - 56, HCENTER | TOP, FONT_BLACK, FONT_WHITE);
            if (appState.mpState.localEmote && appState.mpState.localEmoteUntil > Date.now()) {
              this._drawPanel(ctx, sx - 26, sy - 71, 52, 12, '#fffb99', '#000000');
              this._fSmall().drawString(ctx, appState.mpState.localEmote, sx, sy - 69, HCENTER | TOP, FONT_BLACK);
            }
          }
        },
      });

      drawables.sort((a, b) => a.sortY - b.sortY);
      for (const d of drawables) d.draw();

      // 8. Overdraw tiles (&8 flag per f.java:7802)
      for (let ty = startTy; ty <= endTy; ty++) {
        for (let tx = startTx; tx <= endTx; tx++) {
          const idx = ty * room.w + tx;
          if ((room.colMap[idx] & 8) === 0) continue;
          const tileId = room.tiles[idx];
          if (tileId === 255 || tileId >= ts.frames.length) continue;
          const flag = room.flags[idx] & 15;
          const ox = (flag & 1) !== 0 ? 12 : 0;
          const oy = (flag & 2) !== 0 ? 12 : 0;
          ts.drawFrame(ctx, tileId, tx * 12 - cam.x + ox, HUD_H + ty * 12 - cam.y + oy, flag, tilePal);
        }
      }
    }

    // 9. Objective Compass Arrow (G=18, d.java:1134-1169 -> /6[21] frames 26..33)
    const compass = this.world.compass;
    if (compass && compass.visible && appState.screen === 'gameplay') {
      const ui21 = this._uiSprite(21);
      if (ui21) {
        const cx = Math.max(10, Math.min(166, Math.round(compass.screenX ?? (compass.x - cam.x))));
        const cy = Math.max(70, Math.min(188, Math.round(compass.screenY ?? (HUD_H + compass.y - cam.y))));
        const dir = ((compass.animDir | 0) % 8 + 8) % 8;
        ui21.drawFrame(ctx, 26 + dir, cx, cy, 0, 0);
      }
    }

    // 10. Toast or Nearby NPC / Portal Bubble (f.java:7026-7041, 7438-7484)
    if (appState.screen === 'gameplay') {
      const ui21 = this._uiSprite(21);
      const nearNpc = this.world.findNearbyNpc(34);
      const nearPortal = this.world.nearbyPortal || null;
      if (this.world.toast.timerMs > 0) {
        ctx.fillStyle = '#101070';
        ctx.fillRect(0, 49, vw, 20);
        drawLineMIDP(ctx, 0, 49, vw - 1, 49, '#000000');
        drawLineMIDP(ctx, 0, 69, vw - 1, 69, '#000000');
        this._fSmall().drawString(ctx, this.world.toast.text, vw >> 1, 55, HCENTER | TOP, FONT_WHITE);
      } else if (nearNpc || nearPortal) {
        const label = nearNpc
          ? `${nearNpc.name}: ${this.i18n.t('talkPrompt')}`
          : (nearPortal.label || this._roomName(nearPortal.destRoom));
        const w = Math.min(vw - 16, Math.max(60, this._fSmall().measureWidth(label) + 14));
        const bx = (vw - w) >> 1;
        const by = vh - 30;
        ctx.fillStyle = '#000000';
        ctx.fillRect(bx, by, w, 16);
        ctx.fillStyle = '#ffffff';
        ctx.fillRect(bx + 1, by + 1, w - 2, 14);
        if (ui21) {
          ui21.drawFrame(ctx, 139, bx, by + 8, 0, 0);
          ui21.drawFrame(ctx, 149, bx + w, by + 8, 0, 0);
        }
        this._fSmall().drawString(ctx, label, vw >> 1, by + 4, HCENTER | TOP, FONT_BLACK);
      }
    }

    ctx.restore();
  }

  _roomName(roomId) {
    return this.i18n.lang === 'vi'
      ? (ROOM_NAMES[roomId]?.vi || `Phòng ${roomId}`)
      : (ROOM_NAMES[roomId]?.en || `Room ${roomId}`);
  }

  _renderGameplay(ctx, appState, alpha) {
    this._renderWorld(ctx, appState, alpha);
    const roomLabel = this._roomName(this.world.roomId);
    const sub = appState.mpState?.mode === 'roam'
      ? `${this.i18n.t('mpRoom')}: ${appState.mpState.roomCode}`
      : `${this.world.str(CHAPTERS[this.world.chapterIdx]?.titleGid) || ''}`;
    this._drawHudBar(ctx, roomLabel, sub);

    // f.java:3841-3858: MAP softkey bottom-left, MENU bottom-right
    this._drawSoftkeys(ctx, this.world.str(785) || this.i18n.t('skMap'), this.i18n.t('skMenu'));
  }

  /** Port of f.java:4061-4070, 4722-4837 (bL=1 dialogue_box) */
  _renderDialogueBox(ctx, appState, alpha) {
    this._renderWorld(ctx, appState, alpha);
    this._drawHudBar(ctx, this._roomName(this.world.roomId), '');

    const box = this.world.activeDialogueBox;
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;

    if (box) {
      // Speaker portrait above box if available
      if (box.portraitArch >= 2 && box.portraitArch <= 6) {
        const pspr = this.world.getCharacterSprite(box.portraitArch, box.portraitVar || 0);
        if (pspr) pspr.drawAnimFrame(ctx, 1, 0, 32, 134, 0);
      }
      if (ui21) {
        ui21.drawFrame(ctx, 0, cx, 88, 0, 0); // 180x71 dialogue banner at bottom
      } else {
        this._drawPanel(ctx, 4, 137, VIEW_W - 8, 69, '#ffffff', '#3a93c2');
      }
      const fs = this._fSmall();
      if (box.speakerName) {
        this._drawOutlinedString(ctx, this._fLarge(), box.speakerName, 10, 132, LEFT | BOTTOM, FONT_BLACK, FONT_WHITE);
      }
      const pageText = Array.isArray(box.pages) ? (box.pages[box.pageIdx || 0] || '') : (box.text || '');
      const lines = fs.wrapText(pageText, VIEW_W - 26);
      for (let i = 0; i < Math.min(4, lines.length); i++) {
        fs.drawString(ctx, lines[i], 12, 154 + i * 10, LEFT | TOP, FONT_BLACK);
      }
      if (ui21 && this.blinkPhase === 0) {
        ui21.drawFrame(ctx, 40, VIEW_W - 10, VIEW_H - 8, 0, 0);
      }
    }
    this._drawSoftkeys(ctx, '', '');
  }

  /** Port of f.java:4071-4076 (bL=2 cutscene) */
  _renderCutscene(ctx, appState, alpha) {
    if (this.world.activeDialogueBox) {
      this._renderDialogueBox(ctx, appState, alpha);
    } else {
      this._renderWorld(ctx, appState, alpha);
      this._drawHudBar(ctx, this._roomName(this.world.roomId), '');
    }
    // Letterbox / skip prompt
    const skipTxt = (this.world.str(38) || this.i18n.t('skNext')).toUpperCase();
    this._drawOutlinedString(ctx, this._fSmall(), skipTxt, VIEW_W - 6, VIEW_H - 6, RIGHT | BOTTOM, FONT_BLACK, FONT_WHITE);
  }

  /** Port of f.java:5096-5249, 7082-7132 (Q() / /6[44] stage + /6[21] meter + choices) */
  _renderFlirt(ctx, appState) {
    this._drawCheckerboard(ctx);
    const st = this.world.activeDiaState;
    if (!st) return;

    const ui21 = this._uiSprite(21);
    const ui44 = this._uiSprite(44);
    const cx = VIEW_W >> 1;

    // Top HUD strip with /6[21] flirt attraction meter (f.java:7082-7118)
    ctx.fillStyle = HUD_STRIP_BG;
    ctx.fillRect(0, 0, VIEW_W, HUD_H);
    drawLineMIDP(ctx, 0, HUD_H - 1, VIEW_W - 1, HUD_H - 1, '#5888b8');
    if (ui21) {
      const refY = 117; // 104 + 13 -> places fr[103] y=0..28, fr[104] y=12..26
      ui21.drawFrame(ctx, 103, cx, refY, 0, 0);
      ui21.drawFrame(ctx, 104, cx, refY, 0, 0);
      const maxVal = Math.max(100, st.threshold || 50, st.attraction || 0);
      const thrRatio = Math.min(1, Math.max(0, (st.threshold || 50) / maxVal));
      const attRatio = Math.min(1, Math.max(0, (st.attraction || 0) / maxVal));
      this._drawGradientBar(ctx, cx - 77, 14, 152, 10, attRatio, st.attraction >= st.threshold ? 1 : 2);
      ui21.drawFrame(ctx, 105, cx - 77 + Math.round(152 * thrRatio), refY, 0, 0);
      ui21.drawFrame(ctx, 68, Math.max(12, cx - 77 + Math.round(152 * attRatio)), refY + 10, 0, 0);
    }

    // Topic header centered on meter
    if (st.topic) {
      this._fSmall().drawString(ctx, st.topic, cx, 3, HCENTER | TOP, FONT_NAVY);
    } else {
      this._fSmall().drawString(ctx, `${this.i18n.t('attraction')}: ${st.attraction}/${st.threshold}`, cx, 3, HCENTER | TOP, FONT_NAVY);
    }

    // Stage portraits above speech card (y=30..78, feet resting cleanly on card top)
    const npcArch = this.world.activeNpc?.archetype || (this.world.gender === 0 ? 2 : 3);
    const npcSpr = this.world.getCharacterSprite(npcArch, this.world.activeNpc?.variant || 0);
    if (npcSpr) {
      const poseAnim = st.poseId > 0 ? st.poseId : (st.mood ? 24 : 1);
      const safeAnim = poseAnim < npcSpr.anims.length ? poseAnim : 1;
      npcSpr.drawAnimFrame(ctx, safeAnim, 0, 34, 78, 0);
    }
    const playerSpr = this.world.getCharacterSprite(this.world.player.archetype, this.world.player.variant || 0);
    if (playerSpr) {
      playerSpr.drawAnimFrame(ctx, 1, 0, VIEW_W - 34, 78, 0);
    }

    // /6[44] Flirt speech stage card (f.java:5100-5107)
    const isPlayerTurn = st.speakerId > 90 || st.speakerId === (this.world.gender === 1 ? 0 : 7);
    if (ui44) {
      const frIdx = (st.choices.length > 0 ? 2 : 0) + (isPlayerTurn ? 0 : 1);
      ui44.drawFrame(ctx, Math.min(frIdx, ui44.frames.length - 1), cx, 82, 0, 0);
    } else {
      this._drawPanel(ctx, 2, 80, VIEW_W - 4, 124, '#f7f1da', '#3d3d3d');
    }

    // Speaker Name (f.java:5117-5144)
    const speakerName = st.speakerId > 90
      ? this.world.playerName
      : (this.world.str(563 + st.speakerId) || this.world.activeNpc?.name || 'Classmate');
    this._fLarge().drawString(ctx, `${speakerName}:`, 8, 92, LEFT | BOTTOM, FONT_RED);

    // Floating Best/Good/Bad feedback (f.java:7122-7127)
    if (this.world.flirtStats.timerMs > 0 && this.world.flirtStats.lastQuality) {
      const q = this.world.flirtStats.lastQuality;
      const lbl = q === 'best' ? `${this.i18n.t('best')} +${this.world.flirtStats.lastDelta}`
        : q === 'good' ? `${this.i18n.t('good')} +${this.world.flirtStats.lastDelta}`
        : `${this.i18n.t('bad')} ${this.world.flirtStats.lastDelta}`;
      this._drawOutlinedString(ctx, this._fLarge(), lbl.toUpperCase(), cx, 48, HCENTER | TOP, q === 'bad' ? FONT_RED : FONT_BLUE, FONT_WHITE);
    }

    const fs = this._fSmall();
    if (st.choices.length > 0) {
      const sel = appState.choiceCursor | 0;
      let y = 98;
      for (let i = 0; i < st.choices.length; i++) {
        const ch = st.choices[i];
        const lines = fs.wrapText(ch.text, VIEW_W - 38);
        const lineH = fs.lineStep;
        const blockH = Math.min(4, Math.max(1, lines.length)) * lineH + 4;
        const isSel = i === sel;
        if (isSel) {
          ctx.fillStyle = '#86d6ff'; // f.java:5191 (8836863)
          ctx.fillRect(8, y - 2, VIEW_W - 16, blockH);
        }
        if (ui21) {
          ui21.drawFrame(ctx, isSel ? 10 : 11, 15, y + 3, 0, 0);
        }
        for (let l = 0; l < Math.min(4, lines.length); l++) {
          fs.drawString(ctx, lines[l], 25, y + l * lineH, LEFT | TOP, isSel ? FONT_NAVY : FONT_BLACK);
        }
        appState.choiceRects.push({ x: 8, y: y - 2, w: VIEW_W - 16, h: blockH, idx: i });
        y += blockH + 4;
      }
    } else {
      const lines = fs.wrapText(st.text || '...', VIEW_W - 30);
      for (let i = 0; i < Math.min(8, lines.length); i++) {
        fs.drawString(ctx, lines[i], cx, 110 + i * 10, HCENTER | TOP, FONT_BLACK);
      }
      if (ui21 && this.blinkPhase === 0) {
        ui21.drawFrame(ctx, 40, VIEW_W - 10, VIEW_H - 12, 0, 0);
      }
    }

    this._drawSoftkeys(ctx, st.choices.length > 0 ? -4 : '', -3);
  }

  /** Port of f.java:9463-9561 (B(): /6[21] fr[48] modal + stats + NPC win/lose anim) */
  _renderFlirtResult(ctx, appState) {
    this._drawCheckerboard(ctx);
    const st = this.world.activeDiaState;
    const won = st?.won;
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;

    if (ui21) {
      ui21.drawFrame(ctx, 48, cx, 93, 0, 0);
    } else {
      this._drawPanel(ctx, 4, 50, VIEW_W - 8, 132, '#f6ffff', '#6e9791');
    }

    const hdr = won ? (this.world.str(1711) || this.i18n.t('flirtWin')) : this.i18n.t('flirtLose');
    this._fLarge().drawString(ctx, hdr, cx, 64, HCENTER | VCENTER, won ? FONT_BLUE : FONT_RED);

    const fs = this._fSmall();
    if (won || st?.canStillWin !== false) {
      fs.drawString(ctx, `${this.world.str(1712) || 'Best:'} ${this.world.flirtStats.best}`, 15, 96, LEFT | TOP, FONT_BLACK);
      fs.drawString(ctx, `${this.world.str(1713) || 'Good:'} ${this.world.flirtStats.good}`, 15, 108, LEFT | TOP, FONT_NAVY);
      fs.drawString(ctx, `${this.world.str(1714) || 'Bad:'} ${this.world.flirtStats.bad}`, 15, 120, LEFT | TOP, FONT_RED);
      fs.drawString(ctx, `${this.i18n.t('attraction')}: ${st?.attraction ?? 0}/${st?.threshold ?? 50}`, 15, 136, LEFT | TOP, FONT_BLUE);
    } else {
      const failMsg = this.world.str(1707) || this.i18n.t('completeFailure') || 'Complete Failure!';
      const lines = fs.wrapText(failMsg, 140);
      for (let i = 0; i < Math.min(4, lines.length); i++) {
        fs.drawString(ctx, lines[i], cx, 96 + i * 10, HCENTER | TOP, FONT_BLACK);
      }
    }

    const npcSpr = this.world.getCharacterSprite(this.world.activeNpc?.archetype || 2, this.world.activeNpc?.variant || 0);
    if (npcSpr) {
      const anim = won ? 36 : 24;
      const af = Math.floor(Date.now() / 200) % Math.max(1, npcSpr.getAFrameCount(anim));
      npcSpr.drawAnimFrame(ctx, anim, af, 136, 152, 0);
    }

    if (ui21 && this.blinkPhase === 0) {
      ui21.drawFrame(ctx, 40, 157, 172, 0, 0);
    }
    this._drawSoftkeys(ctx, -4, won ? '' : -3);
  }

  /** Port of f.java:4143-4191 (bL=9: /6[33] curtain + player anim 40 + /6[21] fr[59] stars) */
  _renderLevelUp(ctx, appState, alpha) {
    this._renderWorld(ctx, appState, alpha);
    const ui33 = this._uiSprite(33);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;

    if (ui33 && ui33.anims.length > 1) {
      const af = Math.floor(Date.now() / 160) % Math.max(1, ui33.getAFrameCount(1));
      ui33.drawAnimFrame(ctx, 1, af, cx, VIEW_H >> 1, 0);
    } else {
      this._drawPanel(ctx, 10, 28, VIEW_W - 20, 152, '#f6ffff', '#6e9791');
    }

    const hdr = (this.world.str(170) || 'LEVEL UP!').toUpperCase();
    this._fLarge().drawString(ctx, hdr, cx, 62, HCENTER | VCENTER, FONT_BLACK);
    if (ui21) {
      const hw = (this._fLarge().measureWidth(hdr) >> 1) + 12;
      ui21.drawFrame(ctx, 59, cx - hw, 62, 0, 0);
      ui21.drawFrame(ctx, 59, cx + hw, 62, 0, 0);
    }

    const playerSpr = this.world.getCharacterSprite(this.world.player.archetype, this.world.player.variant || 0);
    if (playerSpr) {
      const af = Math.floor(Date.now() / 180) % Math.max(1, playerSpr.getAFrameCount(40));
      playerSpr.drawAnimFrame(ctx, 40, af, cx, 131, 0);
    }

    this._fSmall().drawString(ctx, `${this.world.str(169) || 'Popularity Level'} ${this.world.level + 1}`, cx, 150, HCENTER | VCENTER, FONT_NAVY);
    this._fLarge().drawString(ctx, this.world.getLevelTitle() || '', cx, 162, HCENTER | VCENTER, FONT_BLUE);

    if (this.blinkPhase === 0) {
      this._drawOutlinedString(ctx, this._fLarge(), (this.world.str(38) || 'PRESS 5').toUpperCase(), cx, VIEW_H - 4, HCENTER | BOTTOM, FONT_BLACK, FONT_WHITE);
    }
  }

  /** Port of f.java:3911-3965 (I(): ending report card /6[21] fr[158] + grades + credits) */
  _renderEndingCredits(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const endSt = appState.endingState || {};

    if (!endSt.creditsDone) {
      ctx.fillStyle = '#ffffff';
      ctx.fillRect(0, 44, VIEW_W, 112);
      drawLineMIDP(ctx, 0, 44, VIEW_W - 1, 44, '#94b6cc');
      drawLineMIDP(ctx, 0, 156, VIEW_W - 1, 156, '#94b6cc');
      const fs = this._fSmall();
      const body = (this.world.str(99, ['1.1.5']) || 'HIGH SCHOOL HOOK UPS').replace(/%s0/g, '1.1.5');
      const lines = fs.wrapText(body, VIEW_W - 20);
      const scroll = endSt.scrollY ?? 0;
      ctx.save();
      ctx.beginPath();
      ctx.rect(0, 46, VIEW_W, 108);
      ctx.clip();
      for (let i = 0; i < lines.length; i++) {
        const ly = 152 - scroll + i * fs.lineStep;
        if (ly > 36 && ly < 160) fs.drawString(ctx, lines[i], cx, ly, HCENTER | TOP, FONT_BLACK);
      }
      ctx.restore();
    } else {
      if (ui21) {
        ui21.drawFrame(ctx, 158, cx, 110, 0, 0);
        ui21.drawAnimFrame(ctx, 63, Math.floor(Date.now() / 160) % Math.max(1, ui21.getAFrameCount(63)), cx, 175, 0);
      }
      const grades = ['A+', 'A', 'B', 'C', 'D', 'F'];
      const gIdx = Math.max(0, Math.min(grades.length - 1, endSt.gradeIdx ?? 0));
      const fl = this._fLarge();
      for (let i = 0; i < grades.length; i++) {
        fl.drawString(ctx, grades[i], 18 + i * 24, 64, HCENTER | TOP, i === gIdx ? FONT_RED : FONT_GRAY);
      }
      const rankTxt = `${this.world.str(207) || 'Rank'} ${this.world.level + 1}`;
      fl.drawString(ctx, rankTxt, cx, 140, HCENTER | VCENTER, FONT_NAVY);
    }
    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:4099-4108 (Yearbook cast profile with /6[21] fr[18] & arrow sprites, no literal '4 / 6') */
  _renderYearbook(ctx, appState) {
    this._drawCheckerboard(ctx);
    const idx = ((appState.yearbookIdx | 0) % YEARBOOK_COUNT + YEARBOOK_COUNT) % YEARBOOK_COUNT;
    const prof = this.world.getYearbookProfile(idx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;

    this._drawHudBar(ctx, this.i18n.t('yearbook'), `${idx + 1}/${YEARBOOK_COUNT} - ${prof.name}`, { showLevel: false, showBar: false });

    if (ui21) {
      ui21.drawFrame(ctx, 18, cx, 102, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 36, VIEW_W - 16, 152);
    }

    const fs = this._fSmall();
    fs.drawString(ctx, `${this.world.str(1122)}: ${prof.nickname}`, 15, 55, LEFT | TOP, FONT_RED);

    const arch = 2 + (idx % 5);
    const spr = this.world.getCharacterSprite(arch, idx % 10);
    if (spr) spr.drawAnimFrame(ctx, 1, 0, VIEW_W - 28, 114, 0);

    let y = 70;
    const roleLines = fs.wrapText(`${this.world.str(1123)}: ${prof.role}`, VIEW_W - 64);
    for (let i = 0; i < Math.min(2, roleLines.length); i++) {
      fs.drawString(ctx, roleLines[i], 15, y, LEFT | TOP, FONT_NAVY);
      y += 9;
    }

    const scoopLines = fs.wrapText(`${this.world.str(1124)}: ${prof.scoop}`, VIEW_W - 64);
    y = Math.max(y + 2, 86);
    for (let i = 0; i < Math.min(4, scoopLines.length); i++) {
      fs.drawString(ctx, scoopLines[i], 15, y, LEFT | TOP, FONT_BLACK);
      y += 9;
    }

    const loveLines = fs.wrapText(`${this.world.str(1125)}: ${prof.loves}`, VIEW_W - 32);
    y = Math.max(y + 2, 122);
    for (let i = 0; i < Math.min(3, loveLines.length); i++) {
      fs.drawString(ctx, loveLines[i], 15, y, LEFT | TOP, FONT_BLUE);
      y += 9;
    }

    const quoteLines = fs.wrapText(prof.quote, VIEW_W - 32);
    const quoteY = Math.max(y + 3, 152);
    for (let i = 0; i < Math.min(3, quoteLines.length); i++) {
      fs.drawString(ctx, quoteLines[i], 15, quoteY + i * 9, LEFT | TOP, FONT_BLACK);
    }

    // Left / right /6[21] chevron anims (anim 41 / anim 40) cleanly in bottom bar
    if (ui21) {
      ui21.drawAnimFrame(ctx, 41, 0, 18, VIEW_H - 12, 0);
      ui21.drawAnimFrame(ctx, 40, 0, 42, VIEW_H - 12, 0);
    }
    this._drawSoftkeys(ctx, '', -3);
  }

  /** Port of f.java:12156-12215 (N(): /6[21] phone frame 128 + (I<<1), crisp tabs, no truncation) */
  _renderPausePhone(ctx, appState, alpha) {
    this._renderWorld(ctx, appState, alpha);
    const ui21 = this._uiSprite(21);
    const ui32 = this._uiSprite(32);
    const cx = VIEW_W >> 1;
    const tab = Math.max(0, Math.min(3, (appState.pauseTabIdx ?? appState.pauseTab ?? 0) | 0));
    const fs = this._fSmall();
    const fl = this._fLarge();

    if (ui21) {
      ui21.drawFrame(ctx, 128 + (tab << 1), cx, 100, 0, 0);
    } else {
      this._drawPanel(ctx, 6, 14, VIEW_W - 12, 188, '#f4aa04', '#000000');
    }

    // Phone screen ink color: tab 0 (#ffea0c yellow) uses black, tabs 1..3 (dark screens) use white
    const textPal = tab === 0 ? FONT_BLACK : FONT_WHITE;
    const subPal = tab === 0 ? FONT_NAVY : FONT_GRAY;

    const tabTitles = [
      this.world.str(1219) || this.i18n.t('tabObjectives'),
      this.world.str(1220) || this.i18n.t('tabInventory'),
      this.world.str(1221) || this.i18n.t('tabFriends') || 'Friends',
      this.world.str(1222) || this.i18n.t('skMenu'),
    ];
    fl.drawString(ctx, tabTitles[tab].toUpperCase(), cx, 22, HCENTER | VCENTER, FONT_WHITE);

    // Interactive phone keypad tab strip (y=160..182) cleanly visible & clickable
    const shortTabs = [
      this.i18n.t('tabObjectives') || 'Goals',
      this.i18n.t('tabInventory') || 'Bag',
      this.i18n.t('tabFriends') || 'Friends',
      this.i18n.t('skMenu') || 'Menu',
    ];
    appState.pauseTabRects = [];
    for (let i = 0; i < 4; i++) {
      const tx = 13 + i * 38;
      const tw = 36;
      const ty = 160;
      const th = 22;
      const isAct = i === tab;
      ctx.fillStyle = isAct ? '#fffb99' : '#242223';
      ctx.fillRect(tx, ty, tw, th);
      drawRectMIDP(ctx, tx, ty, tw - 1, th - 1, isAct ? '#000000' : '#ffffff');
      fs.drawString(ctx, shortTabs[i].slice(0, 7), tx + (tw >> 1), ty + 7, HCENTER | TOP, isAct ? FONT_BLACK : FONT_WHITE);
      appState.pauseTabRects.push({ x: tx, y: ty, w: tw, h: th, idx: i });
    }

    if (tab === 0) {
      let y = 41;
      for (const ob of (this.world.objectives || [])) {
        if (ui21) {
          ui21.drawFrame(ctx, ob.done ? 10 : 11, 18, y + 4, 0, 0);
        }
        const lines = fs.wrapText(ob.label || '', 120);
        for (const l of lines) {
          if (y < 136) fs.drawString(ctx, l, 28, y, LEFT | TOP, ob.done ? subPal : textPal);
          y += 10;
        }
        y += 2;
      }
    } else if (tab === 1) {
      const inv = this.world.inventory || [];
      if (inv.length === 0) {
        fs.drawString(ctx, this.i18n.t('emptyInv'), cx, 78, HCENTER | TOP, textPal);
      } else {
        for (let i = 0; i < Math.min(7, inv.length); i++) {
          fs.drawString(ctx, `- ${inv[i]}`, 18, 41 + i * 11, LEFT | TOP, textPal);
        }
      }
    } else if (tab === 2) {
      const friends = this.world.friends || [];
      if (friends.length === 0) {
        fs.drawString(ctx, this.i18n.t('openYearbookHint'), cx, 78, HCENTER | TOP, textPal);
      } else {
        let y = 41;
        for (let i = 0; i < Math.min(8, friends.length); i++) {
          const fr = friends[i];
          if (ui21) ui21.drawFrame(ctx, fr.met ? 155 : 156, 20, y + 4, 0, 0);
          fs.drawString(ctx, fr.name || '', 30, y, LEFT | TOP, fr.met ? textPal : subPal);
          y += 12;
        }
      }
    } else {
      const items = appState.pauseMenuItems || [
        { id: 'resume', label: this.i18n.t('skResume') },
        { id: 'options', label: this.i18n.t('options') },
        { id: 'help', label: this.i18n.t('help') },
        { id: 'main_menu', label: this.i18n.t('tabMenu') },
      ];
      const pCur = appState.pauseCursor | 0;
      for (let i = 0; i < Math.min(4, items.length); i++) {
        const iy = 49 + i * 19;
        const isSel = i === pCur;
        const item = items[i];
        const rawLabel = typeof item === 'string'
          ? (this.i18n.t(item === 'resume' ? 'skResume' : item === 'main_menu' ? 'tabMenu' : item) || item)
          : (item?.label || item?.id || '');
        if (ui32 && isSel) {
          ui32.drawFrame(ctx, 3 + (i % 5), cx, iy, 0, 0);
        }
        fs.drawString(ctx, String(rawLabel).toUpperCase(), cx, iy - 4, HCENTER | TOP, isSel ? FONT_BLACK : textPal);
        appState.choiceRects.push({ x: 16, y: iy - 9, w: 144, h: 18, idx: i });
      }
    }

    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:10517-10715 (aB(): checkerboard + /6[21] fr[52] frame + markers + scroll arrows) */
  _renderMinimap(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const mapTitle = (this.world.str(785) || this.i18n.t('minimapTitle')).toUpperCase();
    this._drawOutlinedString(ctx, this._fLarge(), mapTitle, cx, 13, HCENTER | TOP, FONT_BLACK, FONT_WHITE);

    const room = this.world.rooms.get(this.world.roomId);
    const colors = this.world.getMinimapColors(this.world.roomId);

    if (room && colors) {
      const cell = 3; // f.java:10518 bj = 3
      const mapW = room.w * cell;
      const mapH = room.h * cell;
      const boxW = 153;
      const boxH = 137;
      const maxCb = Math.max(0, mapW - boxW);
      const maxCc = Math.max(0, mapH - boxH);
      const cb = Math.max(0, Math.min(maxCb, appState.minimapCamX ?? Math.floor((this.world.player.x / 12) * cell - (boxW >> 1))));
      const cc = Math.max(0, Math.min(maxCc, appState.minimapCamY ?? Math.floor((this.world.player.y / 12) * cell - (boxH >> 1))));

      const ox = mapW < boxW ? 11 + ((boxW - mapW) >> 1) : 11;
      const oy = mapH < boxH ? 33 + ((boxH - mapH) >> 1) : 33;

      ctx.fillStyle = '#000000';
      ctx.fillRect(11, 33, boxW, boxH);

      ctx.save();
      ctx.beginPath();
      ctx.rect(11, 33, boxW, boxH);
      ctx.clip();

      for (let ty = 0; ty < room.h; ty++) {
        const py = oy + ty * cell - cc;
        if (py + cell < 33 || py > 170) continue;
        for (let tx = 0; tx < room.w; tx++) {
          const px = ox + tx * cell - cb;
          if (px + cell < 11 || px > 164) continue;
          ctx.fillStyle = colors[ty * room.w + tx];
          ctx.fillRect(px, py, cell, cell);
        }
      }

      // NPCs (fr[53] or crisp dot) & Portals & Player (fr[55])
      for (const pt of (this.world.activePortals || [])) {
        const px = ox + Math.floor((pt.x / 12) * cell) - cb;
        const py = oy + Math.floor((pt.y / 12) * cell) - cc;
        if (ui21) ui21.drawFrame(ctx, 47, px, py, 0, 0);
      }
      for (const npc of (this.world.npcs || [])) {
        if (npc.hidden) continue;
        const nx = ox + Math.floor((npc.x / 12) * cell) - cb;
        const ny = oy + Math.floor((npc.y / 12) * cell) - cc;
        if (ui21) {
          ui21.drawFrame(ctx, npc.hasObjectiveMarker ? 53 : 47, nx, ny, 0, 0);
        }
      }
      const plX = ox + Math.floor((this.world.player.x / 12) * cell) - cb;
      const plY = oy + Math.floor((this.world.player.y / 12) * cell) - cc;
      if (ui21) {
        ui21.drawFrame(ctx, 55, plX, plY - 4, 0, 0);
      }

      ctx.restore();

      if (ui21) {
        ui21.drawFrame(ctx, 52, cx, 104, 0, 0); // f.java:10682 minimap frame overlay
        if (cb > 0) ui21.drawFrame(ctx, 35, 12, 95, 0, 0);
        if (cb < maxCb) ui21.drawFrame(ctx, 31, 164, 95, 0, 0);
        if (cc > 0) ui21.drawFrame(ctx, 29, cx, 31, 0, 0);
        if (cc < maxCc) ui21.drawFrame(ctx, 33, cx, 153, 0, 0);
      }
    }

    this._drawOutlinedString(ctx, this._fLarge(), this._roomName(this.world.roomId).toUpperCase(), cx, 171, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);
    this._drawSoftkeys(ctx, '', -3);
  }

  /** Port of f.java:12560-12590 (R(): checkerboard + /6[21] fr[18] + /6[32] pills + gender toggle) */
  _renderConversations(ctx, appState) {
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const cy = VIEW_H >> 1;

    const genderLabel = this.world.gender === 0
      ? (this.world.str(570) || 'Lena')
      : (this.world.str(563) || 'Ben');
    this._drawOutlinedString(ctx, this._fLarge(), `${this.i18n.t('playingAs') || 'Playing as'} ${genderLabel}`, cx, 26, HCENTER | BOTTOM, FONT_BLACK, FONT_WHITE);
    this._drawOutlinedString(ctx, this._fSmall(), this.i18n.t('press7Change') || 'Press 7 to change', cx, 29, HCENTER | TOP, FONT_BLACK, FONT_WHITE);

    if (ui21) {
      ui21.drawFrame(ctx, 18, cx, cy, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 52, VIEW_W - 16, 138);
    }
    this._fLarge().drawString(ctx, (this.i18n.t('convReplay')).toUpperCase(), cx, 61, HCENTER | VCENTER, FONT_BLACK);

    const list = appState.convList || CONVERSATION_LIST;
    const sel = appState.convCursor | 0;
    const perPage = 5;
    const startIdx = Math.max(0, Math.min(Math.max(0, list.length - perPage), sel - (perPage - 1)));

    for (let i = 0; i < Math.min(perPage, list.length); i++) {
      const idx = startIdx + i;
      const item = list[idx];
      const py = 82 + i * 19;
      const title = this.i18n.lang === 'vi' ? item.titleVi : item.titleEn;
      const done = this.world.completedDia.has(item.diaId);
      const rect = this._drawMenuPill(ctx, cx, py, `${idx + 1}. ${title}`.slice(0, 18), idx === sel, idx, { checked: done });
      appState.choiceRects.push({ ...rect, idx });
    }

    if (ui21 && list.length > perPage) {
      if (startIdx > 0) ui21.drawFrame(ctx, 39, cx, 71, 0, 0);
      if (startIdx + perPage < list.length) ui21.drawFrame(ctx, 38, cx, 178, 0, 0);
    }

    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:11640-11670 & 13004-13073 (K()/V(): Options inside /6[21] fr[18] + /6[32] pills) */
  _renderOptions(ctx, appState, alpha) {
    if (appState.inGame || appState.prevScreen === 'pause') {
      this._renderWorld(ctx, appState, alpha);
    } else {
      this._drawCheckerboard(ctx);
    }
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const frameY = (VIEW_H >> 1) - 20;

    if (ui21) {
      ui21.drawFrame(ctx, 18, cx, frameY, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 33, VIEW_W - 16, 151);
    }

    const hdr = (this.world.str(68) || this.i18n.t('options')).toUpperCase();
    this._fLarge().drawString(ctx, hdr, cx, frameY - 43, HCENTER | VCENTER, FONT_BLACK);

    const rows = appState.optionRows || [];
    const sel = appState.optionCursor | 0;
    for (let i = 0; i < rows.length; i++) {
      const py = 68 + i * 24;
      const text = rows[i].value && rows[i].value !== '---' ? `${rows[i].label}: ${rows[i].value}` : rows[i].label;
      const rect = this._drawMenuPill(ctx, cx, py, text.slice(0, 20), i === sel, i);
      appState.choiceRects.push({ ...rect, idx: i });
    }

    this._drawSoftkeys(ctx, -4, -3);
  }

  /** Port of f.java:12641-12722 (S(): Help 5 pages inside /6[21] fr[18] + arrow sprites fr[41]/fr[40]) */
  _renderHelp(ctx, appState, alpha) {
    if (appState.inGame || appState.prevScreen === 'pause') {
      this._renderWorld(ctx, appState, alpha);
    } else {
      this._drawCheckerboard(ctx);
    }
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const frameY = (VIEW_H >> 1) - 20;
    const page = ((appState.helpPage | 0) % 5 + 5) % 5;

    if (ui21) {
      ui21.drawFrame(ctx, 18, cx, frameY, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 33, VIEW_W - 16, 151);
    }

    const hdr = (this.world.str(69) || this.i18n.t('help')).toUpperCase();
    this._fLarge().drawString(ctx, hdr, cx, frameY - 43, HCENTER | VCENTER, FONT_BLACK);

    const txt = this.i18n.lang === 'vi' ? this.i18n.helpPageVi(page) : (this.world.str(913 + page) || '');
    const fs = this._fSmall();
    const lines = fs.wrapText(txt, 132);
    for (let i = 0; i < Math.min(10, lines.length); i++) {
      fs.drawString(ctx, lines[i], 22, 58 + i * 9, LEFT | TOP, FONT_BLACK);
    }

    fs.drawString(ctx, `${page + 1}/5`, cx, 152, HCENTER | TOP, FONT_NAVY);
    if (ui21) {
      if (page > 0) ui21.drawAnimFrame(ctx, 41, 0, 30, 156, 0);
      if (page < 4) ui21.drawAnimFrame(ctx, 40, 0, VIEW_W - 30, 156, 0);
    }

    this._drawSoftkeys(ctx, '', -3);
  }

  /** Port of f.java:12315-12324 (O(): About smooth vertical scroller) */
  _renderAbout(ctx, appState) {
    this._drawCheckerboard(ctx);
    const cx = VIEW_W >> 1;
    const fs = this._fSmall();

    ctx.fillStyle = '#ffffff';
    ctx.fillRect(0, 52, VIEW_W, 100);
    drawLineMIDP(ctx, 0, 52, VIEW_W - 1, 52, '#94b6cc');
    drawLineMIDP(ctx, 0, 152, VIEW_W - 1, 152, '#94b6cc');

    const title = (this.world.str(71) || this.i18n.t('about')).toUpperCase();
    this._drawOutlinedString(ctx, this._fLarge(), title, cx, 32, HCENTER | VCENTER, FONT_BLACK, FONT_WHITE);

    const rawCredits = this.world.str(99, ['1.1.5']) || 'HIGH SCHOOL HOOK UPS';
    const body = `${rawCredits.replace(/%s0/g, '1.1.5')}\n\n${this.i18n.t('aboutBody')}`;
    const lines = fs.wrapText(body, VIEW_W - 20);
    const totalH = lines.length * fs.lineStep;
    const scrollY = appState.aboutScrollY != null
      ? (appState.aboutScrollY % (totalH + 100))
      : Math.floor((Date.now() / 45) % (totalH + 100));

    ctx.save();
    ctx.beginPath();
    ctx.rect(0, 54, VIEW_W, 96);
    ctx.clip();
    for (let i = 0; i < lines.length; i++) {
      const ly = 150 - scrollY + i * fs.lineStep;
      if (ly > 44 && ly < 154) {
        fs.drawString(ctx, lines[i], cx, ly, HCENTER | TOP, FONT_BLACK);
      }
    }
    ctx.restore();

    this._drawSoftkeys(ctx, '', -3);
  }

  /** Port of f.java:12839-12945 (T(): Confirmation modal inside /6[21] fr[19] + YES/NO pills) */
  _renderConfirm(ctx, appState, alpha) {
    const modal = appState.confirmModal || {};
    if (modal.returnScreen === 'pause' || modal.bg === 'world') {
      this._renderWorld(ctx, appState, alpha);
    } else if (modal.bg === 'title') {
      this._renderTitle(ctx);
    } else {
      this._drawCheckerboard(ctx);
    }

    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;
    const frameY = (VIEW_H >> 1) - 20;

    if (ui21) {
      ui21.drawFrame(ctx, 19, cx, frameY, 0, 0);
    } else {
      this._drawPanel(ctx, 8, 48, VIEW_W - 16, 121);
    }

    const title = (modal.title || 'CONFIRM').toUpperCase();
    this._fLarge().drawString(ctx, title, cx, frameY - 28, HCENTER | VCENTER, FONT_BLACK);

    const fs = this._fSmall();
    const lines = fs.wrapText(modal.body || '', 136);
    for (let i = 0; i < Math.min(4, lines.length); i++) {
      fs.drawString(ctx, lines[i], cx, 72 + i * 10, HCENTER | TOP, FONT_NAVY);
    }

    const yesLbl = (this.world.str(6) || this.i18n.t('yes') || 'YES').toUpperCase();
    const noLbl = (this.world.str(7) || this.i18n.t('no') || 'NO').toUpperCase();
    const cur = modal.cursor | 0;
    const r0 = this._drawMenuPill(ctx, cx, 124, yesLbl, cur === 0, 2);
    const r1 = this._drawMenuPill(ctx, cx, 144, noLbl, cur === 1, 0);
    appState.choiceRects.push({ ...r0, idx: 0 }, { ...r1, idx: 1 });

    this._drawSoftkeys(ctx, -4, -3);
  }

  _renderMpFlirt(ctx, appState) {
    const mp = appState.mpState;
    if (!mp) return;
    this._drawCheckerboard(ctx);
    const ui21 = this._uiSprite(21);
    const cx = VIEW_W >> 1;

    this._drawHudBar(
      ctx,
      `${this.i18n.t('flirtShowdown')} R${(mp.roundIdx | 0) + 1}/${mp.totalRounds || 5}`,
      mp.finished ? this.i18n.t('matchOver') : `${this.i18n.t('timeLeft')}: ${Math.max(0, Math.ceil((mp.roundTimeMs || 0) / 1000))}s`,
      { showLevel: false, showBar: false },
    );

    const fs = this._fSmall();
    let px = 4;
    for (const p of (mp.players || [])) {
      const w = Math.floor((VIEW_W - 8) / Math.max(1, mp.players.length)) - 2;
      const isMe = p.id === mp.localId;
      this._drawPanel(ctx, px, 32, w, 18, isMe ? '#fffb99' : '#ffffff', isMe ? '#d02020' : '#6e9791');
      fs.drawString(ctx, `${(p.name || 'P').slice(0, 6)}:${p.score || 0}`, px + (w >> 1), 37, HCENTER | TOP, isMe ? FONT_RED : FONT_BLACK);
      px += w + 2;
    }

    if (mp.finished) {
      if (ui21) ui21.drawFrame(ctx, 19, cx, 108, 0, 0);
      else this._drawPanel(ctx, 10, 60, VIEW_W - 20, 128);
      this._fLarge().drawString(ctx, mp.winnerText || 'GG!', cx, 78, HCENTER | TOP, FONT_BLUE);
      const sorted = [...(mp.players || [])].sort((a, b) => (b.score || 0) - (a.score || 0));
      for (let i = 0; i < sorted.length; i++) {
        fs.drawString(ctx, `#${i + 1} ${sorted[i].name} - ${sorted[i].score} pts`, 20, 102 + i * 13, LEFT | TOP, i === 0 ? FONT_RED : FONT_BLACK);
      }
      this._drawSoftkeys(ctx, -4, -3);
      return;
    }

    this._drawPanel(ctx, 6, 54, VIEW_W - 12, 38, '#ffffff', '#6e9791');
    const qLines = fs.wrapText(mp.promptText || '...', VIEW_W - 24);
    for (let i = 0; i < Math.min(3, qLines.length); i++) {
      fs.drawString(ctx, qLines[i], 12, 59 + i * 10, LEFT | TOP, FONT_BLACK);
    }

    const choices = mp.choices || [];
    const sel = appState.mpChoiceCursor | 0;
    let y = 96;
    for (let i = 0; i < choices.length; i++) {
      const c = choices[i];
      const lines = fs.wrapText(c.text, VIEW_W - 34);
      const h = Math.min(3, Math.max(1, lines.length)) * 9 + 6;
      const isSel = i === sel;
      const picked = mp.localPickedIdx === i;
      this._drawPanel(ctx, 6, y, VIEW_W - 12, h, picked ? '#c7ff99' : isSel ? '#86d6ff' : '#ffffff', isSel ? '#104058' : '#6e9791');
      if (ui21) ui21.drawFrame(ctx, isSel ? 10 : 11, 14, y + 6, 0, 0);
      for (let l = 0; l < Math.min(3, lines.length); l++) {
        fs.drawString(ctx, lines[l], 22, y + 3 + l * 9, LEFT | TOP, FONT_BLACK);
      }
      appState.choiceRects.push({ x: 6, y, w: VIEW_W - 12, h, idx: i });
      y += h + 3;
    }

    this._drawSoftkeys(ctx, -4, -3);
  }
}
