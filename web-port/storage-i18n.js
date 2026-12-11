// Persistent RMS->localStorage state, J2ME token expansion & bilingual VI/EN localization layer
const STORAGE_KEY = 'huhs_save_v1';
export const SAVE_SCHEMA_VERSION = 2;

export const ROOM_NAMES_I18N = {
  1: { en: 'Classrooms', vi: 'Phòng học' },
  2: { en: 'Classrooms (Wing B)', vi: 'Dãy phòng B' },
  3: { en: 'Gym', vi: 'Nhà thể chất' },
  4: { en: 'Cafeteria', vi: 'Căn tin' },
  5: { en: 'Campus', vi: 'Sân trường' },
  6: { en: 'Auditorium', vi: 'Hội trường' },
  7: { en: 'Library', vi: 'Thư viện' },
  8: { en: 'Home', vi: 'Nhà riêng' },
};

export const CHAPTER_TITLES_I18N = [
  { id: 11, titleGid: 155, en: 'First Day', vi: 'Ngày đầu nhập học' },
  { id: 12, titleGid: 156, en: 'Makeover', vi: 'Thay đổi diện mạo' },
  { id: 13, titleGid: 157, en: 'Be My Valentine', vi: 'Lời hẹn Valentine' },
  { id: 14, titleGid: 158, en: 'I Heart You', vi: 'Nhịp đập trái tim' },
  { id: 15, titleGid: 159, en: 'V.I.P. List', vi: 'Danh sách V.I.P.' },
  { id: 16, titleGid: 160, en: 'Peer Pressure', vi: 'Áp lực bạn bè' },
  { id: 17, titleGid: 161, en: 'Par-Tay', vi: 'Đêm tiệc tưng bừng' },
  { id: 18, titleGid: 162, en: 'The Aftermath', vi: 'Dư âm sau tiệc' },
  { id: 19, titleGid: 163, en: 'Revenge Strikes', vi: 'Màn đáp trả' },
  { id: 20, titleGid: 164, en: 'Prom Prep', vi: 'Chuẩn bị dạ hội' },
  { id: 21, titleGid: 165, en: 'Starry Night', vi: 'Đêm đầy sao' },
  { id: 22, titleGid: 166, en: 'Boo!', vi: 'Ú òa!' },
];

