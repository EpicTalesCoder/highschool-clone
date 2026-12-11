// Port of a.java:1-54 & f.java:392,4011-4036 (/4 WAV + SMF MIDI player via Web Audio API)
import { parseGameloftPack } from './pack-loader.js';

const BGM_SLOTS = new Set([0, 1, 2, 3]);
const MENU_SCREENS = new Set([
  'title', 'main_menu', 'char_select', 'chapter_select',
  'options', 'help', 'about', 'conversations', 'yearbook', 'ending_credits',
]);

/**
 * Standard MIDI File (SMF Type 0/1) parser producing sorted [tSec, durSec, midiNote, vel, ch, prog] events.
 */
export function parseMidiEvents(bytes) {
  if (!bytes || bytes.length < 14) return { duration: 0, notes: [] };
  if (bytes[0] !== 0x4d || bytes[1] !== 0x54 || bytes[2] !== 0x68 || bytes[3] !== 0x64) {
    return { duration: 0, notes: [] };
  }
  const nTracks = (bytes[10] << 8) | bytes[11];
  const division = (bytes[12] << 8) | bytes[13];
  const ticksPerBeat = (division & 0x8000) === 0 && division > 0 ? division : 480;

  let pos = 8 + (((bytes[4] << 24) | (bytes[5] << 16) | (bytes[6] << 8) | bytes[7]) >>> 0);
  const tempos = [{ tick: 0, usPerBeat: 500000 }];
  const rawNotes = [];
  const chProgram = new Uint8Array(16);

  for (let tr = 0; tr < nTracks && pos + 8 <= bytes.length; tr++) {
    const isMTrk = bytes[pos] === 0x4d && bytes[pos + 1] === 0x54 && bytes[pos + 2] === 0x72 && bytes[pos + 3] === 0x6b;
    const len = ((bytes[pos + 4] << 24) | (bytes[pos + 5] << 16) | (bytes[pos + 6] << 8) | bytes[pos + 7]) >>> 0;
    pos += 8;
    const end = Math.min(bytes.length, pos + len);
    if (!isMTrk) {
      pos = end;
      continue;
    }

    let tick = 0;
    let runningStatus = 0;
    const active = new Map();

    const readVarLen = () => {
      let val = 0;
      let count = 0;
      while (pos < end && count++ < 4) {
        const b = bytes[pos++];
        val = (val << 7) | (b & 0x7f);
        if ((b & 0x80) === 0) break;
      }
      return val;
    };

    const closeNote = (key, endTick) => {
      const start = active.get(key);
      if (!start) return;
      rawNotes.push({
        startTick: start.tick,
        endTick: Math.max(start.tick + 1, endTick),
        note: start.note,
        vel: start.vel,
        ch: start.ch,
        prog: start.prog,
      });
      active.delete(key);
    };

    while (pos < end) {
      tick += readVarLen();
      if (pos >= end) break;
      let status = bytes[pos];
      if (status < 0x80) {
        if (!runningStatus) break;
        status = runningStatus;
      } else {
        pos++;
        if (status < 0xf0) runningStatus = status;
      }

      if (status === 0xff) {
        if (pos >= end) break;
        const metaType = bytes[pos++];
        const mLen = readVarLen();
        if (metaType === 0x51 && mLen === 3 && pos + 3 <= end) {
          const us = (bytes[pos] << 16) | (bytes[pos + 1] << 8) | bytes[pos + 2];
          if (us > 0) tempos.push({ tick, usPerBeat: us });
        }
        pos = Math.min(end, pos + mLen);
      } else if (status === 0xf0 || status === 0xf7) {
        const sLen = readVarLen();
        pos = Math.min(end, pos + sLen);
      } else {
        const type = status & 0xf0;
        const ch = status & 0x0f;
        const d1 = pos < end ? bytes[pos++] : 0;
        const d2 = (type !== 0xc0 && type !== 0xd0 && pos < end) ? bytes[pos++] : 0;

        if (type === 0xc0) {
          chProgram[ch] = d1 & 0x7f;
        } else if (type === 0x90 && d2 > 0) {
          const key = `${ch}:${d1}`;
          if (active.has(key)) closeNote(key, tick);
          active.set(key, { tick, vel: d2, ch, note: d1, prog: chProgram[ch] });
        } else if (type === 0x80 || (type === 0x90 && d2 === 0)) {
          closeNote(`${ch}:${d1}`, tick);
        }
      }
    }

    for (const key of active.keys()) {
      closeNote(key, tick + 1);
    }
    pos = end;
  }

  tempos.sort((a, b) => a.tick - b.tick);
  const tickToSec = (t) => {
    let sec = 0;
    let prevTick = 0;
    let usPerBeat = 500000;
    for (const tm of tempos) {
      if (tm.tick >= t) break;
      sec += ((tm.tick - prevTick) * (usPerBeat / 1_000_000)) / ticksPerBeat;
      prevTick = tm.tick;
      usPerBeat = tm.usPerBeat;
    }
    sec += ((t - prevTick) * (usPerBeat / 1_000_000)) / ticksPerBeat;
    return sec;
  };

  let maxSec = 0;
  const notes = rawNotes
    .map((n) => {
      const t0 = tickToSec(n.startTick);
      const t1 = tickToSec(n.endTick);
      if (t1 > maxSec) maxSec = t1;
      return [t0, Math.max(0.05, t1 - t0), n.note, n.vel, n.ch, n.prog];
    })
    .sort((a, b) => a[0] - b[0]);

  return { duration: maxSec, notes };
}

