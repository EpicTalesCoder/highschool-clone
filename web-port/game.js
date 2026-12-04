// Main game controller for High School Hook Ups (J2ME 66ms tick + 60fps lerp + 2-4P Multiplayer)
import { VIEW_W, VIEW_H } from './midp-graphics.js';
import { loadAllPacks } from './pack-loader.js';
import { loadOriginalFonts } from './font-original.js';
import { HighschoolAudioEngine } from './highschool-audio.js';
import { WorldEngine, CHAPTERS, CONVERSATION_LIST, YEARBOOK_COUNT } from './world-engine.js';
import { OriginalRenderer } from './render-original.js';
import { I18nStore, loadSaveData, saveGameData, clearSaveData } from './storage-i18n.js';
import {
  MultiplayerClient, MP_AVATARS,
  parseMpUrlParam, buildInviteUrl, normalizeRoomCode, startHostBlobWorker,
} from './multiplayer.js';
import { DialogueVM } from './dialogue-vm.js';

const TICK_MS = 66; // g.java:14 fixed 66ms logic tick

export class HighschoolApp {
  constructor() {
    this.canvas = null;
    this.world = new WorldEngine();
    this.fonts = null;
    this.audio = new HighschoolAudioEngine();
    this.i18n = new I18nStore('en');
    this.renderer = null;
    this.save = loadSaveData();
    this.i18n.setLang(this.save.lang || 'en');
    this.audio.setEnabled(this.save.soundOn !== false);

    // UI state
    this.state = {
      screen: 'splash', // splash | title | main_menu | char_select | chapter_select | chapter_intro | gameplay | flirt | flirt_result | level_up | yearbook | pause | minimap | conversations | options | help | about | mp_flirt
      prevScreen: 'main_menu',
      splashTimerMs: 1200,
      menuIdx: 0,
      menuItems: [],
      draftGender: this.save.gender || 0,
      draftName: this.save.playerName || 'Lena',
      chapterCursor: this.save.chapterIdx || 0,
      choiceCursor: 0,
      yearbookIdx: 0,
      pauseTab: 0,
      convCursor: 0,
      convReplayMode: false,
      optionCursor: 0,
      optionRows: [],
      helpPage: 0,
      mpChoiceCursor: 0,
      mpState: null,
    };

    // Input state
    this.heldDirs = new Set();
    this.lastFrameTime = 0;
    this.accumulator = 0;
    this.rafId = 0;
    this.dirty = true;
    this.mpLobbyOpen = false;
    this.chatLog = [];

    // Multiplayer
    this.mp = new MultiplayerClient({
      onRoomUpdate: () => this._renderLobbyDom(),
      onGameState: (view) => this._applyMpSnapshot(view),
      onAction: (ev) => this._handleHostAction(ev),
      onChatMessage: (msg) => this._handleMpChat(msg),
      onTransportChange: () => this._renderLobbyDom(),
      onError: (err) => this._setLobbyStatus(err),
      onPlayerLeft: ({ name }) => this._setLobbyStatus(`${name} left`),
      onRoomClosed: () => {
        this.stopMpMatch();
        this._setLobbyStatus('Room closed');
        this._renderLobbyDom();
      },
    });
    this.hostMatch = null;
    this.stopWorkerFn = null;
    this.roamSyncTimer = 0;
  }

  async mount(canvasEl) {
    this.canvas = canvasEl;
    this.canvas.width = VIEW_W;
    this.canvas.height = VIEW_H;

    const rawPacks = await loadAllPacks('./assets/packs');
    this.fonts = loadOriginalFonts(rawPacks['2']);
    this.audio.loadFromPack(rawPacks['4']);
    this.world.initFromRawPacks(rawPacks);
    this.world.gender = this.save.gender || 0;
    this.world.playerName = this.save.playerName || 'Lena';
    this.world.level = this.save.level || 0;
    this.world.xp = this.save.xp || 0;
    this.world.popularity = this.save.popularity || 20;
    this.world.completedDia = new Set(this.save.completedDia || []);

    this.renderer = new OriginalRenderer(this.canvas, this.world, this.fonts, this.i18n);
    this._rebuildMenus();
    this._bindDomControls();
    this._bindKeyboard();
    this._bindCanvasPointer();

    // Auto-join from ?mp=HSxxxx URL param
    const urlRoom = parseMpUrlParam();
    if (urlRoom) {
      this.state.screen = 'main_menu';
      this.openMpLobby(true);
      const joinInput = document.getElementById('mp-join-code');
      if (joinInput) joinInput.value = urlRoom;
      this.mp.joinRoom(urlRoom, this.world.playerName || 'Guest', this.world.gender === 0 ? 0 : 1);
      this._renderLobbyDom();
    }

    this._syncToolbarText();
    this._startLoop();
  }

  _persistSave() {
    saveGameData({
      hasSave: true,
      gender: this.world.gender,
      playerName: this.world.playerName,
      chapterIdx: this.world.chapterIdx,
      roomId: this.world.roomId,
      level: this.world.level,
      xp: this.world.xp,
      popularity: this.world.popularity,
      completedDia: Array.from(this.world.completedDia),
      soundOn: this.audio.enabled,
      lang: this.i18n.lang,
    });
    this.save = loadSaveData();
  }