const DICT = {
  en: {
    press5: 'PRESS 5',
    skSelect: 'SELECT',
    skBack: 'BACK',
    skStart: 'START',
    skPlay: 'PLAY',
    skMap: 'MAP',
    skMenu: 'MENU',
    skNext: 'NEXT',
    skClose: 'CLOSE',
    skResume: 'RESUME',
    skPick: 'PICK',
    skLobby: 'LOBBY',
    skYes: 'YES',
    skNo: 'NO',
    yes: 'YES',
    no: 'NO',
    ok: 'OK',
    cancel: 'CANCEL',
    chooseChar: 'CHOOSE CHARACTER',
    charStepGender: 'Pick Character',
    charStepName: 'Enter Your Name',
    enterName: 'Enter your name:',
    namePrompt: 'Name',
    nameHint: 'Type A-Z or press 2-9 (T9)',
    emptyNameErr: 'Enter at least 1 letter',
    charHint: 'Left/Right: Pick   5: Start',
    chapters: 'CHAPTERS',
    chapterLocked: 'Locked',
    loadingText: 'LOADING...',
    options: 'OPTIONS',
    help: 'HELP',
    about: 'ABOUT',
    yearbook: 'YEARBOOK',
    phoneMenu: 'PHONE MENU',
    minimapTitle: 'CAMPUS MAP',
    convReplay: 'CONVERSATIONS',
    playingAs: 'Playing as',
    press7Change: 'Press 7 to change',
    talkPrompt: 'Press 5 to Talk',
    examinePrompt: 'Press 5 to Check',
    lockedDoor: 'Locked! Need Lv.%s0',
    attraction: 'Appeal',
    best: 'BEST!',
    good: 'GOOD!',
    bad: 'BAD',
    flirtWin: 'CHARMED!',
    flirtLose: 'TRY AGAIN',
    completeFailure: 'COMPLETE FAILURE',
    flirtRetry: 'TRY AGAIN',
    flirtAbort: 'LEAVE',
    bestAnswers: 'Best Answers:',
    goodAnswers: 'Good Answers:',
    badAnswers: 'Bad Answers:',
    levelUp: 'LEVEL UP!',
    levelLabel: 'Level',
    chapterComplete: 'CHAPTER COMPLETE',
    reputationGained: 'REPUTATION GAINED',
    endingTitle: 'GRADUATION REPORT',
    profileLocked: 'Profile Locked',
    tabObjectives: 'Goals',
    tabInventory: 'Bag',
    tabFriends: 'Friends',
    tabOptions: 'Options',
    tabHelp: 'Help',
    tabMainMenu: 'Main',
    tabMenu: 'Exit',
    tabExit: 'Exit',
    emptyInv: 'Bag is empty yet.',
    emptyFriends: 'Talk to classmates to meet friends.',
    emptyObjectives: 'Explore the campus!',
    openYearbookHint: 'Press 5 to view Cast Yearbook',
    returnMenuHint: 'Press 5 for Main Menu',
    aboutBody: 'Rebuild 1:1 from Gameloft J2ME MIDP 2.0 JAR with original BSprite sprites, fonts, audio, tilemaps & /DIA VM.',
    menuNewGame: 'NEW GAME',
    menuContinue: 'CONTINUE',
    menuChapters: 'CHAPTERS',
    menuYearbook: 'YEARBOOK',
    menuConversations: 'CONVERSATIONS',
    menuMultiplayer: 'MULTIPLAYER ONLINE',
    menuOptions: 'OPTIONS',
    menuHelp: 'HELP',
    menuAbout: 'ABOUT',
    menuExit: 'EXIT',
    optSound: 'Sound & Music',
    optTips: 'Tips',
    optLang: 'Language',
    optReset: 'Reset Save Data',
    on: 'ON',
    off: 'OFF',
    langName: 'English',
    resetDone: 'Cleared!',
    confirmSoundTitle: 'SOUND',
    confirmSound: 'Enable sound and music?',
    confirmExitTitle: 'EXIT',
    confirmExit: 'Exit to title screen?',
    confirmMainMenuTitle: 'MAIN MENU',
    confirmMainMenu: 'Return to Main Menu?',
    confirmResetTitle: 'RESET DATA',
    confirmReset: 'Erase all saved progress?',
    confirmNewGameTitle: 'NEW GAME',
    confirmNewGame: 'Start a new game? Current save will be overwritten.',
    mpRoom: 'Room',
    mpLobby: 'Online Lobby',
    flirtShowdown: 'FLIRT',
    matchOver: 'FINISHED',
    timeLeft: 'Time',
    winMsg: 'YOU WIN!',
    loseMsg: 'RANK',
    drawMsg: 'TIE!',
  },
  vi: {
    press5: 'NHẤN 5',
    skSelect: 'CHỌN',
    skBack: 'LUI',
    skStart: 'BẮT ĐẦU',
    skPlay: 'CHƠI',
    skMap: 'BẢN ĐỒ',
    skMenu: 'MENU',
    skNext: 'TIẾP',
    skClose: 'ĐÓNG',
    skResume: 'TIẾP TỤC',
    skPick: 'CHỌN CÂU',
    skLobby: 'PHÒNG',
    skYes: 'CÓ',
    skNo: 'KHÔNG',
    yes: 'CÓ',
    no: 'KHÔNG',
    ok: 'ĐỒNG Ý',
    cancel: 'HỦY',
    chooseChar: 'CHỌN NHÂN VẬT',
    charStepGender: 'Chọn nhân vật',
    charStepName: 'Nhập tên của bạn',
    enterName: 'Nhập tên của bạn:',
    namePrompt: 'Tên',
    nameHint: 'Gõ chữ A-Z hoặc bấm 2-9 (T9)',
    emptyNameErr: 'Hãy nhập ít nhất 1 chữ cái',
    charHint: 'Trái/Phải: Đổi   5: Bắt đầu',
    chapters: 'CÁC CHƯƠNG',
    chapterLocked: 'Đã khóa',
    loadingText: 'ĐANG TẢI...',
    options: 'TÙY CHỌN',
    help: 'HƯỚNG DẪN',
    about: 'THÔNG TIN',
    yearbook: 'KỶ YẾU',
    phoneMenu: 'ĐIỆN THOẠI',
    minimapTitle: 'SƠ ĐỒ TRƯỜNG',
    convReplay: 'HỘI THOẠI',
    playingAs: 'Chơi vai',
    press7Change: 'Nhấn 7 để đổi',
    talkPrompt: 'Nhấn 5 để nói',
    examinePrompt: 'Nhấn 5 để xem',
    lockedDoor: 'Đã khóa! Cần Cấp %s0',
    attraction: 'Thiện cảm',
    best: 'TUYỆT!',
    good: 'KHÁ!',
    bad: 'TỆ!',
    flirtWin: 'THÀNH CÔNG!',
    flirtLose: 'THỬ LẠI',
    completeFailure: 'THẤT BẠI HOÀN TOÀN',
    flirtRetry: 'THỬ LẠI',
    flirtAbort: 'RỜI ĐI',
    bestAnswers: 'Câu hay nhất:',
    goodAnswers: 'Câu khá hay:',
    badAnswers: 'Câu chưa khéo:',
    levelUp: 'THĂNG CẤP!',
    levelLabel: 'Cấp',
    chapterComplete: 'HOÀN THÀNH CHƯƠNG',
    reputationGained: 'DANH TIẾNG ĐẠT ĐƯỢC',
    endingTitle: 'BẢNG ĐIỂM TỔNG KẾT',
    profileLocked: 'Hồ sơ đang khóa',
    tabObjectives: 'Mục tiêu',
    tabInventory: 'Túi đồ',
    tabFriends: 'Bạn bè',
    tabOptions: 'Cài đặt',
    tabHelp: 'Trợ giúp',
    tabMainMenu: 'Menu',
    tabMenu: 'Thoát',
    tabExit: 'Thoát',
    emptyInv: 'Túi đồ chưa có vật phẩm.',
    emptyFriends: 'Hãy trò chuyện để kết bạn mới.',
    emptyObjectives: 'Hãy khám phá khuôn viên trường!',
    openYearbookHint: 'Nhấn 5 mở Kỷ yếu nhân vật',
    returnMenuHint: 'Nhấn 5 về Menu chính',
    aboutBody: 'Tái dựng 1:1 từ bản Gameloft J2ME với sprite BSprite, font bitmap, âm thanh /4, bản đồ & VM /DIA gốc.',
    menuNewGame: 'CHƠI MỚI',
    menuContinue: 'CHƠI TIẾP',
    menuChapters: 'CHỌN CHƯƠNG',
    menuYearbook: 'KỶ YẾU LỚP',
    menuConversations: 'LƯU HỘI THOẠI',
    menuMultiplayer: 'CHƠI ONLINE 2-4P',
    menuOptions: 'TÙY CHỌN',
    menuHelp: 'HƯỚNG DẪN',
    menuAbout: 'GIỚI THIỆU',
    menuExit: 'THOÁT',
    optSound: 'Âm thanh',
    optTips: 'Mẹo hướng dẫn',
    optLang: 'Ngôn ngữ',
    optReset: 'Xóa dữ liệu lưu',
    on: 'BẬT',
    off: 'TẮT',
    langName: 'Tiếng Việt',
    resetDone: 'Đã xóa!',
    confirmSoundTitle: 'ÂM THANH',
    confirmSound: 'Bật âm thanh và nhạc nền?',
    confirmExitTitle: 'THOÁT',
    confirmExit: 'Quay về màn hình tiêu đề?',
    confirmMainMenuTitle: 'MENU CHÍNH',
    confirmMainMenu: 'Quay lại Menu chính?',
    confirmResetTitle: 'XÓA DỮ LIỆU',
    confirmReset: 'Xóa toàn bộ tiến trình đã lưu?',
    confirmNewGameTitle: 'CHƠI MỚI',
    confirmNewGame: 'Chơi lại từ đầu? Dữ liệu cũ sẽ bị ghi đè.',
    mpRoom: 'Phòng',
    mpLobby: 'Phòng Online',
    flirtShowdown: 'TỎ TÌNH',
    matchOver: 'KẾT THÚC',
    timeLeft: 'Còn',
    winMsg: 'BẠN THẮNG!',
    loseMsg: 'HẠNG',
    drawMsg: 'HÒA!',
  },
};

