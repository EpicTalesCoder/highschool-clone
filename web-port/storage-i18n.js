// Persistent RMS->localStorage state & bilingual VI/EN localization layer
const STORAGE_KEY = 'huhs_save_v1';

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
    chooseChar: 'CHOOSE CHARACTER',
    namePrompt: 'Name',
    charHint: 'Left/Right: Pick   5: Start',
    chapters: 'CHAPTERS',
    options: 'OPTIONS',
    help: 'HELP',
    about: 'ABOUT',
    yearbook: 'YEARBOOK',
    phoneMenu: 'PHONE MENU',
    minimapTitle: 'CAMPUS MAP',
    convReplay: 'CONVERSATIONS',
    talkPrompt: 'Press 5 to Talk',
    attraction: 'Appeal',
    best: 'BEST!',
    good: 'GOOD!',
    bad: 'BAD',
    flirtWin: 'CHARMED!',
    flirtLose: 'TRY AGAIN',
    tabObjectives: 'Goals',
    tabInventory: 'Bag',
    tabMenu: 'Exit',
    emptyInv: 'Bag is empty yet.',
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
    optSound: 'Sound & Music',
    optLang: 'Language',
    optReset: 'Reset Save Data',
    on: 'ON',
    off: 'OFF',
    langName: 'English',
    resetDone: 'Cleared!',
    mpRoom: 'Room',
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
    chooseChar: 'CHỌN NHÂN VẬT',
    namePrompt: 'Tên',
    charHint: 'Trái/Phải: Đổi   5: Bắt đầu',
    chapters: 'CÁC CHƯƠNG',
    options: 'TÙY CHỌN',
    help: 'HƯỚNG DẪN',
    about: 'THÔNG TIN',
    yearbook: 'KỶ YẾU',
    phoneMenu: 'ĐIỆN THOẠI',
    minimapTitle: 'SƠ ĐỒ TRƯỜNG',
    convReplay: 'HỘI THOẠI',
    talkPrompt: 'Nhấn 5 để nói',
    attraction: 'Thiện cảm',
    best: 'TUYỆT!',
    good: 'KHÁ!',
    bad: 'TỆ!',
    flirtWin: 'THÀNH CÔNG!',
    flirtLose: 'THỬ LẠI',
    tabObjectives: 'Mục tiêu',
    tabInventory: 'Túi đồ',
    tabMenu: 'Thoát',
    emptyInv: 'Túi đồ chưa có vật phẩm.',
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
    optSound: 'Âm thanh',
    optLang: 'Ngôn ngữ',
    optReset: 'Xóa dữ liệu lưu',
    on: 'BẬT',
    off: 'TẮT',
    langName: 'Tiếng Việt',
    resetDone: 'Đã xóa!',
    mpRoom: 'Phòng',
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
  'ĐIỆN THOẠI:\nNhấn RSK (phím E) để xem Mục tiêu, Túi đồ và Kỷ yếu.',
  'ONLINE 2-4P:\nBấm nút Chơi Online để tạo phòng HSxxxx hoặc tham gia cùng bạn bè!',
];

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

  t(key) {
    return DICT[this.lang]?.[key] || DICT.en[key] || key;
  }

  helpPageVi(idx) {
    return HELP_VI[idx] || HELP_VI[0];
  }
}

export function loadSaveData(storage = (typeof localStorage !== 'undefined' ? localStorage : null)) {
  const defaults = {
    hasSave: false,
    gender: 0,
    playerName: 'Lena',
    chapterIdx: 0,
    roomId: 5,
    level: 0,
    xp: 0,
    popularity: 20,
    completedDia: [],
    soundOn: true,
    lang: 'en',
  };
  if (!storage) return defaults;
  try {
    const raw = storage.getItem(STORAGE_KEY);
    if (!raw) return defaults;
    const parsed = JSON.parse(raw);
    return {
      ...defaults,
      ...parsed,
      completedDia: Array.isArray(parsed.completedDia) ? parsed.completedDia : [],
    };
  } catch {
    return defaults;
  }
}

export function saveGameData(data, storage = (typeof localStorage !== 'undefined' ? localStorage : null)) {
  if (!storage) return;
  try {
    storage.setItem(STORAGE_KEY, JSON.stringify(data));
  } catch {}
}

export function clearSaveData(storage = (typeof localStorage !== 'undefined' ? localStorage : null)) {
  if (!storage) return;
  try {
    storage.removeItem(STORAGE_KEY);
  } catch {}
}