  _rebuildMenus() {
    const items = [];
    if (this.save.hasSave) {
      items.push({ id: 'continue', label: this.i18n.t('menuContinue') });
    }
    items.push(
      { id: 'new_game', label: this.i18n.t('menuNewGame') },
      { id: 'mp', label: this.i18n.t('menuMultiplayer') },
      { id: 'chapters', label: this.i18n.t('menuChapters') },
      { id: 'yearbook', label: this.i18n.t('menuYearbook') },
      { id: 'conversations', label: this.i18n.t('menuConversations') },
      { id: 'options', label: this.i18n.t('menuOptions') },
      { id: 'help', label: this.i18n.t('menuHelp') },
      { id: 'about', label: this.i18n.t('menuAbout') },
    );
    this.state.menuItems = items;
    if (this.state.menuIdx >= items.length) this.state.menuIdx = 0;

    this.state.optionRows = [
      { id: 'sound', label: this.i18n.t('optSound'), value: this.audio.enabled ? this.i18n.t('on') : this.i18n.t('off') },
      { id: 'lang', label: this.i18n.t('optLang'), value: this.i18n.t('langName') },
      { id: 'reset', label: this.i18n.t('optReset'), value: '---' },
    ];
  }

  toggleLanguage(nextLang = null) {
    if (nextLang) this.i18n.setLang(nextLang);
    else this.i18n.toggleLang();
    this._rebuildMenus();
    this._persistSave();
    this._syncToolbarText();
    this._renderLobbyDom();
    this.markDirty();
  }

  toggleSound(next = null) {
    const enabled = next === null ? !this.audio.enabled : !!next;
    this.audio.setEnabled(enabled);
    this._rebuildMenus();
    this._persistSave();
    this._syncToolbarText();
    this.markDirty();
  }

  setScreen(screen) {
    this.state.prevScreen = this.state.screen;
    this.state.screen = screen;
    if (screen === 'main_menu' || screen === 'title') {
      this.audio.play(0, true);
    } else if (screen === 'gameplay') {
      this.audio.play(1, true);
    } else if (screen === 'flirt' || screen === 'mp_flirt') {
      this.audio.play(2, true);
    }
    this._rebuildMenus();
    this.markDirty();
  }

  markDirty() {
    this.dirty = true;
  }

  _startLoop() {
    this.lastFrameTime = performance.now();
    const frame = (now) => {
      const dt = Math.min(250, Math.max(0, now - this.lastFrameTime));
      this.lastFrameTime = now;
      this.accumulator += dt;

      let steps = 0;
      while (this.accumulator >= TICK_MS && steps < 6) {
        this._tick(TICK_MS);
        this.accumulator -= TICK_MS;
        steps++;
      }

      const alpha = this.accumulator / TICK_MS;
      this.renderer.render(this.state, alpha);
      this.dirty = false;
      this.rafId = requestAnimationFrame(frame);
    };
    this.rafId = requestAnimationFrame(frame);
  }

  _tick(dtMs) {
    if (this.state.screen === 'splash') {
      this.state.splashTimerMs -= dtMs;
      if (this.state.splashTimerMs <= 0) {
        this.state.screen = 'title';
      }
      return;
    }

    if (this.state.screen === 'gameplay') {
      let dx = 0;
      let dy = 0;
      if (this.heldDirs.has('left')) dx -= 1;
      if (this.heldDirs.has('right')) dx += 1;
      if (this.heldDirs.has('up')) dy -= 1;
      if (this.heldDirs.has('down')) dy += 1;
      const res = this.world.stepWorldTick(dx, dy);
      if (res.warped) this.audio.play(14, false);

      if (this.state.mpState && this.state.mpState.mode === 'roam') {
        this.roamSyncTimer += dtMs;
        if (this.roamSyncTimer >= 130) {
          this.roamSyncTimer = 0;
          this.mp.sendMatchAction({
            type: 'roam_pos',
            roomId: this.world.roomId,
            x: this.world.player.x,
            y: this.world.player.y,
            dir: this.world.player.dir,
            walking: this.world.player.walking,
            score: this.world.popularity,
          });
        }
      }
    } else if (this.state.screen === 'flirt') {
      if (this.world.flirtStats.timerMs > 0) {
        this.world.flirtStats.timerMs = Math.max(0, this.world.flirtStats.timerMs - dtMs);
      }
    }
  }