export class HighschoolAudioEngine {
  constructor() {
    this.ctx = null;
    this.masterGain = null;
    this.enabled = true;
    this.unlocked = false;
    this.paused = false;

    this.tracks = new Map();
    this.wavBuffers = new Map();

    // Separate BGM channel from 1-shot SFX so chimes/fanfares never kill looping music
    this.activeId = -1;
    this.loop = false;
    this.pendingBgm = null;
    this.bgmTimer = null;
    this.bgmStartCtxTime = 0;
    this.bgmCursor = 0;
    this.bgmOscs = new Set();

    this.sfxTimers = new Set();
    this.sfxNodes = new Set();
  }

  _canCreateAudioContext() {
    if (typeof window === 'undefined') return false;
    if (this.unlocked) return true;
    // Allow automatic creation only if browser already reports user activation
    return !!(typeof navigator !== 'undefined' && navigator.userActivation?.hasBeenActive);
  }

  _ensureCtx({ allowCreate = false } = {}) {
    if (typeof window === 'undefined') return null;
    const Ctor = window.AudioContext || window.webkitAudioContext;
    if (!Ctor) return null;

    if (!this.ctx) {
      if (!allowCreate && !this._canCreateAudioContext()) return null;
      try {
        this.ctx = new Ctor();
        this.masterGain = this.ctx.createGain();
        this.masterGain.gain.value = this.enabled ? 0.7 : 0;
        this.masterGain.connect(this.ctx.destination);
      } catch {
        this.ctx = null;
        return null;
      }
    }

    if (this.unlocked && this.ctx.state === 'suspended' && !this.paused) {
      this.ctx.resume().catch(() => {});
    }
    return this.ctx;
  }

  /** Must be called inside a user gesture (click/keydown/pointerdown) to satisfy autoplay rules cleanly. */
  unlock() {
    this.unlocked = true;
    const ctx = this._ensureCtx({ allowCreate: true });
    if (!ctx) return;

    const startPending = () => {
      if (this.masterGain) {
        this.masterGain.gain.value = this.enabled ? 0.7 : 0;
      }
      if (this.enabled && !this.paused && this.pendingBgm) {
        const { trackId, loop } = this.pendingBgm;
        this.pendingBgm = null;
        this.playBgm(trackId, loop);
      }
    };

    if (ctx.state === 'suspended') {
      ctx.resume().then(startPending).catch(() => {});
    } else {
      startPending();
    }
  }

