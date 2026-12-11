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
const T9_COMMIT_MS = 800; // f.java:5256 800ms T9 letter commit timeout
const T9_MAP = {
  num2: 'ABC',
  num3: 'DEF',
  num4: 'GHI',
  num5: 'JKL',
  num6: 'MNO',
  num7: 'PQRS',
  num8: 'TUV',
  num9: 'WXYZ',
};

const SCREEN_TO_BL = {
  gameplay: 0,
  dialogue_box: 1,
  cutscene: 2,
  yearbook: 5,
  flirt: 7,
  flirt_result: 8,
  level_up: 9,
  ending_credits: 27,
};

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
    this.tipsOn = this.save.tipsOn !== false;
    this.zoomMode = ['sm', 'md', 'lg'].includes(this.save.zoomMode) ? this.save.zoomMode : 'md';

    // UI state (aligned with f.java states F..X and bL sub-states)
    this.state = {
      screen: 'splash', // splash | title | main_menu | char_select | chapter_select | chapter_intro | gameplay | dialogue_box | cutscene | flirt | flirt_result | level_up | ending_credits | yearbook | pause | minimap | conversations | options | help | about | confirm | mp_flirt
      bL: 0,
      prevScreen: 'main_menu',
      splashTimerMs: 1400,
      menuIdx: 0,
      menuItems: [],
      // Character select & T9/keyboard name entry (J/R)
      charSubMode: 'gender', // 'gender' | 'name'
      draftGender: this.save.gender || 0,
      draftName: this.save.playerName || 'Lena',
      draftNamePristine: true,
      t9PendingChar: '',
      t9PendingKey: '',
      t9PendingIdx: 0,
      t9TimerMs: 0,
      // Chapter select & intro (L/H)
      chapterCursor: this.save.chapterIdx || 0,
      chapterScroll: 0,
      loadingPhase: 'chapter', // 'boot' | 'chapter' | 'room' | 'menu'
      loadingProgress: 1,
      loadingReady: true,
      loadingText: '',
      // Flirt / Dialogue
      choiceCursor: 0,
      choiceRects: [],
      flirtRetryPending: false,
      // Level up & Ending (bL=9, bL=27)
      levelUpTimerMs: 0,
      levelUpReturnScreen: 'flirt_result',
      endingState: {
        scrollY: 0,
        creditsDone: false,
        gradeIdx: 0,
        animPhase: 0,
        timerMs: 0,
        fast: false,
      },
      // Yearbook
      yearbookIdx: 0,
      yearbookReturnScreen: 'main_menu',
      // Pause Phone (N)
      pauseTabIdx: 0,
      pauseTab: 0, // backward-compatible alias
      pauseCursor: 0,
      pauseMenuItems: [
        { id: 'resume', label: 'RESUME' },
        { id: 'options', label: 'OPTIONS' },
        { id: 'help', label: 'HELP' },
        { id: 'main_menu', label: 'MAIN MENU' },
      ],
      // Minimap (Q)
      minimapCamX: 0,
      minimapCamY: 0,
      minimapTutorialIdx: 0,
      // Conversations (R)
      convCursor: 0,
      convReplayMode: false,
      // Options (K/V)
      optionCursor: 0,
      optionRows: [],
      optionsInGame: false,
      // Help (S)
      helpPage: 0,
      helpReturnScreen: 'main_menu',
      // About (O)
      aboutScrollY: 0,
      aboutFastScroll: false,
      // Confirmation modal (T)
      confirmModal: null,
      // Multiplayer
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

  _tFallback(key, fallback) {
    const val = this.i18n.t(key);
    return val && val !== key ? val : fallback;
  }

  _playBgm(trackId, loop = true) {
    if (typeof this.audio.playBgm === 'function') {
      this.audio.playBgm(trackId, loop);
    } else {
      this.audio.play(trackId, loop);
    }
  }

  _playSfx(trackId) {
    if (typeof this.audio.playSfx === 'function') {
      this.audio.playSfx(trackId);
    } else {
      this.audio.play(trackId, false);
    }
  }

  _getGameplayBgmSlot() {
    if (typeof this.world.roomMusicSlot === 'function') {
      return this.world.roomMusicSlot(this.world.roomId);
    }
    return this.world.roomId === 5 ? 3 : 2;
  }

  _getConversationsList() {
    if (typeof this.world.getConversationsList === 'function') {
      return this.world.getConversationsList();
    }
    return CONVERSATION_LIST;
  }

  async mount(canvasEl) {
    this.canvas = canvasEl;
    this.canvas.width = VIEW_W;
    this.canvas.height = VIEW_H;

    const rawPacks = await loadAllPacks('./assets/packs');
    this.fonts = loadOriginalFonts(rawPacks['2']);
    this.audio.loadFromPack(rawPacks['4']);
    this.world.initFromRawPacks(rawPacks);
    this._applySaveToWorld(this.save);
    if ('tipsOn' in this.world) this.world.tipsOn = this.tipsOn;

    this.renderer = new OriginalRenderer(this.canvas, this.world, this.fonts, this.i18n);
    this._applyZoomClass();
    this._rebuildMenus();
    this._bindDomControls();
    this._bindKeyboard();
    this._bindCanvasPointer();

    // Auto-join from ?mp=HSxxxx URL param
    const urlRoom = parseMpUrlParam();
    if (urlRoom) {
      this.setScreen('main_menu');
      this.openMpLobby(true);
      const joinInput = document.getElementById('mp-join-code');
      if (joinInput) joinInput.value = urlRoom;
      this.mp.joinRoom(urlRoom, this.world.playerName || 'Guest', this.world.gender === 0 ? 0 : 1);
      this._renderLobbyDom();
    }

    this._syncToolbarText();
    this._startLoop();
  }

  _applySaveToWorld(save) {
    if (!save) return;
    if (typeof this.world.restoreState === 'function') {
      this.world.restoreState(save);
      return;
    }
    this.world.gender = save.gender || 0;
    this.world.playerName = save.playerName || (this.world.gender === 0 ? 'Lena' : 'Ben');
    this.world.level = save.level || 0;
    this.world.xp = save.xp || 0;
    this.world.popularity = save.popularity || 20;
    this.world.completedDia = new Set(save.completedDia || []);
    if (Array.isArray(save.inventory) && Array.isArray(this.world.inventory)) {
      this.world.inventory = [...save.inventory];
    }
  }

  _persistSave(hasSaveFlag = this.save?.hasSave) {
    const serialized = typeof this.world.serializeState === 'function' ? this.world.serializeState() : {};
    const payload = {
      ...serialized,
      version: 2,
      hasSave: hasSaveFlag !== undefined ? !!hasSaveFlag : true,
      gender: this.world.gender,
      playerName: this.world.playerName,
      chapterIdx: this.world.chapterIdx,
      roomId: this.world.roomId,
      playerX: serialized.playerX ?? this.world.player?.x,
      playerY: serialized.playerY ?? this.world.player?.y,
      playerDir: serialized.playerDir ?? this.world.player?.dir,
      level: this.world.level,
      xp: this.world.xp,
      popularity: this.world.popularity,
      completedDia: Array.from(this.world.completedDia || []),
      tipsOn: this.tipsOn,
      soundOn: this.audio.enabled,
      lang: this.i18n.lang,
      zoomMode: this.zoomMode,
    };
    saveGameData(payload);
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

    const rows = [
      {
        id: 'sound',
        label: this.i18n.t('optSound'),
        value: this.audio.enabled ? this.i18n.t('on') : this.i18n.t('off'),
      },
      {
        id: 'tips',
        label: this._tFallback('optTips', this.i18n.lang === 'vi' ? 'Gợi ý' : 'Tips'),
        value: this.tipsOn ? this.i18n.t('on') : this.i18n.t('off'),
      },
      {
        id: 'lang',
        label: this.i18n.t('optLang'),
        value: this.i18n.t('langName'),
      },
    ];
    if (!this.state.optionsInGame) {
      rows.push({ id: 'reset', label: this.i18n.t('optReset'), value: '---' });
    }
    this.state.optionRows = rows;
    if (this.state.optionCursor >= rows.length) this.state.optionCursor = 0;

    this.state.pauseMenuItems = [
      { id: 'resume', label: this._tFallback('skResume', 'RESUME') },
      { id: 'options', label: this._tFallback('menuOptions', 'OPTIONS') },
      { id: 'help', label: this._tFallback('menuHelp', 'HELP') },
      { id: 'main_menu', label: this._tFallback('tabMainMenu', 'MAIN MENU') },
    ];
  }

  toggleLanguage(nextLang = null) {
    if (nextLang) this.i18n.setLang(nextLang);
    else this.i18n.toggleLang();
    this._rebuildMenus();
    this._persistSave(this.save?.hasSave);
    this._syncToolbarText();
    this._renderLobbyDom();
    this.markDirty();
  }

  toggleSound(next = null) {
    const enabled = next === null ? !this.audio.enabled : !!next;
    this.audio.setEnabled(enabled);
    this._rebuildMenus();
    this._persistSave(this.save?.hasSave);
    this._syncToolbarText();
    this.markDirty();
  }

  toggleTips(next = null) {
    this.tipsOn = next === null ? !this.tipsOn : !!next;
    if ('tipsOn' in this.world) this.world.tipsOn = this.tipsOn;
    this._rebuildMenus();
    this._persistSave(this.save?.hasSave);
    this.markDirty();
  }

  setScreen(screen) {
    // Always release held movement directions on screen change so keys never stick
    this.heldDirs.clear();
    this.state.aboutFastScroll = false;

    if (this.state.screen !== 'confirm') {
      this.state.prevScreen = this.state.screen;
    }
    this.state.screen = screen;
    if (screen === 'yearbook' && this.state.prevScreen === 'gameplay') {
      this.state.bL = 5;
    } else if (screen in SCREEN_TO_BL) {
      this.state.bL = SCREEN_TO_BL[screen];
    } else if (screen !== 'pause' && screen !== 'minimap' && screen !== 'confirm') {
      this.state.bL = 0;
    }

    // Authentic /4 audio cues per screen/room (f.java:392, 4625, 10843, 11123)
    if (
      screen === 'title' || screen === 'main_menu' || screen === 'char_select' ||
      screen === 'chapter_select' || screen === 'conversations' ||
      screen === 'about' || screen === 'ending_credits' ||
      ((screen === 'options' || screen === 'help' || screen === 'yearbook') && !this.state.optionsInGame && this.state.prevScreen !== 'pause')
    ) {
      this._playBgm(0, true);
    } else if (screen === 'gameplay' || screen === 'dialogue_box' || screen === 'cutscene' || screen === 'minimap') {
      this._playBgm(this._getGameplayBgmSlot(), true);
    } else if (screen === 'flirt' || screen === 'mp_flirt') {
      this._playBgm(1, true);
    } else if (screen === 'chapter_intro') {
      if (typeof this.audio.stopBgm === 'function') this.audio.stopBgm();
      else this.audio.stop();
    }

    this._rebuildMenus();
    this.markDirty();
  }

  openConfirm(type, returnScreen, onConfirm) {
    const vi = this.i18n.lang === 'vi';
    const titles = {
      sound: this._tFallback('optSound', vi ? 'Âm thanh' : 'SOUND'),
      new_game: this._tFallback('menuNewGame', vi ? 'CHƠI MỚI' : 'NEW GAME'),
      reset: this._tFallback('optReset', vi ? 'Xóa dữ liệu' : 'RESET GAME'),
      main_menu: this._tFallback('tabMainMenu', vi ? 'Menu chính' : 'MAIN MENU'),
      exit: this._tFallback('tabExit', vi ? 'Thoát' : 'EXIT'),
    };
    const bodies = {
      sound: this._tFallback('confirmSound', vi ? 'Bật âm thanh và nhạc nền?' : 'Enable sound and music?'),
      new_game: this._tFallback('confirmNewGame', vi ? 'Bắt đầu mới sẽ ghi đè dữ liệu đã lưu?' : 'Start a new game? Existing progress will be overwritten.'),
      reset: this._tFallback('confirmReset', vi ? 'Xóa toàn bộ dữ liệu và tiến trình?' : 'Erase all saved progress and data?'),
      main_menu: this._tFallback('confirmMainMenu', vi ? 'Về Menu chính? Tiến trình chưa lưu sẽ mất.' : 'Return to Main Menu?'),
      exit: this._tFallback('confirmExit', vi ? 'Thoát về màn hình tiêu đề?' : 'Exit to Title Screen?'),
    };
    this.state.confirmModal = {
      type,
      title: titles[type] || 'CONFIRM',
      body: bodies[type] || 'Are you sure?',
      cursor: (type === 'sound' || type === 'new_game') ? 0 : 1, // 0=Yes, 1=No
      returnScreen,
      onConfirm,
    };
    this.setScreen('confirm');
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

  _handleWorldTrigger(trigger) {
    if (!trigger) return;
    const s = this.state;
    if (trigger.type === 'flirt') {
      const ok = this.world.startDiaEncounter(trigger.diaId, trigger.npc || null);
      if (ok) {
        this._playSfx(9);
        s.choiceCursor = 0;
        s.convReplayMode = false;
        this.setScreen('flirt');
      }
    } else if (trigger.type === 'dialogue' || trigger.type === 'locked_door') {
      this._playSfx(9);
      this.setScreen('dialogue_box');
    } else if (trigger.type === 'pickup') {
      this._playSfx(11);
    } else if (trigger.type === 'cutscene') {
      this.setScreen('cutscene');
    } else if (trigger.type === 'chapter_complete') {
      this._playSfx(11);
      if (trigger.ending) {
        this._enterEndingCredits();
      } else {
        const nextIdx = Math.min(CHAPTERS.length - 1, trigger.nextChapterIdx ?? (this.world.chapterIdx + 1));
        this.world.chapterIdx = nextIdx;
        this._persistSave(true);
        this._enterChapterIntro('chapter');
      }
    }
  }

  _enterChapterIntro(phase = 'chapter') {
    const s = this.state;
    s.loadingPhase = phase;
    s.loadingProgress = 0;
    s.loadingReady = false;
    const ch = CHAPTERS[this.world.chapterIdx] || CHAPTERS[0];
    s.loadingText = this.world.str(ch.introGid || ch.titleGid) || '';
    this.setScreen('chapter_intro');
  }

  _enterEndingCredits() {
    this.state.endingState = {
      scrollY: 0,
      creditsDone: false,
      gradeIdx: Math.min(5, Math.max(0, 5 - Math.floor((this.world.level || 0) / 3))),
      animPhase: 0,
      timerMs: 0,
      fast: false,
    };
    this._persistSave(true);
    this.setScreen('ending_credits');
  }

  _commitT9Pending() {
    const s = this.state;
    if (!s.t9PendingChar) return;
    const ch = s.draftName.length === 0 ? s.t9PendingChar.toUpperCase() : s.t9PendingChar.toLowerCase();
    if (s.draftName.length < 8) {
      s.draftName += ch;
    }
    s.t9PendingChar = '';
    s.t9PendingKey = '';
    s.t9PendingIdx = 0;
    s.t9TimerMs = 0;
  }

  _handleNameT9Key(keyAction) {
    const s = this.state;
    const letters = T9_MAP[keyAction];
    if (!letters) return false;
    if (s.draftNamePristine) {
      s.draftName = '';
      s.draftNamePristine = false;
    }
    if (s.t9PendingKey === keyAction && s.t9PendingChar) {
      s.t9PendingIdx = (s.t9PendingIdx + 1) % letters.length;
      s.t9PendingChar = letters[s.t9PendingIdx];
      s.t9TimerMs = T9_COMMIT_MS;
    } else {
      this._commitT9Pending();
      if (s.draftName.length < 8) {
        s.t9PendingKey = keyAction;
        s.t9PendingIdx = 0;
        s.t9PendingChar = letters[0];
        s.t9TimerMs = T9_COMMIT_MS;
      }
    }
    this.markDirty();
    return true;
  }

  _handleNameDirectChar(letter) {
    const s = this.state;
    const clean = String(letter || '').replace(/[^a-zA-Z]/g, '');
    if (!clean) return false;
    s.charSubMode = 'name';
    this._commitT9Pending();
    if (s.draftNamePristine) {
      s.draftName = '';
      s.draftNamePristine = false;
    }
    if (s.draftName.length < 8) {
      s.draftName += s.draftName.length === 0 ? clean.toUpperCase() : clean.toLowerCase();
    }
    this.markDirty();
    return true;
  }

  _backspaceDraftName() {
    const s = this.state;
    s.draftNamePristine = false;
    if (s.t9PendingChar) {
      s.t9PendingChar = '';
      s.t9PendingKey = '';
      s.t9PendingIdx = 0;
      s.t9TimerMs = 0;
    } else if (s.draftName.length > 0) {
      s.draftName = s.draftName.slice(0, -1);
    } else {
      s.charSubMode = 'gender';
      s.draftName = s.draftGender === 0 ? 'Lena' : 'Ben';
      s.draftNamePristine = true;
    }
    this.markDirty();
  }

  _confirmCharSelect() {
    const s = this.state;
    this._commitT9Pending();
    const trimmed = String(s.draftName || '').trim();
    const finalName = trimmed.length >= 2 ? trimmed.slice(0, 8) : (s.draftGender === 0 ? 'Lena' : 'Ben');
    s.draftName = finalName;
    this._playSfx(11);
    this.world.gender = s.draftGender;
    this.world.playerName = finalName;
    this.world.chapterIdx = 0;
    this._enterChapterIntro('chapter');
  }

  _tick(dtMs) {
    const s = this.state;

    if (s.screen === 'splash') {
      s.splashTimerMs -= dtMs;
      if (s.splashTimerMs <= 0) {
        this.setScreen('title');
      }
      return;
    }

    if (s.screen === 'chapter_intro') {
      if (!s.loadingReady) {
        s.loadingProgress = Math.min(1, s.loadingProgress + dtMs / 450);
        if (s.loadingProgress >= 1) s.loadingReady = true;
      }
      return;
    }

    if (s.screen === 'char_select' && s.t9TimerMs > 0) {
      s.t9TimerMs -= dtMs;
      if (s.t9TimerMs <= 0) {
        this._commitT9Pending();
      }
      return;
    }

    if (s.screen === 'about') {
      s.aboutScrollY += s.aboutFastScroll ? 4 : 2;
      if (s.aboutScrollY > 420) s.aboutScrollY = 0;
      return;
    }

    if (s.screen === 'ending_credits') {
      const es = s.endingState;
      es.timerMs += dtMs;
      if (!es.creditsDone) {
        es.scrollY += es.fast ? 4 : 2;
        if (es.scrollY >= 380) es.creditsDone = true;
      } else {
        es.animPhase = Math.floor(es.timerMs / 500) % 4;
      }
      return;
    }

    if (s.screen === 'level_up') {
      s.levelUpTimerMs += dtMs;
      return;
    }

    if (s.screen === 'cutscene') {
      if (typeof this.world.stepCutscene === 'function') {
        const res = this.world.stepCutscene(dtMs, false);
        if (res?.done) {
          if (res.nextAction) this._handleWorldTrigger(res.nextAction);
          else this.setScreen('gameplay');
        }
      } else {
        this.setScreen('gameplay');
      }
      return;
    }

    if (s.screen === 'gameplay') {
      let dx = 0;
      let dy = 0;
      if (this.heldDirs.has('left')) dx -= 1;
      if (this.heldDirs.has('right')) dx += 1;
      if (this.heldDirs.has('up')) dy -= 1;
      if (this.heldDirs.has('down')) dy += 1;
      const res = this.world.stepWorldTick(dx, dy);
      if (res.warped) {
        this._playSfx(14);
        this._playBgm(this._getGameplayBgmSlot(), true);
      }
      if (res.pickedUp) {
        this._playSfx(11);
      }
      if (res.triggerAction) {
        this._handleWorldTrigger(res.triggerAction);
      }

      if (s.mpState && s.mpState.mode === 'roam') {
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
    } else if (s.screen === 'flirt') {
      if (this.world.flirtStats.timerMs > 0) {
        this.world.flirtStats.timerMs = Math.max(0, this.world.flirtStats.timerMs - dtMs);
      }
    }
  }

  _beginGameplayFromIntro() {
    this.world.startChapter(this.world.chapterIdx, {
      gender: this.world.gender,
      playerName: this.world.playerName,
    });
    this._persistSave(true);
    if (this.world.activeCutscene?.active) {
      this.setScreen('cutscene');
    } else if (this.world.activeDialogueBox) {
      this.setScreen('dialogue_box');
    } else {
      this.setScreen('gameplay');
    }
  }

  /** Unified J2ME key action dispatcher (up/down/left/right/fire/lsk/rsk/num1..num9/star/pound) */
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
        this.setScreen('title');
        return;

      case 'title':
        if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this._playSfx(9);
          this.setScreen('main_menu');
        }
        return;

      case 'main_menu':
        if (action === 'up') s.menuIdx = (s.menuIdx - 1 + s.menuItems.length) % s.menuItems.length;
        else if (action === 'down') s.menuIdx = (s.menuIdx + 1) % s.menuItems.length;
        else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          const item = s.menuItems[s.menuIdx];
          if (!item) return;
          this._playSfx(9);
          if (item.id === 'continue') {
            this.world.startChapter(this.save.chapterIdx || 0, {
              gender: this.save.gender || 0,
              playerName: this.save.playerName || 'Lena',
            });
            this._applySaveToWorld(this.save);
            if (this.save.roomId && this.world.roomId !== this.save.roomId) {
              this.world.enterRoom(this.save.roomId, this.save.playerX, this.save.playerY);
            }
            this.setScreen('gameplay');
          } else if (item.id === 'new_game') {
            const startNew = () => {
              s.draftGender = this.world.gender;
              s.draftName = s.draftGender === 0 ? 'Lena' : 'Ben';
              s.draftNamePristine = true;
              s.charSubMode = 'gender';
              s.t9PendingChar = '';
              s.t9TimerMs = 0;
              this.setScreen('char_select');
            };
            if (this.save.hasSave) {
              this.openConfirm('new_game', 'main_menu', startNew);
            } else {
              startNew();
            }
          } else if (item.id === 'mp') {
            this.openMpLobby(true);
          } else if (item.id === 'chapters') {
            s.chapterCursor = Math.min(CHAPTERS.length - 1, Math.max(0, this.world.chapterIdx || 0));
            s.chapterScroll = Math.max(0, s.chapterCursor - 3);
            this.setScreen('chapter_select');
          } else if (item.id === 'yearbook') {
            s.yearbookReturnScreen = 'main_menu';
            this.setScreen('yearbook');
          } else if (item.id === 'conversations') {
            this.setScreen('conversations');
          } else if (item.id === 'options') {
            s.optionsInGame = false;
            s.optionCursor = 0;
            this.setScreen('options');
          } else if (item.id === 'help') {
            s.helpPage = 0;
            s.helpReturnScreen = 'main_menu';
            this.setScreen('help');
          } else if (item.id === 'about') {
            s.aboutScrollY = 0;
            s.aboutFastScroll = false;
            this.setScreen('about');
          }
        } else if (action === 'rsk') {
          this.setScreen('title');
        }
        return;

      case 'char_select':
        if (s.charSubMode === 'name') {
          if (action in T9_MAP) {
            this._handleNameT9Key(action);
            return;
          }
          if (action === 'rsk') {
            this._backspaceDraftName();
            return;
          }
          if (action === 'up') {
            this._commitT9Pending();
            s.charSubMode = 'gender';
            return;
          }
          if (action === 'fire' || action === 'lsk') {
            this._confirmCharSelect();
            return;
          }
        } else {
          if (action === 'left' || action === 'right') {
            s.draftGender = s.draftGender === 0 ? 1 : 0;
            if (s.draftNamePristine || s.draftName === 'Lena' || s.draftName === 'Ben') {
              s.draftName = s.draftGender === 0 ? 'Lena' : 'Ben';
              s.draftNamePristine = true;
            }
          } else if (action === 'down') {
            s.charSubMode = 'name';
          } else if (action === 'num2' || action === 'num3' || action === 'num4' || action === 'num6' || action === 'num7' || action === 'num8' || action === 'num9') {
            s.charSubMode = 'name';
            this._handleNameT9Key(action);
          } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
            s.charSubMode = 'name';
          } else if (action === 'rsk') {
            this.setScreen('main_menu');
          }
        }
        return;

      case 'chapter_select': {
        const total = Math.max(1, CHAPTERS.length);
        const visible = 5;
        if (action === 'up') {
          s.chapterCursor = (s.chapterCursor - 1 + total) % total;
        } else if (action === 'down') {
          s.chapterCursor = (s.chapterCursor + 1) % total;
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this._playSfx(9);
          this.world.chapterIdx = s.chapterCursor;
          this._enterChapterIntro('chapter');
          return;
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
          return;
        }
        if (s.chapterCursor < s.chapterScroll) s.chapterScroll = s.chapterCursor;
        else if (s.chapterCursor >= s.chapterScroll + visible) s.chapterScroll = s.chapterCursor - visible + 1;
        return;
      }

      case 'chapter_intro':
        if (action === 'fire' || action === 'lsk' || action === 'num5') {
          s.loadingProgress = 1;
          s.loadingReady = true;
          this._playSfx(9);
          this._beginGameplayFromIntro();
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;

      case 'gameplay':
        if (action === 'fire' || action === 'num5') {
          if (typeof this.world.interact === 'function') {
            const res = this.world.interact();
            this._handleWorldTrigger(res);
          } else {
            const npc = this.world.findNearbyNpc(38);
            if (npc && this.world.startDiaEncounter(npc.diaId, npc)) {
              this._playSfx(9);
              s.choiceCursor = 0;
              s.convReplayMode = false;
              this.setScreen('flirt');
            }
          }
        } else if (action === 'lsk') {
          s.minimapCamX = 0;
          s.minimapCamY = 0;
          this.setScreen('minimap');
        } else if (action === 'rsk') {
          s.pauseTabIdx = 0;
          s.pauseTab = 0;
          s.pauseCursor = 0;
          this.setScreen('pause');
        } else if (action === 'num7' && s.mpState?.mode === 'roam') {
          this.mp.sendChat('Hey!', true);
        }
        return;

      case 'dialogue_box':
        if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this._playSfx(9);
          if (typeof this.world.advanceDialogueBox === 'function') {
            const res = this.world.advanceDialogueBox();
            if (res?.done) {
              if (res.nextAction) this._handleWorldTrigger(res.nextAction);
              else this.setScreen('gameplay');
            }
          } else {
            this.setScreen('gameplay');
          }
        } else if (action === 'rsk') {
          if (this.world.activeDialogueBox) this.world.activeDialogueBox = null;
          this.setScreen('gameplay');
        }
        return;

      case 'cutscene':
        if (action === 'fire' || action === 'lsk' || action === 'num5' || action === 'rsk') {
          if (typeof this.world.stepCutscene === 'function') {
            const res = this.world.stepCutscene(0, true);
            if (res?.done) {
              if (res.nextAction) this._handleWorldTrigger(res.nextAction);
              else this.setScreen('gameplay');
            }
          } else {
            this.setScreen('gameplay');
          }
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
          this._playSfx(9);
          const res = this.world.advanceOrPickDia(nChoices > 0 ? s.choiceCursor : -1);
          s.choiceCursor = 0;
          if (res.done) {
            if (s.convReplayMode) {
              this._playSfx(res.won ? 11 : 14);
              this.setScreen('flirt_result');
              return;
            }
            this._persistSave(true);
            if (res.leveled) {
              this._playSfx(11);
              s.levelUpTimerMs = 0;
              s.levelUpReturnScreen = 'flirt_result';
              this.setScreen('level_up');
            } else {
              this._playSfx(res.won ? 11 : 14);
              s.flirtRetryPending = !res.won;
              this.setScreen('flirt_result');
            }
          }
        } else if (action === 'rsk') {
          this.setScreen(s.convReplayMode ? 'conversations' : 'gameplay');
        }
        return;
      }

      case 'flirt_result': {
        const won = !!this.world.activeDiaState?.won;
        if (action === 'rsk') {
          this.setScreen(s.convReplayMode ? 'conversations' : 'gameplay');
          return;
        }
        if (action === 'fire' || action === 'lsk' || action === 'num5') {
          if (!won && !s.convReplayMode && this.world.activeDiaId >= 0) {
            // f.java:4334-4336: Flirt fail -> retry persuasion (bL = 7)
            this._playSfx(9);
            this.world.startDiaEncounter(this.world.activeDiaId, this.world.activeNpc);
            s.choiceCursor = 0;
            s.flirtRetryPending = false;
            this.setScreen('flirt');
          } else {
            this.setScreen(s.convReplayMode ? 'conversations' : 'gameplay');
            if (won && !s.convReplayMode && typeof this.world.checkChapterComplete === 'function') {
              const chRes = this.world.checkChapterComplete();
              if (chRes) this._handleWorldTrigger(chRes);
            }
          }
        }
        return;
      }

      case 'level_up':
        if (action === 'fire' || action === 'lsk' || action === 'num5' || action === 'rsk') {
          this.setScreen(s.levelUpReturnScreen || 'flirt_result');
        }
        return;

      case 'ending_credits':
        if (action === 'down') {
          s.endingState.fast = true;
        } else if (action === 'fire' || action === 'lsk' || action === 'num5' || action === 'rsk') {
          if (!s.endingState.creditsDone) {
            s.endingState.creditsDone = true;
          } else {
            this.setScreen('main_menu');
          }
        }
        return;

      case 'yearbook':
        if (action === 'left' || action === 'up') s.yearbookIdx = (s.yearbookIdx - 1 + YEARBOOK_COUNT) % YEARBOOK_COUNT;
        else if (action === 'right' || action === 'down' || action === 'fire' || action === 'num5') {
          s.yearbookIdx = (s.yearbookIdx + 1) % YEARBOOK_COUNT;
        } else if (action === 'rsk') {
          this.setScreen(s.yearbookReturnScreen || (s.prevScreen === 'pause' ? 'pause' : 'main_menu'));
        }
        return;

      case 'pause': {
        const friendsCount = Math.max(1, this.world.friends?.length || YEARBOOK_COUNT);
        if (action === 'left') {
          s.pauseTabIdx = (s.pauseTabIdx + 3) % 4;
          s.pauseTab = s.pauseTabIdx;
          s.pauseCursor = 0;
        } else if (action === 'right') {
          s.pauseTabIdx = (s.pauseTabIdx + 1) % 4;
          s.pauseTab = s.pauseTabIdx;
          s.pauseCursor = 0;
        } else if (action === 'up') {
          const maxLen = s.pauseTabIdx === 0 ? Math.max(1, this.world.objectives?.length || 1)
            : s.pauseTabIdx === 1 ? Math.max(1, this.world.inventory?.length || 1)
            : s.pauseTabIdx === 2 ? friendsCount
            : s.pauseMenuItems.length;
          s.pauseCursor = (s.pauseCursor - 1 + maxLen) % maxLen;
        } else if (action === 'down') {
          const maxLen = s.pauseTabIdx === 0 ? Math.max(1, this.world.objectives?.length || 1)
            : s.pauseTabIdx === 1 ? Math.max(1, this.world.inventory?.length || 1)
            : s.pauseTabIdx === 2 ? friendsCount
            : s.pauseMenuItems.length;
          s.pauseCursor = (s.pauseCursor + 1) % maxLen;
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          if (s.pauseTabIdx === 2) {
            s.yearbookIdx = s.pauseCursor % YEARBOOK_COUNT;
            s.yearbookReturnScreen = 'pause';
            this.setScreen('yearbook');
          } else if (s.pauseTabIdx === 3) {
            const choiceItem = s.pauseMenuItems[s.pauseCursor];
            const choice = typeof choiceItem === 'string' ? choiceItem : (choiceItem?.id || 'main_menu');
            if (choice === 'resume') {
              this.setScreen('gameplay');
            } else if (choice === 'options') {
              s.optionsInGame = true;
              s.optionCursor = 0;
              this.setScreen('options');
            } else if (choice === 'help') {
              s.helpPage = 0;
              s.helpReturnScreen = 'pause';
              this.setScreen('help');
            } else if (choice === 'main_menu') {
              this.openConfirm('main_menu', 'pause', () => {
                this._persistSave(true);
                this.setScreen('main_menu');
              });
            }
          } else {
            this.setScreen('gameplay');
          }
        } else if (action === 'rsk') {
          this.setScreen('gameplay');
        }
        return;
      }

      case 'minimap':
        if (action === 'left') s.minimapCamX = Math.max(0, s.minimapCamX - 16);
        else if (action === 'right') s.minimapCamX += 16;
        else if (action === 'up') s.minimapCamY = Math.max(0, s.minimapCamY - 16);
        else if (action === 'down') s.minimapCamY += 16;
        else if (action === 'lsk' || action === 'rsk' || action === 'fire' || action === 'num5') {
          this.setScreen('gameplay');
        }
        return;

      case 'conversations': {
        const list = this._getConversationsList();
        if (action === 'up') s.convCursor = (s.convCursor - 1 + list.length) % list.length;
        else if (action === 'down') s.convCursor = (s.convCursor + 1) % list.length;
        else if (action === 'num7') {
          this.world.gender = this.world.gender === 0 ? 1 : 0;
          this._playSfx(9);
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          const c = list[s.convCursor];
          if (c && this.world.startDiaEncounter(c.diaId, { archetype: 2 + ((c.npcIdx ?? 1) % 5), variant: c.npcIdx ?? 1, name: c.titleEn })) {
            this._playSfx(9);
            s.choiceCursor = 0;
            s.convReplayMode = true;
            this.setScreen('flirt');
          }
        } else if (action === 'rsk') {
          this.setScreen('main_menu');
        }
        return;
      }

      case 'options':
        if (action === 'up') s.optionCursor = (s.optionCursor - 1 + s.optionRows.length) % s.optionRows.length;
        else if (action === 'down') s.optionCursor = (s.optionCursor + 1) % s.optionRows.length;
        else if (action === 'fire' || action === 'lsk' || action === 'left' || action === 'right' || action === 'num5') {
          const row = s.optionRows[s.optionCursor];
          if (row?.id === 'sound') {
            this.toggleSound();
          } else if (row?.id === 'tips') {
            this.toggleTips();
          } else if (row?.id === 'lang') {
            this.toggleLanguage();
          } else if (row?.id === 'reset') {
            this.openConfirm('reset', 'options', () => {
              clearSaveData(undefined, { preserveSettings: true });
              // Ensure settings persist even if legacy clearSaveData wiped the key
              saveGameData({
                hasSave: false,
                soundOn: this.audio.enabled,
                tipsOn: this.tipsOn,
                lang: this.i18n.lang,
                zoomMode: this.zoomMode,
              });
              this.save = loadSaveData();
              this.world.completedDia.clear();
              this.world.level = 0;
              this.world.xp = 0;
              this.world.popularity = 20;
              this.world.chapterIdx = 0;
              if (Array.isArray(this.world.inventory)) this.world.inventory = [];
              if (Array.isArray(this.world.objectives)) this.world.objectives = [];
              if ('unlockedChapterMax' in this.world) this.world.unlockedChapterMax = 0;
              this.setScreen('options');
              const resetRow = this.state.optionRows.find((r) => r.id === 'reset');
              if (resetRow) resetRow.value = this.i18n.t('resetDone');
            });
          }
        } else if (action === 'rsk') {
          const ret = s.optionsInGame ? 'pause' : 'main_menu';
          s.optionsInGame = false;
          this.setScreen(ret);
        }
        return;

      case 'help':
        if (action === 'left' || action === 'up') s.helpPage = (s.helpPage + 4) % 5;
        else if (action === 'right' || action === 'down' || action === 'fire' || action === 'num5') s.helpPage = (s.helpPage + 1) % 5;
        else if (action === 'rsk') {
          this.setScreen(s.helpReturnScreen || 'main_menu');
        }
        return;

      case 'about':
        if (action === 'down') s.aboutScrollY = (s.aboutScrollY + 18) % 420;
        else if (action === 'up') s.aboutScrollY = Math.max(0, s.aboutScrollY - 18);
        else if (action === 'fire' || action === 'rsk' || action === 'num5') this.setScreen('main_menu');
        return;

      case 'confirm': {
        const cm = s.confirmModal;
        if (!cm) {
          this.setScreen('main_menu');
          return;
        }
        if (action === 'left' || action === 'right' || action === 'up' || action === 'down') {
          cm.cursor = cm.cursor === 0 ? 1 : 0;
        } else if (action === 'fire' || action === 'lsk' || action === 'num5') {
          this._playSfx(9);
          const fn = cm.onConfirm;
          const ret = cm.returnScreen || 'main_menu';
          const yes = cm.cursor === 0;
          s.confirmModal = null;
          if (yes && typeof fn === 'function') fn();
          else this.setScreen(ret);
        } else if (action === 'rsk') {
          const ret = cm.returnScreen || 'main_menu';
          s.confirmModal = null;
          this.setScreen(ret);
        }
        return;
      }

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
          this._playSfx(9);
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
    const codeToT9 = {
      Digit2: 'num2', Numpad2: 'num2',
      Digit3: 'num3', Numpad3: 'num3',
      Digit4: 'num4', Numpad4: 'num4',
      Digit5: 'num5', Numpad5: 'num5',
      Digit6: 'num6', Numpad6: 'num6',
      Digit7: 'num7', Numpad7: 'num7',
      Digit8: 'num8', Numpad8: 'num8',
      Digit9: 'num9', Numpad9: 'num9',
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

    const clearHeld = () => {
      this.heldDirs.clear();
      this.state.aboutFastScroll = false;
    };

    window.addEventListener('blur', clearHeld);
    if (typeof document !== 'undefined') {
      document.addEventListener('visibilitychange', () => {
        if (document.hidden) {
          clearHeld();
          this.audio.pause?.();
        } else {
          this.audio.resume?.();
        }
      });
    }

    window.addEventListener('beforeunload', () => {
      if (this.mp?.roomCode) this.mp.leaveRoom({ unloading: true });
    });

    window.addEventListener('keydown', (e) => {
      const ae = document.activeElement;
      const tag = ae?.tagName;
      if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT' || ae?.isContentEditable) return;
      if (this.mpLobbyOpen && e.code !== 'Escape') return;
      if (this.mpLobbyOpen && e.code === 'Escape') {
        this.openMpLobby(false);
        return;
      }

      // Character Name Entry: direct keyboard A-Z + T9 2-9 + Backspace
      if (this.state.screen === 'char_select') {
        if (e.code === 'Backspace') {
          e.preventDefault();
          if (this.state.charSubMode !== 'name') this.state.charSubMode = 'name';
          this._backspaceDraftName();
          return;
        }
        if (this.state.charSubMode === 'name' && (e.code in codeToT9) && !e.repeat) {
          e.preventDefault();
          this.handleKeyAction(codeToT9[e.code]);
          return;
        }
        if (/^Key[A-Z]$/.test(e.code) && !e.ctrlKey && !e.metaKey && !e.altKey) {
          // In gender mode, keep A/D/W/S/Q/E as navigation unless already in name mode
          const navKeys = new Set(['KeyA', 'KeyD', 'KeyW', 'KeyS', 'KeyQ', 'KeyE']);
          if (this.state.charSubMode === 'name' || !navKeys.has(e.code)) {
            e.preventDefault();
            this._handleNameDirectChar(e.key);
            return;
          }
        }
      }

      const dir = codeToDir[e.code];
      if (dir) {
        this.heldDirs.add(dir);
        if (this.state.screen === 'about' && dir === 'down') {
          this.state.aboutFastScroll = true;
        }
      }

      const act = codeToAction[e.code];
      if (act) {
        e.preventDefault();
        // Prevent accidental double-confirmations from key repeat on non-navigation actions
        const isConfirmOrToggle = act === 'fire' || act === 'lsk' || act === 'rsk' || act === 'num5' || act === 'star' || act === 'num7';
        if (e.repeat && isConfirmOrToggle) return;
        this.handleKeyAction(act);
      }
    });

    window.addEventListener('keyup', (e) => {
      const dir = codeToDir[e.code];
      if (dir) {
        this.heldDirs.delete(dir);
        if (dir === 'down') this.state.aboutFastScroll = false;
      }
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

  _hitTestChoice(choices, startY, cw, gx, gy) {
    const s = this.state;
    if (Array.isArray(s.choiceRects) && s.choiceRects.length === choices.length) {
      for (let i = 0; i < s.choiceRects.length; i++) {
        const r = s.choiceRects[i];
        if (r && gx >= r.x && gx <= r.x + r.w && gy >= r.y && gy <= r.y + r.h) {
          return i;
        }
      }
    }
    let y = startY;
    for (let i = 0; i < choices.length; i++) {
      const lines = this.fonts?.small ? this.fonts.small.wrapText(choices[i].text, cw - 28) : [choices[i].text];
      const h = Math.min(3, Math.max(1, lines.length)) * 9 + 6;
      if (gy >= y && gy <= y + h + 3) return i;
      y += h + 3;
    }
    return -1;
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

    if (
      s.screen === 'title' || s.screen === 'splash' ||
      s.screen === 'chapter_intro' || s.screen === 'flirt_result' ||
      s.screen === 'level_up' || s.screen === 'dialogue_box' ||
      s.screen === 'cutscene' || s.screen === 'ending_credits'
    ) {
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
      if (gy <= 140) {
        s.draftGender = gx < cw / 2 ? 0 : 1;
        s.draftName = s.draftGender === 0 ? 'Lena' : 'Ben';
        s.draftNamePristine = true;
        s.charSubMode = 'gender';
      } else {
        s.charSubMode = s.charSubMode === 'name' ? 'gender' : 'name';
      }
      this.markDirty();
      return;
    }

    if (s.screen === 'chapter_select') {
      const row = Math.floor((gy - 32) / 26);
      const idx = s.chapterScroll + row;
      if (row >= 0 && idx >= 0 && idx < CHAPTERS.length) {
        s.chapterCursor = idx;
        this.handleKeyAction('fire');
      }
      return;
    }

    if (s.screen === 'pause') {
      if (gy >= 32 && gy <= 50) {
        const tabIdx = Math.max(0, Math.min(3, Math.floor((gx - 6) / 41)));
        s.pauseTabIdx = tabIdx;
        s.pauseTab = tabIdx;
        s.pauseCursor = 0;
        this.markDirty();
        return;
      }
      if (s.pauseTabIdx === 2) {
        this.handleKeyAction('fire');
      } else if (s.pauseTabIdx === 3) {
        const row = Math.floor((gy - 60) / 22);
        if (row >= 0 && row < s.pauseMenuItems.length) {
          s.pauseCursor = row;
          this.handleKeyAction('fire');
        }
      }
      return;
    }

    if (s.screen === 'conversations') {
      const list = this._getConversationsList();
      const pageStart = Math.floor((s.convCursor | 0) / 6) * 6;
      const row = Math.floor((gy - 36) / 25);
      const idx = pageStart + row;
      if (row >= 0 && row < 6 && idx < list.length) {
        s.convCursor = idx;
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

    if (s.screen === 'yearbook' || s.screen === 'help') {
      this.handleKeyAction(gx < cw / 2 ? 'left' : 'right');
      return;
    }

    if (s.screen === 'minimap') {
      this.handleKeyAction('rsk');
      return;
    }

    if (s.screen === 'about') {
      this.handleKeyAction(gy > ch / 2 ? 'down' : 'up');
      return;
    }

    if (s.screen === 'confirm' && s.confirmModal) {
      s.confirmModal.cursor = gx < cw / 2 ? 0 : 1;
      this.handleKeyAction('fire');
      return;
    }

    if (s.screen === 'flirt') {
      const choices = this.world.activeDiaState?.choices || [];
      if (choices.length > 0 && gy >= 96) {
        const idx = this._hitTestChoice(choices, 100, cw, gx, gy);
        if (idx >= 0) s.choiceCursor = idx;
      }
      this.handleKeyAction('fire');
      return;
    }

    if (s.screen === 'mp_flirt') {
      const choices = s.mpState?.choices || [];
      if (choices.length > 0 && gy >= 98) {
        const idx = this._hitTestChoice(choices, 102, cw, gx, gy);
        if (idx >= 0) s.mpChoiceCursor = idx;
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
          const spawn = this.world.rooms?.has(5)
            ? this.world.findNearestWalkable(5, 220 + idx * 24, 258)
            : { x: 220 + idx * 24, y: 258 };
          return {
            id: s.id,
            seat: s.seat,
            name: s.name,
            avatarId: s.avatarId,
            archetype: av.archetype,
            variant: av.variant,
            roomId: 5,
            x: spawn.x,
            y: spawn.y,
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
    if (this.mpLobbyOpen) {
      this.heldDirs.clear();
      this.state.aboutFastScroll = false;
    }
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
    set('btn-mp-lobby', 'Online 2-4P');
    set('btn-keypad-toggle', vi ? 'Phím ĐT' : 'Keypad');
    set('btn-mp-host', vi ? 'Tạo phòng' : 'Create Room');
    set('btn-mp-join', vi ? 'Vào phòng' : 'Join Room');
    set('btn-mp-copy', 'Copy Link');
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
        avSel.blur();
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
        modeSel.blur();
        this.mp.updateHostSettings({ roomConfig: { mode: modeSel.value } });
      });
    }

    onBtn('btn-mp-chat-send', () => {
      const input = document.getElementById('mp-chat-input');
      if (!input) return;
      if (this.mp.sendChat(input.value)) input.value = '';
    });

    // Virtual mobile phone keypad (D-pad + T9)
    const numToDir = { num2: 'up', num4: 'left', num6: 'right', num8: 'down' };
    document.querySelectorAll('[data-key-action]').forEach((btn) => {
      const act = btn.getAttribute('data-key-action');
      const isDir = act === 'up' || act === 'down' || act === 'left' || act === 'right';
      btn.addEventListener('pointerdown', (e) => {
        e.preventDefault();
        btn.blur();
        const isNameEntry = this.state.screen === 'char_select' && this.state.charSubMode === 'name';
        if (!isNameEntry && act in numToDir) {
          const mapped = numToDir[act];
          this.heldDirs.add(mapped);
          this.handleKeyAction(mapped);
          return;
        }
        if (!isNameEntry && act === 'num5') {
          this.handleKeyAction('fire');
          return;
        }
        if (isDir) this.heldDirs.add(act);
        this.handleKeyAction(act);
      });
      const release = () => {
        if (isDir) this.heldDirs.delete(act);
        if (act in numToDir) this.heldDirs.delete(numToDir[act]);
      };
      btn.addEventListener('pointerup', release);
      btn.addEventListener('pointercancel', release);
      btn.addEventListener('pointerleave', release);
    });
  }

  _applyZoomClass() {
    if (typeof document === 'undefined') return;
    const stage = document.querySelector('.stage');
    if (stage) {
      stage.classList.remove('zoom-sm', 'zoom-md', 'zoom-lg');
      stage.classList.add(`zoom-${this.zoomMode || 'md'}`);
    }
  }

  cycleZoom() {
    const order = ['sm', 'md', 'lg'];
    const cur = order.indexOf(this.zoomMode || 'md');
    this.zoomMode = order[(cur + 1) % order.length];
    this._applyZoomClass();
    this._persistSave(this.save?.hasSave);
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