  /** Unified J2ME key action dispatcher (press code: up/down/left/right/fire/lsk/rsk/num1..num9/star/pound) */
  handleKeyAction(action) {
    this.audio.unlock();
    this.markDirty();
    const s = this.state;

    if (action === 'star') {
      this.toggleSound();
      return;
    }

    switch (s.screen) {
      case 'splash':
        s.screen = 'title';
        return;

      case 'title':
        if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this.audio.play(9, false);
          this.setScreen('main_menu');
        }
        return;

      case 'main_menu':
        if (action === 'up') s.menuIdx = (s.menuIdx - 1 + s.menuItems.length) % s.menuItems.length;
        else if (action === 'down') s.menuIdx = (s.menuIdx + 1) % s.menuItems.length;
        else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          const item = s.menuItems[s.menuIdx];
          if (!item) return;
          this.audio.play(9, false);
          if (item.id === 'continue') {
            this.world.startChapter(this.save.chapterIdx || 0, {
              gender: this.save.gender || 0,
              playerName: this.save.playerName || 'Lena',
            });
            if (this.save.roomId) this.world.enterRoom(this.save.roomId);
            this.setScreen('gameplay');
          } else if (item.id === 'new_game') {
            s.draftGender = this.world.gender;
            s.draftName = this.world.playerName;
            this.setScreen('char_select');
          } else if (item.id === 'mp') {
            this.openMpLobby(true);
          } else if (item.id === 'chapters') {
            this.setScreen('chapter_select');
          } else if (item.id === 'yearbook') {
            this.setScreen('yearbook');
          } else if (item.id === 'conversations') {
            this.setScreen('conversations');
          } else if (item.id === 'options') {
            this.setScreen('options');
          } else if (item.id === 'help') {
            this.setScreen('help');
          } else if (item.id === 'about') {
            this.setScreen('about');
          }
        } else if (action === 'rsk') {
          this.setScreen('title');
        }
        return;

      case 'char_select':
        if (action === 'left' || action === 'right') {
          s.draftGender = s.draftGender === 0 ? 1 : 0;
          s.draftName = s.draftGender === 0 ? 'Lena' : 'Ben';
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this.audio.play(11, false);
          this.world.gender = s.draftGender;
          this.world.playerName = s.draftName;
          this.world.chapterIdx = 0;
          this.setScreen('chapter_intro');
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;

      case 'chapter_select':
        if (action === 'up') s.chapterCursor = (s.chapterCursor - 1 + CHAPTERS.length) % CHAPTERS.length;
        else if (action === 'down') s.chapterCursor = (s.chapterCursor + 1) % CHAPTERS.length;
        else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this.world.chapterIdx = s.chapterCursor;
          this.setScreen('chapter_intro');
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;

      case 'chapter_intro':
        if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this.world.startChapter(this.world.chapterIdx, {
            gender: this.world.gender,
            playerName: this.world.playerName,
          });
          this._persistSave();
          this.setScreen('gameplay');
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;

      case 'gameplay':
        if (action === 'fire' || action === 'num5') {
          const npc = this.world.findNearbyNpc(38) || this.world.npcs[0];
          if (npc && this.world.startDiaEncounter(npc.diaId, npc)) {
            this.audio.play(9, false);
            s.choiceCursor = 0;
            s.convReplayMode = false;
            this.setScreen('flirt');
          }
        } else if (action === 'lsk') {
          this.setScreen('minimap');
        } else if (action === 'rsk') {
          this.setScreen('pause');
        } else if (action === 'num1' || action === 'num3' || action === 'num7' || action === 'num9') {
          // Quick portal cycle helper via corner keys if desired
        }
        return;

      case 'flirt': {
        const st = this.world.activeDiaState;
        const nChoices = st?.choices?.length || 0;
        if (action === 'up' && nChoices > 0) {
          s.choiceCursor = (s.choiceCursor - 1 + nChoices) % nChoices;
        } else if (action === 'down' && nChoices > 0) {
          s.choiceCursor = (s.choiceCursor + 1) % nChoices;
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this.audio.play(9, false);
          const res = this.world.advanceOrPickDia(nChoices > 0 ? s.choiceCursor : -1);
          s.choiceCursor = 0;
          if (res.done) {
            this._persistSave();
            if (res.leveled) {
              this.audio.play(11, false);
              this.setScreen('level_up');
            } else {
              this.audio.play(res.won ? 11 : 14, false);
              this.setScreen('flirt_result');
            }
          }
        } else if (action === 'rsk') {
          this.setScreen(s.convReplayMode ? 'conversations' : 'gameplay');
        }
        return;
      }

      case 'flirt_result':
        if (action === 'fire' || action === 'lsk' || action === 'num5' || action === 'rsk') {
          this.setScreen(s.convReplayMode ? 'conversations' : 'gameplay');
        }
        return;

      case 'level_up':
        if (action === 'fire' || action === 'lsk' || action === 'num5' || action === 'rsk') {
          this.setScreen('flirt_result');
        }
        return;

      case 'yearbook':
        if (action === 'left' || action === 'up') s.yearbookIdx = (s.yearbookIdx - 1 + YEARBOOK_COUNT) % YEARBOOK_COUNT;
        else if (action === 'right' || action === 'down' || action === 'fire' || action === 'num5') {
          s.yearbookIdx = (s.yearbookIdx + 1) % YEARBOOK_COUNT;
        } else if (action === 'rsk') {
          this.setScreen(s.prevScreen === 'pause' ? 'pause' : 'main_menu');
        }
        return;

      case 'pause':
        if (action === 'left') s.pauseTab = (s.pauseTab + 3) % 4;
        else if (action === 'right') s.pauseTab = (s.pauseTab + 1) % 4;
        else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          if (s.pauseTab === 2) this.setScreen('yearbook');
          else if (s.pauseTab === 3) {
            this._persistSave();
            this.setScreen('main_menu');
          } else {
            this.setScreen('gameplay');
          }
        } else if (action === 'rsk') {
          this.setScreen('gameplay');
        }
        return;

      case 'minimap':
        if (action === 'lsk' || action === 'rsk' || action === 'fire' || action === 'num5') {
          this.setScreen('gameplay');
        }
        return;