const HELP_VI = [
  'DI CHUYỂN:\nDùng phím mũi tên, WASD hoặc 2/4/6/8 để đi lại trong trường.',
  'TƯƠNG TÁC:\nNhấn 5, Enter hoặc Space để nói chuyện, nhặt đồ và chọn câu trả lời.',
  'BẢN ĐỒ:\nNhấn LSK (phím Q) để mở và đóng sơ đồ trường học.',
  'ĐIỆN THOẠI:\nNhấn RSK (phím E) để xem Mục tiêu, Túi đồ, Bạn bè và Tùy chọn.',
  'ONLINE 2-4P:\nBấm nút Chơi Online để tạo phòng HSxxxx hoặc tham gia cùng bạn bè!',
];

/**
 * Extract inline portrait emote markers `\[a|b|c]` from raw J2ME text (f.java:2775-2801).
 */
export function extractEmoteTags(raw) {
  if (!raw) return [];
  const tags = [];
  const re = /\\\[(\d+)\|(\d+)\|(\d+)\]/g;
  let m;
  while ((m = re.exec(String(raw))) !== null) {
    tags.push({
      bank: Number(m[1]),
      group: Number(m[2]),
      frame: Number(m[3]),
    });
  }
  return tags;
}

/**
 * Remove bitmap font inline styling tokens (`\^`, `\_`, `\0..\9`, `\[...]`) for plain DOM text.
 */