  setEnabled(enabled) {
    this.enabled = !!enabled;
    if (this.masterGain && this.ctx) {
      try {
        this.masterGain.gain.setValueAtTime(this.enabled ? 0.7 : 0, this.ctx.currentTime);
      } catch {}
    }
    if (!this.enabled) {
      this._stopBgmNodesOnly();
      this._stopSfxNodes();
    } else if (this.activeId >= 0 && this.loop && !this.paused) {
      const id = this.activeId;
      this.activeId = -1;
      this.playBgm(id, true);
    }
  }

  pause() {
    this.paused = true;
    this._stopBgmNodesOnly();
    this._stopSfxNodes();
    if (this.ctx && this.ctx.state === 'running') {
      this.ctx.suspend().catch(() => {});
    }
  }

  resume() {
    this.paused = false;
    if (!this.unlocked) return;
    if (this.ctx && this.ctx.state === 'suspended') {
      this.ctx.resume().then(() => {
        if (this.enabled && this.activeId >= 0 && this.loop && !this.bgmTimer) {
          const id = this.activeId;
          this.activeId = -1;
          this.playBgm(id, true);
        }
      }).catch(() => {});
    } else if (this.enabled && this.activeId >= 0 && this.loop && !this.bgmTimer) {
      const id = this.activeId;
      this.activeId = -1;
      this.playBgm(id, true);
    }
  }

  /**
   * Port of a.java:9-33 — load WAV and MIDI slots from pack /4.
   */
  loadFromPack(pack4Buffer) {
    const entries = parseGameloftPack(pack4Buffer, null, { stripTypeTag: true });
    for (let i = 0; i < entries.length; i++) {
      const entry = entries[i];
      if (!entry || !entry.data || entry.data.length < 4) continue;
      const b = entry.data;
      if (b[0] === 0x52 && b[1] === 0x49) {
        // RIFF WAV (slot 9)
        this.tracks.set(i, { kind: 'wav', bytes: b });
      } else if (b[0] === 0x4d && b[1] === 0x54) {
        // MThd MIDI (slots 0, 1, 2, 3, 11, 14)
        this.tracks.set(i, { kind: 'midi', seq: parseMidiEvents(b) });
      }
    }
  }

  /**
   * Canonical J2ME BGM track mapping (f.java:392, 4625, 10843, 11123):
   * - Menus / Title / Credits -> 0
   * - Flirt / MP Flirt -> 1
   * - Campus Room 5 -> 3
   * - Other Campus Rooms (1-4, 6-8) -> 2
   */
  getTrackForState(screen, roomId = 5) {
    if (MENU_SCREENS.has(screen)) return 0;
    if (screen === 'flirt' || screen === 'mp_flirt') return 1;
    if (screen === 'gameplay' || screen === 'dialogue_box' || screen === 'cutscene' || screen === 'minimap' || screen === 'pause') {
      return roomId === 5 ? 3 : 2;
    }
    return -1;
  }

  /**
   * Play a track (backward-compatible with a.java:35-44):
   * - BGM slots (0..3) or `loop === true` run on the looping BGM channel.
   * - SFX slots (9, 11, 14, or fallback 4, 5, 8) play non-destructively without killing active BGM.
   */
  async play(trackId, loop = false) {
    if (trackId < 0) return;
    if (loop || BGM_SLOTS.has(trackId)) {
      return this.playBgm(trackId, !!loop);
    }
    return this.playSfx(trackId);
  }