      case 'conversations':
        if (action === 'up') s.convCursor = (s.convCursor - 1 + CONVERSATION_LIST.length) % CONVERSATION_LIST.length;
        else if (action === 'down') s.convCursor = (s.convCursor + 1) % CONVERSATION_LIST.length;
        else if (action === 'num7') {
          this.world.gender = this.world.gender === 0 ? 1 : 0;
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          const c = CONVERSATION_LIST[s.convCursor];
          if (c && this.world.startDiaEncounter(c.diaId, { archetype: 2 + (c.npcIdx % 5), variant: c.npcIdx, name: c.titleEn })) {
            s.choiceCursor = 0;
            s.convReplayMode = true;
            this.setScreen('flirt');
          }
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;

      case 'options':
        if (action === 'up') s.optionCursor = (s.optionCursor - 1 + s.optionRows.length) % s.optionRows.length;
        else if (action === 'down') s.optionCursor = (s.optionCursor + 1) % s.optionRows.length;
        else if (action === 'fire' || action === 'lsk' || action === 'left' || action === 'right' || action === 'num5') {
          const row = s.optionRows[s.optionCursor];
          if (row?.id === 'sound') this.toggleSound();
          else if (row?.id === 'lang') this.toggleLanguage();
          else if (row?.id === 'reset') {
            clearSaveData();
            this.save = loadSaveData();
            this.world.completedDia.clear();
            this.world.level = 0;
            this.world.xp = 0;
            this.world.popularity = 20;
            this._rebuildMenus();
            s.optionRows[2].value = this.i18n.t('resetDone');
          }
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;

      case 'help':
        if (action === 'left' || action === 'up') s.helpPage = (s.helpPage + 4) % 5;
        else if (action === 'right' || action === 'down' || action === 'fire' || action === 'num5') s.helpPage = (s.helpPage + 1) % 5;
        else if (action === 'rsk') this.setScreen('main_menu');
        return;

      case 'about':
        if (action === 'fire' || action === 'rsk' || action === 'num5') this.setScreen('main_menu');
        return;

      case 'mp_flirt': {
        const mp = s.mpState;
        if (!mp) return;
        const nC = mp.choices?.length || 0;
        if (mp.finished) {
          if (action === 'lsk' || action === 'fire') this.openMpLobby(true);
          else if (action === 'rsk') {
            this.stopMpMatch();
            this.setScreen('main_menu');
          }
          return;
        }
        if (action === 'up' && nC > 0) s.mpChoiceCursor = (s.mpChoiceCursor - 1 + nC) % nC;
        else if (action === 'down' && nC > 0) s.mpChoiceCursor = (s.mpChoiceCursor + 1) % nC;
        else if ((action === 'fire' || action === 'lsk' || action === 'num5') && nC > 0) {
          this.audio.play(9, false);
          this.mp.sendMatchAction({
            type: 'flirt_pick',
            roundIdx: mp.roundIdx,
            choiceIdx: s.mpChoiceCursor,
          });
        } else if (action === 'rsk') {
          this.openMpLobby(true);
        }
        return;
      }
    }
  }

  _bindKeyboard() {
    if (typeof window === 'undefined') return;
    const codeToDir = {
      ArrowLeft: 'left', KeyA: 'left', Numpad4: 'left', Digit4: 'left',
      ArrowRight: 'right', KeyD: 'right', Numpad6: 'right', Digit6: 'right',
      ArrowUp: 'up', KeyW: 'up', Numpad2: 'up', Digit2: 'up',
      ArrowDown: 'down', KeyS: 'down', Numpad8: 'down', Digit8: 'down',
    };
    const codeToAction = {
      ...codeToDir,
      Enter: 'fire', Space: 'fire', NumpadEnter: 'fire', Digit5: 'fire', Numpad5: 'fire',
      KeyQ: 'lsk', Tab: 'lsk',
      KeyE: 'rsk', Backspace: 'rsk', Escape: 'rsk',
      Digit7: 'num7', Numpad7: 'num7',
      Digit1: 'num1', Digit3: 'num3', Digit9: 'num9',
      NumpadMultiply: 'star', Minus: 'star',
    };

    window.addEventListener('keydown', (e) => {
      const tag = document.activeElement?.tagName;
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') return;
      if (this.mpLobbyOpen && e.code !== 'Escape') return;
      if (this.mpLobbyOpen && e.code === 'Escape') {
        this.openMpLobby(false);
        return;
      }

      const dir = codeToDir[e.code];
      if (dir) {
        this.heldDirs.add(dir);
      }
      const act = codeToAction[e.code];
      if (act) {
        e.preventDefault();
        this.handleKeyAction(act);
      }
    });

    window.addEventListener('keyup', (e) => {
      const dir = codeToDir[e.code];
      if (dir) this.heldDirs.delete(dir);
    });
  }

  _bindCanvasPointer() {
    if (!this.canvas) return;
    this.canvas.addEventListener('pointermove', () => this.markDirty());
    this.canvas.addEventListener('click', (ev) => {
      this.audio.unlock();
      const rect = this.canvas.getBoundingClientRect();
      const cw = this.canvas.width || VIEW_W;
      const ch = this.canvas.height || VIEW_H;
      const gx = ((ev.clientX - rect.left) / Math.max(1, rect.width)) * cw;
      const gy = ((ev.clientY - rect.top) / Math.max(1, rect.height)) * ch;
      this.handleCanvasTap(gx, gy);
    });
  }