export function stripFormatMarkers(raw) {
  if (!raw) return '';
  return String(raw)
    .replace(/\\\[[^\]]*\]/g, '')
    .replace(/\\[\^_0-9]/g, '')
    .replace(/(^|[^\\])_/g, '$1');
}

/**
 * Complete J2ME string token expander (port of f.java:2661-2801, 14194-14226 & h.java:1349,1679).
 * Expands:
 * - `\%A..\%G` -> numeric counters N[0..6]
 * - `\{female|male}` -> gender branch (0=Lena, 1=Ben)
 * - `%l` / `%b` -> protagonist custom name or Lena / Ben
 * - `%n` -> partner / profile NPC name
 * - `%s0..%s9` -> positional parameter substitution
 * - `\\n` -> newline `\n`
 * - `\[a|b|c]` -> inline emote markers (stripped by default)
 * - bare `_` -> J2ME zero-width line-wrap marker (stripped while keeping `\_` underline toggles)
 */
export function expandGameString(raw, {
  gender = 0,
  playerName = '',
  lenaName = 'Lena',
  benName = 'Ben',
  npcName = '',
  counters = null,
  params = null,
  stripEmoteTags = true,
  stripSoftUnderscore = true,
  stripFormat = false,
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

  // %l / %b / %n names (f.java:2683-2697, EN[1717])
  const activeLena = gender === 0 && playerName ? playerName : lenaName;
  const activeBen = gender === 1 && playerName ? playerName : benName;
  str = str.replace(/%l/g, activeLena).replace(/%b/g, activeBen);
  if (npcName) {
    str = str.replace(/%n/g, npcName);
  }

  // %s0..%s9 substitutions (f.java:14194-14226)
  if (params && params.length > 0) {
    str = str.replace(/%s(\d)/g, (m, d) => {
      const idx = Number(d);
      return idx < params.length ? String(params[idx]) : m;
    });
  }

  // Escaped newline literal `\\n` -> `\n`
  str = str.replace(/\\n/g, '\n');

  // Strip `\[a|b|c]` inline emote tags (f.java:2775-2801)
  if (stripEmoteTags) {
    str = str.replace(/\\\[[^\]]*\]/g, '');
  }

  // Strip bare `_` soft-wrap markers (h.java:1349,1679) while preserving `\_` underline toggles
  if (stripSoftUnderscore) {
    str = str.replace(/(^|[^\\])_/g, '$1');
  }

  if (stripFormat) {
    str = stripFormatMarkers(str);
  }

  return str;
}

export class I18nStore {
  constructor(defaultLang = 'en') {
    this.lang = defaultLang === 'vi' ? 'vi' : 'en';
  }

  setLang(lang) {
    this.lang = lang === 'vi' ? 'vi' : 'en';
  }

  toggleLang() {
    this.lang = this.lang === 'en' ? 'vi' : 'en';
    return this.lang;
  }

  t(key, params = null) {
    let val = DICT[this.lang]?.[key] || DICT.en[key] || key;
    if (params && params.length > 0) {
      val = val.replace(/%s(\d)/g, (m, d) => {
        const idx = Number(d);
        return idx < params.length ? String(params[idx]) : m;
      });
    }
    return val;
  }

  roomName(roomId) {
    const entry = ROOM_NAMES_I18N[roomId];
    if (!entry) return this.lang === 'vi' ? `Phòng ${roomId}` : `Room ${roomId}`;
    return entry[this.lang] || entry.en;
  }

  chapterTitle(idx) {
    const entry = CHAPTER_TITLES_I18N[idx];
    if (!entry) return this.lang === 'vi' ? `Chương ${idx + 1}` : `Chapter ${idx + 1}`;
    return entry[this.lang] || entry.en;
  }

