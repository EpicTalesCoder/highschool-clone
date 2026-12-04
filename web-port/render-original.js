// Port of f.java, d.java, g.java Canvas 2D renderer (J2ME native HUD & gameplay views)
import {
  VIEW_W, VIEW_H, HUD_H, GAME_VIEW_H,
  GAMEPLAY_VIEW_W, GAMEPLAY_VIEW_H, GAMEPLAY_WORLD_H,
  LEFT, RIGHT, TOP, BOTTOM, HCENTER, VCENTER,
  drawRectMIDP, drawLineMIDP, lerpCoordRound,
} from './midp-graphics.js';
import {
  CHAPTERS, CONVERSATION_LIST, ROOM_NAMES, YEARBOOK_COUNT,
} from './world-engine.js';

const PAL = {
  bgDark: '#16091e',
  barBg: '#99ccff',    // f.java:4200 10079487 (HUD header strip 0x99CCFF)
  barBorder: '#3b5280',
  panelBg: '#271133',
  panelInner: '#38194a',
  panelHi: '#e91e63',
  panelCyan: '#2de2e6',
  panelBorder: '#ff8ec7',
  choiceBg: '#1b2640',
  choiceSel: '#86d1ff', // f.java:4748 8836863
  textWhite: 0,         // BSprite font palette 0
  textDark: 1,
  textCyan: 2,
  textRed: 3,
  textGold: 4,
  textPink: 5,
};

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

  _drawPanel(ctx, x, y, w, h, fill = PAL.panelBg, border = PAL.panelBorder) {
    ctx.fillStyle = fill;
    ctx.fillRect(x, y, w, h);
    drawRectMIDP(ctx, x, y, w - 1, h - 1, border);
  }

  _drawSoftkeys(ctx, leftLabel, rightLabel) {
    const vw = ctx.canvas.width || VIEW_W;
    const vh = ctx.canvas.height || VIEW_H;
    ctx.fillStyle = '#14091b';
    ctx.fillRect(0, vh - 13, vw, 13);
    drawLineMIDP(ctx, 0, vh - 13, vw - 1, vh - 13, '#6d3169');
    const f = this._fSmall();
    if (leftLabel) {
      f.drawString(ctx, leftLabel, 3, vh - 11, LEFT | TOP, 4);
    }
    if (rightLabel) {
      f.drawString(ctx, rightLabel, vw - 3, vh - 11, RIGHT | TOP, 4);
    }
  }

  _drawHudBar(ctx, title, subText = '') {
    const vw = ctx.canvas.width || VIEW_W;
    ctx.fillStyle = PAL.barBg;
    ctx.fillRect(0, 0, vw, HUD_H);
    drawLineMIDP(ctx, 0, HUD_H - 1, vw - 1, HUD_H - 1, PAL.barBorder);

    const f = this._fSmall();
    const fl = this._fLarge();

    // Left: Area/chapter + room
    f.drawString(ctx, title, 4, 3, LEFT | TOP, 1);
    if (subText) {
      f.drawString(ctx, subText, 4, 15, LEFT | TOP, 5);
    }

    // Right: Popularity stars + Level badge (f.java:7531-7542)
    const lvText = `Lv.${this.world.level + 1}`;
    fl.drawString(ctx, lvText, vw - 4, 3, RIGHT | TOP, 1);
    const popW = 46;
    const popX = vw - 4 - popW;
    ctx.fillStyle = '#1b2845';
    ctx.fillRect(popX, 17, popW, 7);
    const fillW = Math.round((Math.min(this.world.popularity, this.world.maxPopularity) / Math.max(1, this.world.maxPopularity)) * (popW - 2));
    ctx.fillStyle = '#ff4b91';
    ctx.fillRect(popX + 1, 18, Math.max(2, fillW), 5);
    drawRectMIDP(ctx, popX, 17, popW - 1, 6, '#3b5280');
  }

  render(appState, alpha = 1) {
    const isGameplay = appState.screen === 'gameplay';
    const targetW = isGameplay ? GAMEPLAY_VIEW_W : VIEW_W;
    const targetH = isGameplay ? GAMEPLAY_VIEW_H : VIEW_H;
    if (this.canvas.width !== targetW || this.canvas.height !== targetH) {
      this.canvas.width = targetW;
      this.canvas.height = targetH;
    }

    const ctx = this.ctx;
    ctx.imageSmoothingEnabled = false;
    this.blinkPhase = Math.floor(Date.now() / 650) % 2;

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
      case 'flirt':
        this._renderFlirt(ctx, appState);
        break;
      case 'flirt_result':
        this._renderFlirtResult(ctx, appState);
        break;
      case 'level_up':
        this._renderLevelUp(ctx, appState);
        break;
      case 'yearbook':
        this._renderYearbook(ctx, appState);
        break;
      case 'pause':
        this._renderPausePhone(ctx, appState);
        break;
      case 'minimap':
        this._renderMinimap(ctx, appState);
        break;
      case 'conversations':
        this._renderConversations(ctx, appState);
        break;
      case 'options':
        this._renderOptions(ctx, appState);
        break;
      case 'help':
        this._renderHelp(ctx, appState);
        break;
      case 'about':
        this._renderAbout(ctx, appState);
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
      this._fLarge().drawString(ctx, 'GAMELOFT', VIEW_W >> 1, VIEW_H >> 1, HCENTER | VCENTER, 1);
    }
  }

  _renderTitle(ctx) {
    ctx.fillStyle = '#1b0b28';
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const img = this.world.titleCoverImage;
    if (img && img.complete && img.naturalWidth > 0) {
      ctx.drawImage(img, 0, 0, VIEW_W, VIEW_H);
    } else {
      this._fLarge().drawString(ctx, 'HIGH SCHOOL\nHOOK UPS', VIEW_W >> 1, 80, HCENTER | TOP, 4);
    }
    if (this.blinkPhase === 0) {
      const prompt = this.i18n.t('press5');
      ctx.fillStyle = 'rgba(22, 9, 30, 0.78)';
      ctx.fillRect(28, VIEW_H - 24, VIEW_W - 56, 14);
      drawRectMIDP(ctx, 28, VIEW_H - 24, VIEW_W - 57, 13, '#ff8ec7');
      this._fLarge().drawString(ctx, prompt, VIEW_W >> 1, VIEW_H - 21, HCENTER | TOP, 4);
    }
  }

  _renderMainMenu(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const img = this.world.titleCoverImage;
    if (img && img.complete && img.naturalWidth > 0) {
      ctx.save();
      ctx.globalAlpha = 0.25;
      ctx.drawImage(img, 0, 0, VIEW_W, VIEW_H);
      ctx.restore();
    }

    // Header banner
    this._drawPanel(ctx, 8, 6, VIEW_W - 16, 26, '#3a124d', '#ff5da2');
    this._fLarge().drawString(ctx, 'HIGH SCHOOL HOOK UPS', VIEW_W >> 1, 13, HCENTER | TOP, 4);

    const items = appState.menuItems || [];
    const sel = appState.menuIdx | 0;
    const itemH = 17;
    const startY = 38;
    const f = this._fSmall();

    for (let i = 0; i < items.length; i++) {
      const y = startY + i * itemH;
      const isSel = i === sel;
      if (isSel) {
        ctx.fillStyle = '#e91e63';
        ctx.fillRect(14, y, VIEW_W - 28, itemH - 2);
        drawRectMIDP(ctx, 14, y, VIEW_W - 29, itemH - 3, '#ffe082');
      } else {
        ctx.fillStyle = '#251033';
        ctx.fillRect(14, y, VIEW_W - 28, itemH - 2);
        drawRectMIDP(ctx, 14, y, VIEW_W - 29, itemH - 3, '#6c3474');
      }
      f.drawString(ctx, items[i].label, VIEW_W >> 1, y + 4, HCENTER | TOP, isSel ? 4 : 2);
    }

    this._drawSoftkeys(ctx, this.i18n.t('skSelect'), this.i18n.t('skBack'));
  }

  _renderCharSelect(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawPanel(ctx, 8, 6, VIEW_W - 16, 20, '#3a124d', '#ff5da2');
    this._fLarge().drawString(ctx, this.i18n.t('chooseChar'), VIEW_W >> 1, 11, HCENTER | TOP, 4);

    const gender = appState.draftGender | 0;
    const arch = gender === 0 ? 3 : 2;
    const spr = this.world.getCharacterSprite(arch, 0);

    // Dual cards Lena / Ben
    for (let g = 0; g < 2; g++) {
      const cx = g === 0 ? 12 : 92;
      const sel = g === gender;
      this._drawPanel(ctx, cx, 32, 72, 108, sel ? '#3d1955' : '#210e2d', sel ? '#ffe082' : '#6c3474');
      const cardSpr = this.world.getCharacterSprite(g === 0 ? 3 : 2, 0);
      if (cardSpr) {
        const animId = sel ? 5 : 1;
        const afIdx = sel ? Math.floor(Date.now() / 180) % Math.max(1, cardSpr.getAFrameCount(animId)) : 0;
        cardSpr.drawAnimFrame(ctx, animId, afIdx, cx + 36, 114, 0);
      }
      this._fLarge().drawString(ctx, g === 0 ? 'LENA' : 'BEN', cx + 36, 124, HCENTER | TOP, sel ? 4 : 2);
    }

    this._drawPanel(ctx, 12, 146, VIEW_W - 24, 34, '#241335', '#2de2e6');
    const nameLabel = `${this.i18n.t('namePrompt')}: ${appState.draftName || (gender === 0 ? 'Lena' : 'Ben')}`;
    this._fSmall().drawString(ctx, nameLabel, VIEW_W >> 1, 152, HCENTER | TOP, 4);
    this._fSmall().drawString(ctx, this.i18n.t('charHint'), VIEW_W >> 1, 165, HCENTER | TOP, 2);

    this._drawSoftkeys(ctx, this.i18n.t('skStart'), this.i18n.t('skBack'));
    if (spr) this.world.getCharacterSprite(arch, 0);
  }

  _renderChapterSelect(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawPanel(ctx, 6, 6, VIEW_W - 12, 20, '#3a124d', '#ff5da2');
    this._fLarge().drawString(ctx, this.i18n.t('chapters'), VIEW_W >> 1, 11, HCENTER | TOP, 4);

    const sel = appState.chapterCursor | 0;
    const f = this._fSmall();
    for (let i = 0; i < CHAPTERS.length; i++) {
      const ch = CHAPTERS[i];
      const y = 32 + i * 24;
      const isSel = i === sel;
      this._drawPanel(ctx, 10, y, VIEW_W - 20, 21, isSel ? '#d81b60' : '#251133', isSel ? '#ffe082' : '#7b3e82');
      const title = this.world.str(ch.titleGid) || `Chapter ${i + 1}`;
      f.drawString(ctx, `${i + 1}. ${title}`, 16, y + 6, LEFT | TOP, isSel ? 4 : 2);
    }

    this._drawSoftkeys(ctx, this.i18n.t('skPlay'), this.i18n.t('skBack'));
  }

  _renderChapterIntro(ctx) {
    const ch = CHAPTERS[this.world.chapterIdx] || CHAPTERS[0];
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawPanel(ctx, 8, 12, VIEW_W - 16, 174, '#291138', '#ff5da2');
    const title = this.world.str(ch.titleGid);
    this._fLarge().drawString(ctx, title.toUpperCase(), VIEW_W >> 1, 22, HCENTER | TOP, 4);
    drawLineMIDP(ctx, 20, 36, VIEW_W - 20, 36, '#ff8ec7');

    const intro = this.world.str(ch.introGid);
    const lines = this._fSmall().wrapText(intro, VIEW_W - 32);
    for (let i = 0; i < lines.length && i < 10; i++) {
      this._fSmall().drawString(ctx, lines[i], VIEW_W >> 1, 48 + i * 11, HCENTER | TOP, 4);
    }
    if (this.blinkPhase === 0) {
      this._fLarge().drawString(ctx, this.i18n.t('press5'), VIEW_W >> 1, 170, HCENTER | TOP, 4);
    }
    this._drawSoftkeys(ctx, this.i18n.t('skStart'), '');
  }

  _renderGameplay(ctx, appState, alpha) {
    const vw = GAMEPLAY_VIEW_W;
    const vh = GAMEPLAY_VIEW_H;
    const worldH = GAMEPLAY_WORLD_H;
    const room = this.world.rooms.get(this.world.roomId);
    const ts = room ? this.world.tilesets.get(room.tilesetIdx) : null;
    const cam = this.world.getInterpolatedCamera(alpha);
    const pPos = this.world.getInterpolatedPlayer(alpha);

    ctx.fillStyle = '#0d0e15';
    ctx.fillRect(0, HUD_H, vw, worldH);

    // Clip campus viewport cleanly below 30px HUD bar (f.java:4044)
    ctx.save();
    ctx.beginPath();
    ctx.rect(0, HUD_H, vw, worldH);
    ctx.clip();

    if (room && ts) {
      const startTx = Math.max(0, Math.floor(cam.x / 12));
      const endTx = Math.min(room.w - 1, Math.floor((cam.x + vw) / 12) + 1);
      const startTy = Math.max(0, Math.floor(cam.y / 12));
      const endTy = Math.min(room.h - 1, Math.floor((cam.y + worldH) / 12) + 1);

      // 1. Base tile layer
      for (let ty = startTy; ty <= endTy; ty++) {
        for (let tx = startTx; tx <= endTx; tx++) {
          const idx = ty * room.w + tx;
          const tileId = room.tiles[idx];
          if (tileId === 255 || tileId >= ts.frames.length) continue;
          const flag = room.flags[idx] & 15;
          const ox = (flag & 1) !== 0 ? 12 : 0;
          const oy = (flag & 2) !== 0 ? 12 : 0;
          const sx = tx * 12 - cam.x + ox;
          const sy = HUD_H + ty * 12 - cam.y + oy;
          ts.drawFrame(ctx, tileId, sx, sy, flag, 0);
        }
      }

      // 2. Collectibles (steady crisp heart/star emblem; avoids /6[32] empty-frame flashing)
      for (const col of this.world.collectibles) {
        if (col.collected) continue;
        const sx = Math.round(col.x - cam.x);
        const sy = Math.round(HUD_H + col.y - cam.y);
        if (sx < -8 || sx > vw + 8 || sy < HUD_H - 8 || sy > vh) continue;
        ctx.fillStyle = '#ff6ec7';
        ctx.fillRect(sx - 3, sy - 2, 6, 4);
        ctx.fillRect(sx - 2, sy - 3, 4, 6);
        ctx.fillStyle = '#ffe082';
        ctx.fillRect(sx - 1, sy - 1, 2, 2);
      }

      // 3. Y-sorted drawables: props + NPCs + local player + remote multiplayer players
      const drawables = [];

      for (const pr of this.world.roomProps) {
        const spr = this.world.uiSprites.get(pr.spriteIdx);
        if (!spr) continue;
        drawables.push({
          sortY: pr.rawY + (pr.overdraw ? 10 : 0),
          draw: () => {
            const sx = pr.x - cam.x;
            const sy = HUD_H + pr.y - cam.y;
            if (sx < -48 || sx > vw + 48 || sy < HUD_H - 48 || sy > vh + 48) return;
            if (pr.animated && spr.anims.length > 0) {
              const aIdx = Math.min(pr.frameOrAnim, spr.anims.length - 1);
              const total = Math.max(1, spr.getAFrameCount(aIdx));
              // Filter to non-empty AFrames so missing frames never flash the screen
              const afBase = Math.floor(Date.now() / 300) % total;
              let picked = afBase;
              const a = spr.anims[aIdx];
              if (a && a.n > 0) {
                for (let step = 0; step < total; step++) {
                  const cand = (afBase + step) % total;
                  const af = spr.aframes[a.first + cand];
                  const fr = af ? spr.frames[af.frame] : null;
                  if (fr && fr.w > 0 && fr.h > 0) {
                    picked = cand;
                    break;
                  }
                }
              }
              spr.drawAnimFrame(ctx, aIdx, picked, sx, sy, 0, 0);
            } else if (pr.frameOrAnim < spr.frames.length) {
              spr.drawFrame(ctx, pr.frameOrAnim, sx, sy, 0, 0);
            }
          },
        });
      }

      for (const npc of this.world.npcs) {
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
            // Overhead cue only when player approaches within conversation range
            const dist = Math.hypot(pos.x - pPos.x, pos.y - pPos.y);
            if (dist < 48) {
              const near = dist < 34;
              const tag = npc.flirted ? '♥' : '!';
              ctx.fillStyle = near ? '#e91e63' : '#1b2640';
              ctx.fillRect(sx - 5, sy - 58, 10, 10);
              drawRectMIDP(ctx, sx - 5, sy - 58, 9, 9, '#ffe082');
              this._fSmall().drawString(ctx, tag, sx, sy - 56, HCENTER | TOP, 4);
            }
          },
        });
      }

      // Remote players in Campus Free Roam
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
              this._fSmall().drawString(ctx, peer.name || 'Peer', sx, sy - 56, HCENTER | TOP, 2);
              if (peer.emote && peer.emoteUntil > Date.now()) {
                this._drawPanel(ctx, sx - 26, sy - 71, 52, 12, '#ffffff', '#e91e63');
                this._fSmall().drawString(ctx, peer.emote, sx, sy - 69, HCENTER | TOP, 1);
              }
            },
          });
        }
      }

      // Local player (exact J2ME direction mapping: 0=up, 1=down/front, 2=left, 3=right)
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
            this._fSmall().drawString(ctx, this.world.playerName, sx, sy - 56, HCENTER | TOP, 4);
            if (appState.mpState.localEmote && appState.mpState.localEmoteUntil > Date.now()) {
              this._drawPanel(ctx, sx - 26, sy - 71, 52, 12, '#fff59d', '#e91e63');
              this._fSmall().drawString(ctx, appState.mpState.localEmote, sx, sy - 69, HCENTER | TOP, 1);
            }
          }
        },
      });

      drawables.sort((a, b) => a.sortY - b.sortY);
      for (const d of drawables) d.draw();

      // 4. Overdraw tiles (&8 flag per f.java:7802)
      for (let ty = startTy; ty <= endTy; ty++) {
        for (let tx = startTx; tx <= endTx; tx++) {
          const idx = ty * room.w + tx;
          if ((room.colMap[idx] & 8) === 0) continue;
          const tileId = room.tiles[idx];
          if (tileId === 255 || tileId >= ts.frames.length) continue;
          const flag = room.flags[idx] & 15;
          const ox = (flag & 1) !== 0 ? 12 : 0;
          const oy = (flag & 2) !== 0 ? 12 : 0;
          ts.drawFrame(ctx, tileId, tx * 12 - cam.x + ox, HUD_H + ty * 12 - cam.y + oy, flag, 0);
        }
      }
    }

    // Proximity interact hint or Toast
    const nearNpc = this.world.findNearbyNpc(34);
    if (this.world.toast.timerMs > 0) {
      this._drawPanel(ctx, 14, HUD_H + 6, vw - 28, 16, '#1c0f28', '#ffe082');
      this._fSmall().drawString(ctx, this.world.toast.text, vw >> 1, HUD_H + 10, HCENTER | TOP, 4);
    } else if (nearNpc) {
      const hint = `${nearNpc.name}: ${this.i18n.t('talkPrompt')}`;
      this._drawPanel(ctx, 10, vh - 32, vw - 20, 15, '#251034', '#ff8ec7');
      this._fSmall().drawString(ctx, hint, vw >> 1, vh - 29, HCENTER | TOP, 4);
    }

    ctx.restore();

    const roomLabel = this.i18n.lang === 'vi'
      ? (ROOM_NAMES[this.world.roomId]?.vi || `Phòng ${this.world.roomId}`)
      : (ROOM_NAMES[this.world.roomId]?.en || `Room ${this.world.roomId}`);
    const sub = appState.mpState?.mode === 'roam'
      ? `${this.i18n.t('mpRoom')}: ${appState.mpState.roomCode}`
      : `${this.world.str(CHAPTERS[this.world.chapterIdx]?.titleGid)}`;
    this._drawHudBar(ctx, roomLabel, sub);

    this._drawSoftkeys(ctx, this.i18n.t('skMap'), this.i18n.t('skMenu'));
  }

  _renderFlirt(ctx, appState) {
    const st = this.world.activeDiaState;
    if (!st) return;
    ctx.fillStyle = '#1b0d29';
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);

    // Top bar: Speaker + Attraction Progress Meter (d.aa / d.ad)
    const speakerName = st.speakerId > 90
      ? this.world.playerName
      : (this.world.str(563 + st.speakerId) || this.world.activeNpc?.name || 'Classmate');
    this._drawHudBar(ctx, speakerName, `${this.i18n.t('attraction')}: ${st.attraction}/${st.threshold}`);

    // Stage portrait area (y=30..96)
    this._drawPanel(ctx, 6, 33, VIEW_W - 12, 62, '#2d1542', '#ff6ec7');
    const npcArch = this.world.activeNpc?.archetype || (this.world.gender === 0 ? 2 : 3);
    const npcSpr = this.world.getCharacterSprite(npcArch, this.world.activeNpc?.variant || 0);
    if (npcSpr) {
      npcSpr.drawAnimFrame(ctx, st.mood ? 24 : 1, 0, 34, 92, 0);
    }
    const playerSpr = this.world.getCharacterSprite(this.world.player.archetype, 0);
    if (playerSpr) {
      playerSpr.drawAnimFrame(ctx, 1, 0, VIEW_W - 34, 92, 0);
    }

    // Topic + Feedback badge
    if (st.topic) {
      const topicLines = this._fSmall().wrapText(st.topic, 86);
      for (let i = 0; i < Math.min(3, topicLines.length); i++) {
        this._fSmall().drawString(ctx, topicLines[i], VIEW_W >> 1, 40 + i * 10, HCENTER | TOP, 2);
      }
    }
    if (this.world.flirtStats.timerMs > 0 && this.world.flirtStats.lastQuality) {
      const q = this.world.flirtStats.lastQuality;
      const lbl = q === 'best' ? `${this.i18n.t('best')} +${this.world.flirtStats.lastDelta}`
        : q === 'good' ? `${this.i18n.t('good')} +${this.world.flirtStats.lastDelta}`
        : `${this.i18n.t('bad')} ${this.world.flirtStats.lastDelta}`;
      this._drawPanel(ctx, 50, 74, 76, 15, q === 'bad' ? '#581224' : '#184234', '#ffe082');
      this._fSmall().drawString(ctx, lbl, VIEW_W >> 1, 77, HCENTER | TOP, 4);
    }

    // Dialogue / Choices box (y=98..194)
    if (st.choices.length > 0) {
      const sel = appState.choiceCursor | 0;
      let y = 100;
      for (let i = 0; i < st.choices.length; i++) {
        const ch = st.choices[i];
        const lines = this._fSmall().wrapText(ch.text, VIEW_W - 28);
        const h = Math.min(3, Math.max(1, lines.length)) * 9 + 6;
        const isSel = i === sel;
        this._drawPanel(ctx, 6, y, VIEW_W - 12, h, isSel ? '#c2185b' : '#1d2742', isSel ? '#ffe082' : '#536895');
        for (let l = 0; l < Math.min(3, lines.length); l++) {
          this._fSmall().drawString(ctx, lines[l], 12, y + 3 + l * 9, LEFT | TOP, isSel ? 4 : 2);
        }
        y += h + 3;
      }
    } else {
      this._drawPanel(ctx, 6, 100, VIEW_W - 12, 88, '#1b2640', '#86d1ff');
      const lines = this._fSmall().wrapText(st.text || '...', VIEW_W - 26);
      for (let i = 0; i < Math.min(7, lines.length); i++) {
        this._fSmall().drawString(ctx, lines[i], 13, 108 + i * 10, LEFT | TOP, 4);
      }
      if (this.blinkPhase === 0) {
        this._fSmall().drawString(ctx, this.i18n.t('press5'), VIEW_W - 14, 176, RIGHT | TOP, 2);
      }
    }

    this._drawSoftkeys(ctx, this.i18n.t('skNext'), this.i18n.t('skBack'));
  }

  _renderFlirtResult(ctx) {
    const st = this.world.activeDiaState;
    const won = st?.won;
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawPanel(ctx, 10, 22, VIEW_W - 20, 152, '#2a123b', won ? '#ffe082' : '#ff5252');
    const hdr = won ? this.i18n.t('flirtWin') : this.i18n.t('flirtLose');
    this._fLarge().drawString(ctx, hdr, VIEW_W >> 1, 32, HCENTER | TOP, won ? 4 : 3);
    drawLineMIDP(ctx, 20, 48, VIEW_W - 20, 48, '#ff8ec7');

    const fs = this.world.flirtStats;
    const f = this._fSmall();
    f.drawString(ctx, `${this.world.str(1712)} ${fs.best}`, 22, 62, LEFT | TOP, 4);
    f.drawString(ctx, `${this.world.str(1713)} ${fs.good}`, 22, 76, LEFT | TOP, 2);
    f.drawString(ctx, `${this.world.str(1714)} ${fs.bad}`, 22, 90, LEFT | TOP, 3);
    f.drawString(ctx, `${this.i18n.t('attraction')}: ${st?.attraction ?? 0}/${st?.threshold ?? 50}`, 22, 112, LEFT | TOP, 2);

    const npcSpr = this.world.getCharacterSprite(this.world.activeNpc?.archetype || 2, 0);
    if (npcSpr) npcSpr.drawAnimFrame(ctx, won ? 36 : 24, 0, VIEW_W - 36, 156, 0);

    if (this.blinkPhase === 0) {
      this._fLarge().drawString(ctx, this.i18n.t('press5'), VIEW_W >> 1, 156, HCENTER | TOP, 4);
    }
    this._drawSoftkeys(ctx, this.i18n.t('skNext'), '');
  }

  _renderLevelUp(ctx) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawPanel(ctx, 10, 20, VIEW_W - 20, 158, '#38164f', '#ffe082');
    this._fLarge().drawString(ctx, this.world.str(170), VIEW_W >> 1, 30, HCENTER | TOP, 4);
    const playerSpr = this.world.getCharacterSprite(this.world.player.archetype, 0);
    if (playerSpr) playerSpr.drawAnimFrame(ctx, 40, 0, VIEW_W >> 1, 120, 0);
    this._fSmall().drawString(ctx, `${this.world.str(169)} ${this.world.level + 1}`, VIEW_W >> 1, 134, HCENTER | TOP, 4);
    this._fLarge().drawString(ctx, this.world.getLevelTitle(), VIEW_W >> 1, 148, HCENTER | TOP, 2);
    this._drawSoftkeys(ctx, this.i18n.t('skNext'), '');
  }

  _renderYearbook(ctx, appState) {
    const idx = ((appState.yearbookIdx | 0) % YEARBOOK_COUNT + YEARBOOK_COUNT) % YEARBOOK_COUNT;
    const prof = this.world.getYearbookProfile(idx);
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawHudBar(ctx, this.i18n.t('yearbook'), `${idx + 1}/${YEARBOOK_COUNT} - ${prof.name}`);

    this._drawPanel(ctx, 8, 34, VIEW_W - 16, 156, '#271236', '#ff8ec7');
    const f = this._fSmall();
    f.drawString(ctx, `${this.world.str(1122)}: ${prof.nickname}`, 14, 40, LEFT | TOP, 4);

    const arch = 2 + (idx % 5);
    const spr = this.world.getCharacterSprite(arch, idx % 10);
    if (spr) spr.drawAnimFrame(ctx, 1, 0, VIEW_W - 26, 98, 0);

    const roleLines = f.wrapText(`${this.world.str(1123)}: ${prof.role}`, VIEW_W - 60);
    let y = 52;
    for (let i = 0; i < Math.min(2, roleLines.length); i++) {
      f.drawString(ctx, roleLines[i], 14, y, LEFT | TOP, 2);
      y += 10;
    }

    const scoopLines = f.wrapText(`${this.world.str(1124)}: ${prof.scoop}`, VIEW_W - 60);
    y = Math.max(y + 2, 72);
    for (let i = 0; i < Math.min(4, scoopLines.length); i++) {
      f.drawString(ctx, scoopLines[i], 14, y, LEFT | TOP, 4);
      y += 10;
    }
    const loveLines = f.wrapText(`${this.world.str(1125)}: ${prof.loves}`, VIEW_W - 28);
    y = Math.max(y + 4, 114);
    for (let i = 0; i < Math.min(3, loveLines.length); i++) {
      f.drawString(ctx, loveLines[i], 14, y, LEFT | TOP, 2);
      y += 10;
    }
    const quoteLines = f.wrapText(prof.quote, VIEW_W - 28);
    for (let i = 0; i < Math.min(3, quoteLines.length); i++) {
      f.drawString(ctx, quoteLines[i], 14, 154 + i * 10, LEFT | TOP, 4);
    }

    this._drawSoftkeys(ctx, '4 / 6', this.i18n.t('skBack'));
  }

  _renderPausePhone(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawHudBar(ctx, this.i18n.t('phoneMenu'), this.world.getLevelTitle());

    const tab = appState.pauseTab | 0; // 0=Objectives, 1=Inventory, 2=Yearbook/Friends, 3=Return Menu
    const tabs = [
      this.i18n.t('tabObjectives'),
      this.i18n.t('tabInventory'),
      this.i18n.t('yearbook'),
      this.i18n.t('tabMenu'),
    ];
    const f = this._fSmall();

    for (let i = 0; i < tabs.length; i++) {
      const x = 6 + i * 41;
      const sel = i === tab;
      this._drawPanel(ctx, x, 34, 40, 14, sel ? '#e91e63' : '#251034', sel ? '#ffe082' : '#7b3e82');
      f.drawString(ctx, tabs[i].slice(0, 6), x + 20, 37, HCENTER | TOP, 4);
    }

    this._drawPanel(ctx, 6, 52, VIEW_W - 12, 138, '#200f2e', '#ff8ec7');
    if (tab === 0) {
      let y = 60;
      for (const ob of this.world.objectives) {
        const mark = ob.done ? '[v]' : '[ ]';
        const lines = f.wrapText(`${mark} ${ob.label}`, VIEW_W - 26);
        for (const l of lines) {
          if (y < 180) f.drawString(ctx, l, 12, y, LEFT | TOP, ob.done ? 2 : 4);
          y += 10;
        }
      }
    } else if (tab === 1) {
      if (this.world.inventory.length === 0) {
        f.drawString(ctx, this.i18n.t('emptyInv'), VIEW_W >> 1, 108, HCENTER | TOP, 2);
      } else {
        for (let i = 0; i < Math.min(8, this.world.inventory.length); i++) {
          f.drawString(ctx, `- ${this.world.inventory[i]}`, 14, 62 + i * 12, LEFT | TOP, 4);
        }
      }
    } else if (tab === 2) {
      f.drawString(ctx, this.i18n.t('openYearbookHint'), VIEW_W >> 1, 100, HCENTER | TOP, 4);
      f.drawString(ctx, this.i18n.t('press5'), VIEW_W >> 1, 118, HCENTER | TOP, 2);
    } else {
      f.drawString(ctx, this.i18n.t('returnMenuHint'), VIEW_W >> 1, 100, HCENTER | TOP, 4);
      f.drawString(ctx, this.i18n.t('press5'), VIEW_W >> 1, 118, HCENTER | TOP, 2);
    }

    this._drawSoftkeys(ctx, this.i18n.t('skSelect'), this.i18n.t('skResume'));
  }

  _renderMinimap(ctx) {
    ctx.fillStyle = '#0e0c18';
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const rName = this.i18n.lang === 'vi'
      ? ROOM_NAMES[this.world.roomId]?.vi
      : ROOM_NAMES[this.world.roomId]?.en;
    this._drawHudBar(ctx, this.i18n.t('minimapTitle'), rName);

    const room = this.world.rooms.get(this.world.roomId);
    const colors = this.world.getMinimapColors(this.world.roomId);
    this._drawPanel(ctx, 8, 34, VIEW_W - 16, 156, '#141222', '#2de2e6');

    if (room && colors) {
      const cell = Math.max(2, Math.min(3, Math.floor(150 / Math.max(room.w, room.h))));
      const mapW = room.w * cell;
      const mapH = room.h * cell;
      const ox = (VIEW_W - mapW) >> 1;
      const oy = 38 + ((148 - mapH) >> 1);

      for (let ty = 0; ty < room.h; ty++) {
        for (let tx = 0; tx < room.w; tx++) {
          ctx.fillStyle = colors[ty * room.w + tx];
          ctx.fillRect(ox + tx * cell, oy + ty * cell, cell, cell);
        }
      }

      // NPCs (pink dots)
      ctx.fillStyle = '#ff6ec7';
      for (const npc of this.world.npcs) {
        const nx = ox + Math.floor(npc.x / 12) * cell;
        const ny = oy + Math.floor(npc.y / 12) * cell;
        ctx.fillRect(nx - 1, ny - 1, 3, 3);
      }

      // Portals (cyan squares)
      ctx.fillStyle = '#2de2e6';
      for (const pt of this.world.activePortals) {
        const px = ox + Math.floor(pt.x / 12) * cell;
        const py = oy + Math.floor(pt.y / 12) * cell;
        ctx.fillRect(px - 1, py - 1, 3, 3);
      }

      // Player (steady gold dot)
      ctx.fillStyle = '#ffe082';
      const px = ox + Math.floor(this.world.player.x / 12) * cell;
      const py = oy + Math.floor(this.world.player.y / 12) * cell;
      ctx.fillRect(px - 2, py - 2, 4, 4);
    }

    this._drawSoftkeys(ctx, '', this.i18n.t('skClose'));
  }

  _renderConversations(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const genderTag = this.world.gender === 0 ? 'LENA' : 'BEN';
    this._drawHudBar(ctx, this.i18n.t('convReplay'), `[7] ${genderTag}`);

    const sel = appState.convCursor | 0;
    const perPage = 6;
    const pageStart = Math.floor(sel / perPage) * perPage;
    const f = this._fSmall();

    for (let i = 0; i < perPage; i++) {
      const idx = pageStart + i;
      if (idx >= CONVERSATION_LIST.length) break;
      const item = CONVERSATION_LIST[idx];
      const y = 36 + i * 25;
      const isSel = idx === sel;
      this._drawPanel(ctx, 8, y, VIEW_W - 16, 22, isSel ? '#d81b60' : '#241134', isSel ? '#ffe082' : '#6c3474');
      const title = this.i18n.lang === 'vi' ? item.titleVi : item.titleEn;
      const done = this.world.completedDia.has(item.diaId) ? '♥ ' : '';
      f.drawString(ctx, `${done}${idx + 1}. ${title}`, 14, y + 6, LEFT | TOP, isSel ? 4 : 2);
    }

    this._drawSoftkeys(ctx, this.i18n.t('skPlay'), this.i18n.t('skBack'));
  }

  _renderOptions(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawPanel(ctx, 6, 6, VIEW_W - 12, 20, '#3a124d', '#ff5da2');
    this._fLarge().drawString(ctx, this.i18n.t('options'), VIEW_W >> 1, 11, HCENTER | TOP, 4);

    const rows = appState.optionRows || [];
    const sel = appState.optionCursor | 0;
    const f = this._fSmall();

    for (let i = 0; i < rows.length; i++) {
      const y = 40 + i * 28;
      const isSel = i === sel;
      this._drawPanel(ctx, 10, y, VIEW_W - 20, 23, isSel ? '#d81b60' : '#241134', isSel ? '#ffe082' : '#6c3474');
      f.drawString(ctx, rows[i].label, 16, y + 7, LEFT | TOP, 4);
      f.drawString(ctx, rows[i].value, VIEW_W - 16, y + 7, RIGHT | TOP, 2);
    }

    this._drawSoftkeys(ctx, this.i18n.t('skSelect'), this.i18n.t('skBack'));
  }

  _renderHelp(ctx, appState) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    const page = ((appState.helpPage | 0) % 5 + 5) % 5;
    this._drawHudBar(ctx, this.i18n.t('help'), `${page + 1}/5`);

    this._drawPanel(ctx, 8, 36, VIEW_W - 16, 152, '#241134', '#ff8ec7');
    const txt = this.i18n.lang === 'vi' ? this.i18n.helpPageVi(page) : this.world.str(913 + page);
    const lines = this._fSmall().wrapText(txt, VIEW_W - 30);
    for (let i = 0; i < lines.length && i < 11; i++) {
      this._fSmall().drawString(ctx, lines[i], 15, 48 + i * 11, LEFT | TOP, 4);
    }

    this._drawSoftkeys(ctx, '4 / 6', this.i18n.t('skBack'));
  }

  _renderAbout(ctx) {
    ctx.fillStyle = PAL.bgDark;
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawHudBar(ctx, this.i18n.t('about'), 'v1.1.5 J2ME 1:1');
    this._drawPanel(ctx, 8, 36, VIEW_W - 16, 152, '#241134', '#ff8ec7');
    const f = this._fSmall();
    f.drawString(ctx, 'HIGH SCHOOL HOOK UPS', VIEW_W >> 1, 52, HCENTER | TOP, 4);
    f.drawString(ctx, 'Gameloft 2010 (176x208)', VIEW_W >> 1, 68, HCENTER | TOP, 2);
    const lines = f.wrapText(this.i18n.t('aboutBody'), VIEW_W - 32);
    for (let i = 0; i < lines.length && i < 8; i++) {
      f.drawString(ctx, lines[i], VIEW_W >> 1, 90 + i * 11, HCENTER | TOP, 2);
    }
    this._drawSoftkeys(ctx, '', this.i18n.t('skBack'));
  }

  _renderMpFlirt(ctx, appState) {
    const mp = appState.mpState;
    if (!mp) return;
    ctx.fillStyle = '#190b26';
    ctx.fillRect(0, 0, VIEW_W, VIEW_H);
    this._drawHudBar(
      ctx,
      `${this.i18n.t('flirtShowdown')} R${(mp.roundIdx | 0) + 1}/${mp.totalRounds || 5}`,
      mp.finished ? this.i18n.t('matchOver') : `${this.i18n.t('timeLeft')}: ${Math.max(0, Math.ceil((mp.roundTimeMs || 0) / 1000))}s`,
    );

    const f = this._fSmall();
    // Score strip
    let px = 6;
    for (const p of (mp.players || [])) {
      const w = Math.floor((VIEW_W - 12) / Math.max(1, mp.players.length)) - 2;
      const isMe = p.id === mp.localId;
      this._drawPanel(ctx, px, 33, w, 20, isMe ? '#4a1760' : '#251034', isMe ? '#ffe082' : '#6c3474');
      f.drawString(ctx, `${(p.name || 'P').slice(0, 6)}:${p.score || 0}`, px + (w >> 1), 38, HCENTER | TOP, isMe ? 4 : 2);
      px += w + 2;
    }

    if (mp.finished) {
      this._drawPanel(ctx, 10, 60, VIEW_W - 20, 128, '#2b123e', '#ffe082');
      this._fLarge().drawString(ctx, mp.winnerText || 'GG!', VIEW_W >> 1, 70, HCENTER | TOP, 4);
      const sorted = [...(mp.players || [])].sort((a, b) => (b.score || 0) - (a.score || 0));
      for (let i = 0; i < sorted.length; i++) {
        f.drawString(ctx, `#${i + 1} ${sorted[i].name} - ${sorted[i].score} pts`, 20, 96 + i * 14, LEFT | TOP, i === 0 ? 4 : 2);
      }
      this._drawSoftkeys(ctx, this.i18n.t('skLobby'), this.i18n.t('skBack'));
      return;
    }

    // Topic prompt box
    this._drawPanel(ctx, 6, 56, VIEW_W - 12, 42, '#1e2742', '#2de2e6');
    const qLines = f.wrapText(mp.promptText || '...', VIEW_W - 24);
    for (let i = 0; i < Math.min(3, qLines.length); i++) {
      f.drawString(ctx, qLines[i], 12, 62 + i * 10, LEFT | TOP, 4);
    }

    // Choice cards
    const choices = mp.choices || [];
    const sel = appState.mpChoiceCursor | 0;
    let y = 102;
    for (let i = 0; i < choices.length; i++) {
      const c = choices[i];
      const lines = f.wrapText(c.text, VIEW_W - 26);
      const h = Math.min(3, Math.max(1, lines.length)) * 9 + 5;
      const isSel = i === sel;
      const picked = mp.localPickedIdx === i;
      this._drawPanel(ctx, 6, y, VIEW_W - 12, h, picked ? '#1b5e20' : isSel ? '#d81b60' : '#251034', isSel ? '#ffe082' : '#7b3e82');
      for (let l = 0; l < Math.min(3, lines.length); l++) {
        f.drawString(ctx, lines[l], 12, y + 3 + l * 9, LEFT | TOP, 4);
      }
      y += h + 3;
    }

    this._drawSoftkeys(ctx, this.i18n.t('skPick'), this.i18n.t('skLobby'));
  }
}