  handleCanvasTap(gx, gy) {
    const s = this.state;
    const cw = this.canvas?.width || VIEW_W;
    const ch = this.canvas?.height || VIEW_H;
    // Bottom softkeys bar
    if (gy >= ch - 15) {
      this.handleKeyAction(gx < cw / 2 ? 'lsk' : 'rsk');
      return;
    }
    if (s.screen === 'title' || s.screen === 'splash' || s.screen === 'chapter_intro' || s.screen === 'flirt_result' || s.screen === 'level_up') {
      this.handleKeyAction('fire');
      return;
    }
    if (s.screen === 'main_menu') {
      const idx = Math.floor((gy - 38) / 17);
      if (idx >= 0 && idx < s.menuItems.length) {
        s.menuIdx = idx;
        this.handleKeyAction('fire');
      }
      return;
    }
    if (s.screen === 'char_select') {
      s.draftGender = gx < VIEW_W / 2 ? 0 : 1;
      s.draftName = s.draftGender === 0 ? 'Lena' : 'Ben';
      if (gy > 140) this.handleKeyAction('fire');
      return;
    }
    if (s.screen === 'chapter_select') {
      const idx = Math.floor((gy - 32) / 24);
      if (idx >= 0 && idx < CHAPTERS.length) {
        s.chapterCursor = idx;
        this.handleKeyAction('fire');
      }
      return;
    }
    if (s.screen === 'options') {
      const idx = Math.floor((gy - 40) / 28);
      if (idx >= 0 && idx < s.optionRows.length) {
        s.optionCursor = idx;
        this.handleKeyAction('fire');
      }
      return;
    }
    if (s.screen === 'flirt') {
      const nChoices = this.world.activeDiaState?.choices?.length || 0;
      if (nChoices > 0 && gy >= 100) {
        const idx = Math.min(nChoices - 1, Math.floor((gy - 100) / 26));
        s.choiceCursor = idx;
      }
      this.handleKeyAction('fire');
      return;
    }
    if (s.screen === 'mp_flirt') {
      const nC = s.mpState?.choices?.length || 0;
      if (nC > 0 && gy >= 102) {
        s.mpChoiceCursor = Math.min(nC - 1, Math.floor((gy - 102) / 26));
      }
      this.handleKeyAction('fire');
      return;
    }
    if (s.screen === 'gameplay') {
      this.handleKeyAction('fire');
    }
  }

  // ---------------- Multiplayer Match Logic (Host-Authoritative) ----------------
  _buildFlirtRounds() {
    const diaPool = [0, 1, 2, 5, 13, 14, 15, 16, 17, 18, 19, 20, 22];
    const rounds = [];
    const vm = new DialogueVM();
    for (const dId of diaPool) {
      const buf = this.world.diaBank.get(dId);
      if (!buf) continue;
      vm.loadBuffer(buf, { gender: 0, entryIndex: 0 });
      let guard = 0;
      while (guard++ < 25) {
        const st = vm.getCurrentState(this.world.banks, (raw) => this.world.strFromRaw(raw));
        if (st.choices.length >= 2) {
          const prompt = st.topic || st.text || CONVERSATION_LIST.find((c) => c.diaId === dId)?.titleEn || 'Campus Chat';
          const bestDelta = st.choices.reduce((m, c) => Math.max(m, c.delta), -999);
          rounds.push({
            diaId: dId,
            prompt,
            choices: st.choices.map((c) => ({
              index: c.index,
              text: c.text,
              delta: c.delta,
              points: c.delta < 0 ? -5 : (c.delta >= bestDelta ? 30 : 15),
            })),
          });
          break;
        }
        if (!vm.step()) break;
      }
      if (rounds.length >= 5) break;
    }
    return rounds;
  }

  startMpMatch() {
    if (!this.mp.isHost || !this.mp.roomCode) return;
    const snap = this.mp.getRoomSnapshot();
    const seats = snap.seats.filter(Boolean);
    if (seats.length < 1) return;

    const mode = snap.roomConfig.mode || 'flirt';
    if (mode === 'flirt') {
      const rounds = this._buildFlirtRounds();
      this.hostMatch = {
        mode: 'flirt',
        rounds,
        roundIdx: 0,
        roundTimeMs: 15000,
        finished: false,
        picks: new Map(), // clientId -> choiceIdx
        players: seats.map((s) => ({ id: s.id, seat: s.seat, name: s.name, avatarId: s.avatarId, score: 0 })),
      };
    } else {
      this.hostMatch = {
        mode: 'roam',
        finished: false,
        players: seats.map((s, idx) => {
          const av = MP_AVATARS[s.avatarId % MP_AVATARS.length];
          return {
            id: s.id,
            seat: s.seat,
            name: s.name,
            avatarId: s.avatarId,
            archetype: av.archetype,
            variant: av.variant,
            roomId: 5,
            x: 220 + idx * 24,
            y: 258,
            dir: 0,
            walking: false,
            score: 20,
            emote: '',
            emoteUntil: 0,
          };
        }),
      };
    }

    if (this.stopWorkerFn) this.stopWorkerFn();
    this.stopWorkerFn = startHostBlobWorker(() => this._tickHostMatch(150), 150);
    this._broadcastHostMatchState();
    this.openMpLobby(false);
  }