  playBgm(trackId, loop = true) {
    const tr = this.tracks.get(trackId);
    if (!tr) return;

    if (this.activeId === trackId && this.bgmTimer && this.loop === !!loop && !this.pendingBgm) {
      return;
    }

    this.activeId = trackId;
    this.loop = !!loop;

    if (!this.enabled || this.paused) {
      this._stopBgmNodesOnly();
      return;
    }

    const ctx = this._ensureCtx();
    if (!ctx || ctx.state !== 'running') {
      // Defer cleanly until user gesture unlocks AudioContext
      this.pendingBgm = { trackId, loop: !!loop };
      return;
    }

    this.pendingBgm = null;
    this._stopBgmNodesOnly();
    if (tr.kind === 'midi') {
      this._startSequencer(tr.seq, trackId, !!loop);
    } else if (tr.kind === 'wav') {
      this._playWav(trackId, tr.bytes, !!loop, this.bgmOscs);
    }
  }

  async playSfx(trackId) {
    if (!this.enabled || this.paused) return;
    const ctx = this._ensureCtx();
    if (!ctx || ctx.state !== 'running') return;

    // Fallback mapping for empty J2ME slots in /4 (slot 5 win -> 11 fanfare; 4 fail -> soft cue; 8 move -> soft tick)
    let resolvedId = trackId;
    if (!this.tracks.has(resolvedId)) {
      if (resolvedId === 5 && this.tracks.has(11)) {
        resolvedId = 11;
      } else if (resolvedId === 4) {
        this._playToneCue(ctx, [392, 311], 0.09, 0.035);
        return;
      } else if (resolvedId === 8) {
        this._playToneCue(ctx, [660], 0.03, 0.015);
        return;
      } else {
        return;
      }
    }

    const tr = this.tracks.get(resolvedId);
    if (!tr) return;

    if (tr.kind === 'wav') {
      await this._playWav(resolvedId, tr.bytes, false, this.sfxNodes);
      return;
    }

    if (tr.kind === 'midi') {
      this._playOneShotMidi(ctx, tr.seq);
    }
  }

  async _playWav(trackId, bytes, loop, nodeSet) {
    const ctx = this._ensureCtx();
    if (!ctx || ctx.state !== 'running') return;
    try {
      let decoded = this.wavBuffers.get(trackId);
      if (!decoded) {
        const copy = bytes.slice().buffer;
        decoded = await ctx.decodeAudioData(copy);
        this.wavBuffers.set(trackId, decoded);
      }
      if (!this.enabled || this.paused) return;
      const src = ctx.createBufferSource();
      const gain = ctx.createGain();
      gain.gain.value = 0.55;
      src.buffer = decoded;
      src.loop = !!loop;
      src.connect(gain);
      gain.connect(this.masterGain || ctx.destination);
      nodeSet.add(src);
      src.onended = () => nodeSet.delete(src);
      src.start();
    } catch {
      // Ignore headless decode errors
    }
  }

  _playToneCue(ctx, freqs, stepSec, peakGain) {
    if (!ctx || ctx.state !== 'running') return;
    const base = ctx.currentTime + 0.01;
    freqs.forEach((f, idx) => {
      try {
        const t = base + idx * stepSec;
        const osc = ctx.createOscillator();
        const gain = ctx.createGain();
        osc.type = 'triangle';
        osc.frequency.setValueAtTime(f, t);
        gain.gain.setValueAtTime(0.0001, t);
        gain.gain.linearRampToValueAtTime(peakGain, t + 0.01);
        gain.gain.exponentialRampToValueAtTime(0.0001, t + stepSec);
        osc.connect(gain);
        gain.connect(this.masterGain || ctx.destination);
        this.sfxNodes.add(osc);
        osc.onended = () => this.sfxNodes.delete(osc);
        osc.start(t);
        osc.stop(t + stepSec + 0.02);
      } catch {}
    });
  }

  _playOneShotMidi(ctx, seq) {
    if (!ctx || ctx.state !== 'running' || !seq || !seq.notes || seq.notes.length === 0) return;
    const base = ctx.currentTime + 0.015;
    for (const [t0, dur, midi, vel, ch, prog] of seq.notes) {
      this._triggerMidiNote(ctx, base + t0, Math.min(dur, 1.0), midi, vel, ch, prog, this.sfxNodes, 1.35);
    }
  }