  helpPageVi(idx) {
    return HELP_VI[idx] || HELP_VI[0];
  }
}

export function createDefaultSaveData() {
  return {
    version: SAVE_SCHEMA_VERSION,
    hasSave: false,
    gender: 0,
    playerName: 'Lena',
    chapterIdx: 0,
    unlockedChapterMax: 0,
    completedChapters: [],
    roomId: 5,
    playerX: null,
    playerY: null,
    playerDir: 1,
    level: 0,
    xp: 0,
    popularity: 20,
    completedDia: [],
    objectives: [],
    inventory: [],
    collectedIds: [],
    friends: [],
    counters: new Array(17).fill(0),
    soundOn: true,
    tipsOn: true,
    lang: 'en',
    zoomMode: 'md',
  };
}

function normalizeSaveData(raw) {
  const defaults = createDefaultSaveData();
  if (!raw || typeof raw !== 'object') return defaults;

  const counters = Array.isArray(raw.counters) ? raw.counters.slice(0, 17).map((n) => Number(n) || 0) : [];
  while (counters.length < 17) counters.push(0);

  return {
    ...defaults,
    version: SAVE_SCHEMA_VERSION,
    hasSave: !!raw.hasSave,
    gender: raw.gender === 1 ? 1 : 0,
    playerName: typeof raw.playerName === 'string' && raw.playerName.trim()
      ? raw.playerName.trim().slice(0, 12)
      : (raw.gender === 1 ? 'Ben' : 'Lena'),
    chapterIdx: Math.max(0, (raw.chapterIdx | 0)),
    unlockedChapterMax: Math.max(raw.chapterIdx | 0, raw.unlockedChapterMax | 0),
    completedChapters: Array.isArray(raw.completedChapters) ? raw.completedChapters.slice() : [],
    roomId: Number.isFinite(raw.roomId) ? (raw.roomId | 0) : 5,
    playerX: Number.isFinite(raw.playerX) ? Math.round(raw.playerX) : null,
    playerY: Number.isFinite(raw.playerY) ? Math.round(raw.playerY) : null,
    playerDir: Number.isFinite(raw.playerDir) ? (raw.playerDir & 3) : 1,
    level: Math.max(0, (raw.level | 0)),
    xp: Math.max(0, (raw.xp | 0)),
    popularity: Number.isFinite(raw.popularity) ? Math.max(0, raw.popularity | 0) : 20,
    completedDia: Array.isArray(raw.completedDia) ? raw.completedDia.slice() : [],
    objectives: Array.isArray(raw.objectives) ? raw.objectives.slice() : [],
    inventory: Array.isArray(raw.inventory) ? raw.inventory.slice() : [],
    collectedIds: Array.isArray(raw.collectedIds) ? raw.collectedIds.slice() : [],
    friends: Array.isArray(raw.friends) ? raw.friends.slice() : [],
    counters,
    soundOn: raw.soundOn !== false,
    tipsOn: raw.tipsOn !== false,
    lang: raw.lang === 'vi' ? 'vi' : 'en',
    zoomMode: ['sm', 'md', 'lg'].includes(raw.zoomMode) ? raw.zoomMode : 'md',
  };
}

export function loadSaveData(storage = (typeof localStorage !== 'undefined' ? localStorage : null)) {
  const defaults = createDefaultSaveData();
  if (!storage) return defaults;
  try {
    const raw = storage.getItem(STORAGE_KEY);
    if (!raw) return defaults;
    return normalizeSaveData(JSON.parse(raw));
  } catch {
    return defaults;
  }
}

export function saveGameData(data, storage = (typeof localStorage !== 'undefined' ? localStorage : null)) {
  if (!storage) return;
  try {
    const normalized = normalizeSaveData(data);
    storage.setItem(STORAGE_KEY, JSON.stringify(normalized));
  } catch {}
}

export function clearSaveData(
  storage = (typeof localStorage !== 'undefined' ? localStorage : null),
  { preserveSettings = false } = {},
) {
  if (!storage) return;
  try {
    if (!preserveSettings) {
      storage.removeItem(STORAGE_KEY);
      return;
    }
    const cur = loadSaveData(storage);
    const reset = createDefaultSaveData();
    reset.soundOn = cur.soundOn;
    reset.tipsOn = cur.tipsOn;
    reset.lang = cur.lang;
    reset.zoomMode = cur.zoomMode;
    storage.setItem(STORAGE_KEY, JSON.stringify(reset));
  } catch {}
}