  stopMpMatch() {
    if (this.stopWorkerFn) {
      this.stopWorkerFn();
      this.stopWorkerFn = null;
    }
    this.hostMatch = null;
    this.state.mpState = null;
    this.mp.inMatch = false;
  }

  _tickHostMatch(dtMs) {
    const m = this.hostMatch;
    if (!m || m.mode !== 'flirt' || m.finished) return;

    m.roundTimeMs -= dtMs;
    const allPicked = m.players.every((p) => m.picks.has(p.id));
    if (allPicked || m.roundTimeMs <= 0) {
      const round = m.rounds[m.roundIdx];
      if (round) {
        for (const p of m.players) {
          const pickedIdx = m.picks.get(p.id);
          if (pickedIdx !== undefined && round.choices[pickedIdx]) {
            p.score += round.choices[pickedIdx].points;
          }
        }
      }
      m.picks.clear();
      if (m.roundIdx + 1 >= m.rounds.length) {
        m.finished = true;
      } else {
        m.roundIdx++;
        m.roundTimeMs = 15000;
      }
    }
    this._broadcastHostMatchState();
  }

  _handleHostAction({ clientId, action }) {
    const m = this.hostMatch;
    if (!m || !action) return;
    if (m.mode === 'flirt' && action.type === 'flirt_pick' && !m.finished) {
      if (action.roundIdx === m.roundIdx && !m.picks.has(clientId)) {
        m.picks.set(clientId, action.choiceIdx | 0);
        this._tickHostMatch(0);
      }
    } else if (m.mode === 'roam' && action.type === 'roam_pos') {
      const peer = m.players.find((p) => p.id === clientId);
      if (peer) {
        peer.roomId = action.roomId;
        peer.x = action.x;
        peer.y = action.y;
        peer.dir = action.dir;
        peer.walking = !!action.walking;
        peer.score = action.score ?? peer.score;
        this._broadcastHostMatchState();
      }
    } else if (m.mode === 'roam' && action.type === 'emote') {
      const peer = m.players.find((p) => p.id === clientId);
      if (peer) {
        peer.emote = String(action.text || '').slice(0, 12);
        peer.emoteUntil = Date.now() + 2600;
        this._broadcastHostMatchState();
      }
    }
  }

  _broadcastHostMatchState() {
    const m = this.hostMatch;
    if (!m) return;
    const packForSeat = (seatIdx, seat) => {
      if (m.mode === 'flirt') {
        const round = m.rounds[m.roundIdx] || m.rounds[0];
        const sorted = [...m.players].sort((a, b) => b.score - a.score);
        const myRank = sorted.findIndex((p) => p.id === seat.id) + 1;
        const winnerText = m.finished
          ? (sorted.length > 1 && sorted[0].score === sorted[1].score
            ? this.i18n.t('drawMsg')
            : (myRank === 1 ? this.i18n.t('winMsg') : `${this.i18n.t('loseMsg')} #${myRank}`))
          : '';
        return {
          mode: 'flirt',
          roomCode: this.mp.roomCode,
          localId: seat.id,
          roundIdx: m.roundIdx,
          totalRounds: m.rounds.length,
          roundTimeMs: Math.max(0, m.roundTimeMs),
          promptText: round?.prompt || '',
          choices: round?.choices?.map((c) => ({ index: c.index, text: c.text })) || [],
          localPickedIdx: m.picks.has(seat.id) ? m.picks.get(seat.id) : -1,
          players: m.players,
          finished: m.finished,
          winnerText,
        };
      }
      return {
        mode: 'roam',
        roomCode: this.mp.roomCode,
        localId: seat.id,
        players: m.players,
        peers: m.players.filter((p) => p.id !== seat.id),
      };
    };

    const mySeat = this.mp.getMySeat();
    const myObj = this.mp.seats[mySeat];
    if (myObj) this._applyMpSnapshot(packForSeat(mySeat, myObj));
    this.mp.broadcastMatchSnapshot(packForSeat);
  }

  _applyMpSnapshot(view) {
    if (!view) return;
    const prevMode = this.state.mpState?.mode;
    const me = view.players?.find((p) => p.id === this.mp.clientId);
    if (view.mode === 'roam') {
      this.state.mpState = {
        ...view,
        localEmote: me?.emote || '',
        localEmoteUntil: me?.emoteUntil || 0,
      };
      if (this.state.screen !== 'gameplay' || prevMode !== 'roam') {
        this.world.startChapter(0, { gender: (me?.avatarId || 0) % 2, playerName: this.mp.playerName });
        this.openMpLobby(false);
        this.setScreen('gameplay');
      }
    } else if (view.mode === 'flirt') {
      const roundChanged = this.state.mpState?.roundIdx !== view.roundIdx;
      this.state.mpState = view;
      if (roundChanged) this.state.mpChoiceCursor = 0;
      if (this.state.screen !== 'mp_flirt') {
        this.openMpLobby(false);
        this.setScreen('mp_flirt');
      }
    }
    this.markDirty();
  }