  stopBgm() {
    this.activeId = -1;
    this.loop = false;
    this.pendingBgm = null;
    this._stopBgmNodesOnly();
  }

  _stopBgmNodesOnly() {
    if (this.bgmTimer) {
      clearInterval(this.bgmTimer);
      this.bgmTimer = null;
    }
    for (const osc of this.bgmOscs) {
      try { osc.stop(); } catch {}
    }
    this.bgmOscs.clear();
  }

  _stopSfxNodes() {
    for (const t of this.sfxTimers) clearTimeout(t);
    this.sfxTimers.clear();
    for (const node of this.sfxNodes) {
      try { node.stop(); } catch {}
    }
    this.sfxNodes.clear();
  }

  /** Port of a.java:46-52 */
  stop() {
    this.pendingBgm = null;
    this._stopBgmNodesOnly();
    this._stopSfxNodes();
  }

  _startSequencer(seq, trackId, loop) {
    const ctx = this._ensureCtx();
    if (!ctx || ctx.state !== 'running' || !seq || !seq.notes || seq.notes.length === 0) return;

    const notes = seq.notes;
    const loopDur = Math.max(0.8, seq.duration || 4.0);
    this.bgmStartCtxTime = ctx.currentTime + 0.04;
    this.bgmCursor = 0;

    const scheduleAhead = () => {
      if (!this.enabled || this.paused || this.activeId !== trackId || ctx.state !== 'running') return;
      const now = ctx.currentTime;
      const elapsed = now - this.bgmStartCtxTime;
      if (elapsed >= loopDur) {
        if (!loop) {
          this.stopBgm();
          return;
        }
        this.bgmStartCtxTime += Math.floor(elapsed / loopDur) * loopDur;
        this.bgmCursor = 0;
      }

      const windowEnd = (now - this.bgmStartCtxTime) + 0.3;
      while (this.bgmCursor < notes.length) {
        const [t0, dur, midi, vel, ch, prog] = notes[this.bgmCursor];
        if (t0 > windowEnd) break;
        const when = this.bgmStartCtxTime + t0;
        if (when >= now - 0.05) {
          this._triggerMidiNote(ctx, when, Math.min(dur, 1.4), midi, vel, ch, prog, this.bgmOscs, 1.0);
        }
        this.bgmCursor++;
      }
    };

    scheduleAhead();
    this.bgmTimer = setInterval(scheduleAhead, 100);
  }

  _triggerMidiNote(ctx, when, dur, midi, vel, ch, prog = 0, targetSet = this.bgmOscs, gainScale = 1.0) {
    if (ch === 9) return;
    const freq = 440 * Math.pow(2, (midi - 69) / 12);
    if (!Number.isFinite(freq) || freq < 35 || freq > 4500) return;

    try {
      const osc = ctx.createOscillator();
      const gain = ctx.createGain();
      // Subtle timbre mapping by GM program/channel
      if (prog >= 32 && prog <= 39) osc.type = 'triangle';
      else if (prog >= 80 && prog <= 87) osc.type = 'sawtooth';
      else osc.type = ch % 2 === 0 ? 'triangle' : 'sine';

      osc.frequency.setValueAtTime(freq, when);

      const basePeak = Math.min(0.055, ((vel || 64) / 127) * 0.048) * gainScale;
      const peak = Math.max(0.002, Math.min(0.12, basePeak));
      gain.gain.setValueAtTime(0.0001, when);
      gain.gain.linearRampToValueAtTime(peak, when + 0.012);
      gain.gain.exponentialRampToValueAtTime(0.0001, when + Math.max(0.06, dur));

      osc.connect(gain);
      gain.connect(this.masterGain || ctx.destination);
      targetSet.add(osc);
      osc.onended = () => targetSet.delete(osc);
      osc.start(when);
      osc.stop(when + Math.max(0.07, dur) + 0.02);
    } catch {}
  }
}