  _handleMpChat(msg) {
    this.chatLog.push(msg);
    if (this.chatLog.length > 30) this.chatLog.shift();
    if (this.state.mpState?.mode === 'roam') {
      this.world.showToast(`${msg.name}: ${msg.text}`);
      if (this.mp.isHost) {
        const peer = this.hostMatch?.players?.find((p) => p.id === msg.from);
        if (peer) {
          peer.emote = msg.text.slice(0, 12);
          peer.emoteUntil = Date.now() + 2600;
          this._broadcastHostMatchState();
        }
      }
    }
    this._renderLobbyDom();
  }

  // ---------------- DOM Toolbar & Multiplayer Lobby ----------------
  openMpLobby(show) {
    this.mpLobbyOpen = !!show;
    if (typeof document === 'undefined') return;
    const el = document.getElementById('mp-lobby');
    if (el) el.hidden = !this.mpLobbyOpen;
    this._renderLobbyDom();
  }

  _setLobbyStatus(msg) {
    if (typeof document === 'undefined') return;
    const el = document.getElementById('mp-status');
    if (el) el.textContent = msg;
  }

  _renderLobbyDom() {
    if (typeof document === 'undefined') return;
    const snap = this.mp.getRoomSnapshot();
    const codeBox = document.getElementById('mp-room-badge');
    const seatsUl = document.getElementById('mp-seats');
    const hostActions = document.getElementById('mp-host-controls');
    const guestActions = document.getElementById('mp-guest-controls');
    const createJoinBox = document.getElementById('mp-entry-controls');
    const startBtn = document.getElementById('btn-mp-start');
    const readyBtn = document.getElementById('btn-mp-ready');
    const modeSelect = document.getElementById('mp-mode-select');
    const chatBox = document.getElementById('mp-chat-feed');

    if (codeBox) {
      codeBox.textContent = snap.connected
        ? `${this.i18n.t('mpRoom')}: ${snap.roomCode} (${snap.transport.channels.join('+') || 'Local'})`
        : (this.i18n.lang === 'vi' ? 'Chưa vào phòng' : 'Not in a room');
    }
    if (createJoinBox) createJoinBox.hidden = snap.connected;
    if (hostActions) hostActions.hidden = !snap.connected || !snap.isHost;
    if (guestActions) guestActions.hidden = !snap.connected || snap.isHost;
    if (modeSelect && snap.roomConfig?.mode) modeSelect.value = snap.roomConfig.mode;

    if (seatsUl) {
      seatsUl.innerHTML = '';
      for (const seat of snap.seats) {
        if (!seat) continue;
        const li = document.createElement('li');
        const av = MP_AVATARS[seat.avatarId % MP_AVATARS.length]?.label || 'Student';
        const badge = seat.seat === 0 ? 'HOST' : (seat.ready ? 'READY' : 'WAIT');
        li.textContent = `${seat.name} (${av}) — ${badge}`;
        seatsUl.appendChild(li);
      }
    }

    if (startBtn) {
      const others = snap.seats.filter((s, idx) => s && idx > 0);
      const canStart = snap.isHost && (others.length === 0 || others.every((s) => s.ready));
      startBtn.disabled = !canStart;
      startBtn.textContent = this.i18n.lang === 'vi' ? 'Bắt đầu trận' : 'Start Match';
    }
    if (readyBtn) {
      const me = snap.seats[snap.mySeat];
      readyBtn.textContent = me?.ready
        ? (this.i18n.lang === 'vi' ? 'Hủy Sẵn sàng' : 'Unready')
        : (this.i18n.lang === 'vi' ? 'Sẵn sàng' : 'Ready');
    }
    if (chatBox) {
      chatBox.innerHTML = '';
      for (const m of this.chatLog.slice(-6)) {
        const p = document.createElement('div');
        p.textContent = `${m.name}: ${m.text}`;
        chatBox.appendChild(p);
      }
    }
  }

  _syncToolbarText() {
    if (typeof document === 'undefined') return;
    const vi = this.i18n.lang === 'vi';
    const set = (id, text) => {
      const el = document.getElementById(id);
      if (el) el.textContent = text;
    };
    set('btn-lang', vi ? 'EN' : 'VI');
    set('btn-sound', this.audio.enabled ? (vi ? 'Âm thanh: Bật' : 'Sound: On') : (vi ? 'Âm thanh: Tắt' : 'Sound: Off'));
    const zMap = vi
      ? { sm: 'Góc nhìn: Nhỏ', md: 'Góc nhìn: Vừa', lg: 'Góc nhìn: Lớn' }
      : { sm: 'Zoom: Small', md: 'Zoom: Med', lg: 'Zoom: Large' };
    set('btn-zoom', zMap[this.zoomMode || 'md'] || zMap.md);
    set('btn-mp-lobby', vi ? 'Online 2-4P' : 'Online 2-4P');
    set('btn-keypad-toggle', vi ? 'Phím ĐT' : 'Keypad');
    set('btn-mp-host', vi ? 'Tạo phòng' : 'Create Room');
    set('btn-mp-join', vi ? 'Vào phòng' : 'Join Room');
    set('btn-mp-copy', vi ? 'Copy Link' : 'Copy Link');
    set('btn-mp-leave', vi ? 'Rời phòng' : 'Leave');
    set('btn-mp-close', vi ? 'Đóng' : 'Close');
  }

  _bindDomControls() {
    if (typeof document === 'undefined') return;
    const onBtn = (id, fn) => {
      const el = document.getElementById(id);
      if (!el) return;
      el.addEventListener('click', (e) => {
        el.blur();
        fn(e);
      });
    };

    onBtn('btn-lang', () => this.toggleLanguage());
    onBtn('btn-sound', () => this.toggleSound());
    onBtn('btn-zoom', () => this.cycleZoom());
    onBtn('btn-mp-lobby', () => this.openMpLobby(!this.mpLobbyOpen));
    onBtn('btn-mp-close', () => this.openMpLobby(false));
    onBtn('btn-keypad-toggle', () => {
      const pad = document.getElementById('dpad-overlay');
      if (pad) pad.hidden = !pad.hidden;
    });

    // Populate avatar dropdown
    const avSel = document.getElementById('mp-avatar-select');
    if (avSel && avSel.options.length === 0) {
      for (const av of MP_AVATARS) {
        const opt = document.createElement('option');
        opt.value = String(av.id);
        opt.textContent = av.label;
        avSel.appendChild(opt);
      }
      avSel.addEventListener('change', () => {
        const nameVal = document.getElementById('mp-player-name')?.value?.trim() || this.world.playerName;
        this.mp.updateProfile(nameVal, Number(avSel.value));
      });
    }

    const nameIn = document.getElementById('mp-player-name');
    if (nameIn && !nameIn.value) nameIn.value = this.world.playerName || 'Lena';

    onBtn('btn-mp-host', () => {
      const nameVal = document.getElementById('mp-player-name')?.value?.trim() || this.world.playerName || 'Host';
      const avVal = Number(document.getElementById('mp-avatar-select')?.value || 0);
      this.mp.hostRoom(nameVal, avVal);
      this._renderLobbyDom();
    });

    onBtn('btn-mp-join', () => {
      const code = normalizeRoomCode(document.getElementById('mp-join-code')?.value);
      const nameVal = document.getElementById('mp-player-name')?.value?.trim() || 'Guest';
      const avVal = Number(document.getElementById('mp-avatar-select')?.value || 1);
      if (code.length < 4) {
        this._setLobbyStatus('Enter valid HSxxxx room code');
        return;
      }
      this.mp.joinRoom(code, nameVal, avVal);
      this._renderLobbyDom();
    });

    onBtn('btn-mp-ready', () => {
      const snap = this.mp.getRoomSnapshot();
      const me = snap.seats[snap.mySeat];
      this.mp.setReady(!me?.ready);
    });

    onBtn('btn-mp-start', () => this.startMpMatch());
    onBtn('btn-mp-leave', () => {
      this.stopMpMatch();
      this.mp.leaveRoom();
      this._renderLobbyDom();
    });

    onBtn('btn-mp-copy', () => {
      if (!this.mp.roomCode) return;
      const url = buildInviteUrl(this.mp.roomCode);
      if (navigator.clipboard?.writeText) navigator.clipboard.writeText(url).catch(() => {});
      this._setLobbyStatus(`Copied: ${this.mp.roomCode}`);
    });

    const modeSel = document.getElementById('mp-mode-select');
    if (modeSel) {
      modeSel.addEventListener('change', () => {
        this.mp.updateHostSettings({ roomConfig: { mode: modeSel.value } });
      });
    }

    onBtn('btn-mp-chat-send', () => {
      const input = document.getElementById('mp-chat-input');
      if (!input) return;
      if (this.mp.sendChat(input.value)) input.value = '';
    });

    // Virtual mobile phone keypad
    document.querySelectorAll('[data-key-action]').forEach((btn) => {
      const act = btn.getAttribute('data-key-action');
      const isDir = act === 'up' || act === 'down' || act === 'left' || act === 'right';
      btn.addEventListener('pointerdown', (e) => {
        e.preventDefault();
        btn.blur();
        if (isDir) this.heldDirs.add(act);
        this.handleKeyAction(act);
      });
      const release = () => { if (isDir) this.heldDirs.delete(act); };
      btn.addEventListener('pointerup', release);
      btn.addEventListener('pointercancel', release);
      btn.addEventListener('pointerleave', release);
    });
  }

  cycleZoom() {
    const order = ['sm', 'md', 'lg'];
    const cur = order.indexOf(this.zoomMode || 'md');
    this.zoomMode = order[(cur + 1) % order.length];
    const stage = document.querySelector('.stage');
    if (stage) {
      stage.classList.remove('zoom-sm', 'zoom-md', 'zoom-lg');
      stage.classList.add(`zoom-${this.zoomMode}`);
    }
    this._syncToolbarText();
    this.markDirty();
  }
}

export function bootstrap() {
  if (typeof window === 'undefined' || typeof document === 'undefined') return null;
  const app = new HighschoolApp();
  window.__HS_APP__ = app;
  const canvas = document.getElementById('game');
  if (canvas) {
    app.mount(canvas).catch((err) => {
      console.error('Highschool mount error:', err);
    });
  }
  return app;
}

if (typeof window !== 'undefined' && typeof document !== 'undefined') {
  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', () => bootstrap(), { once: true });
  } else {
    bootstrap();
  }
}
