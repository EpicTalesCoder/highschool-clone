// Port of a.java:1-54 (/4 WAV + SMF MIDI player via Web Audio API)
import { parseGameloftPack } from './pack-loader.js';

/**
 * Minimal Standard MIDI File (SMF Type 0/1) parser producing sorted [tSec, durSec, midiNote, vel, ch] events.
 */
export function parseMidiEvents(bytes) {
  if (!bytes || bytes.length < 14) return { duration: 0, notes: [] };
  if (bytes[0] !== 0x4d || bytes[1] !== 0x54 || bytes[2] !== 0x68 || bytes[3] !== 0x64) {
    return { duration: 0, notes: [] };
  }
  const nTracks = (bytes[10] << 8) | bytes[11];
  const division = (bytes[12] << 8) | bytes[13];
  const ticksPerBeat = division > 0 ? division : 480;

  let pos = 8 + ((bytes[4] << 24) | (bytes[5] << 16) | (bytes[6] << 8) | bytes[7]);
  const tempos = [{ tick: 0, usPerBeat: 500000 }];
  const rawNotes = [];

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
      while (pos < end) {
        const b = bytes[pos++];
        val = (val << 7) | (b & 0x7f);
        if ((b & 0x80) === 0) break;
      }
      return val;
    };

    while (pos < end) {
      tick += readVarLen();
      if (pos >= end) break;
      let status = bytes[pos];
      if (status < 0x80) {
        status = runningStatus;
      } else {
        pos++;
        if (status < 0xf0) runningStatus = status;
      }

      if (status === 0xff) {
        const metaType = bytes[pos++];
        const mLen = readVarLen();
        if (metaType === 0x51 && mLen === 3 && pos + 3 <= end) {
          const us = (bytes[pos] << 16) | (bytes[pos + 1] << 8) | bytes[pos + 2];
          tempos.push({ tick, usPerBeat: us });
        }
        pos += mLen;
      } else if (status === 0xf0 || status === 0xf7) {
        const sLen = readVarLen();
        pos += sLen;
      } else {
        const type = status & 0xf0;
        const ch = status & 0x0f;
        const d1 = pos < end ? bytes[pos++] : 0;
        const d2 = (type !== 0xc0 && type !== 0xd0 && pos < end) ? bytes[pos++] : 0;

        if (type === 0x90 && d2 > 0) {
          active.set(`${ch}:${d1}`, { tick, vel: d2, ch, note: d1 });
        } else if (type === 0x80 || (type === 0x90 && d2 === 0)) {
          const key = `${ch}:${d1}`;
          const start = active.get(key);
          if (start) {
            rawNotes.push({
              startTick: start.tick,
              endTick: Math.max(start.tick + 1, tick),
              note: d1,
              vel: start.vel,
              ch,
            });
            active.delete(key);
          }
        }
      }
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
      return [t0, Math.max(0.05, t1 - t0), n.note, n.vel, n.ch];
    })
    .sort((a, b) => a[0] - b[0]);

  return { duration: maxSec, notes };
}

export class HighschoolAudioEngine {
  constructor() {
    this.ctx = null;
    this.enabled = true;
    this.tracks = new Map();
    this.wavBuffers = new Map();
    this.activeId = -1;
    this.loop = false;
    this.bgmTimer = null;
    this.bgmStartCtxTime = 0;
    this.bgmCursor = 0;
    this.activeOscs = new Set();
  }

  _ensureCtx() {
    if (typeof window === 'undefined') return null;
    const Ctor = window.AudioContext || window.webkitAudioContext;
    if (!Ctor) return null;
    if (!this.ctx) this.ctx = new Ctor();
    if (this.ctx.state === 'suspended') {
      this.ctx.resume().catch(() => {});
    }
    return this.ctx;
  }

  unlock() {
    this._ensureCtx();
  }

  setEnabled(enabled) {
    this.enabled = !!enabled;
    if (!this.enabled) {
      this.stop();
    } else if (this.activeId >= 0 && this.loop) {
      const id = this.activeId;
      this.activeId = -1;
      this.play(id, true);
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
   * Port of a.java:35-44 — play trackId (loop for BGM slots, 1-shot for chimes/SFX).
   */
  async play(trackId, loop = false) {
    const tr = this.tracks.get(trackId);
    if (!tr || !this.enabled) {
      if (loop) {
        this.activeId = trackId;
        this.loop = true;
      }
      return;
    }

    if (tr.kind === 'wav') {
      const ctx = this._ensureCtx();
      if (!ctx) return;
      try {
        let decoded = this.wavBuffers.get(trackId);
        if (!decoded) {
          const copy = tr.bytes.slice().buffer;
          decoded = await ctx.decodeAudioData(copy);
          this.wavBuffers.set(trackId, decoded);
        }
        const src = ctx.createBufferSource();
        const gain = ctx.createGain();
        gain.gain.value = 0.5;
        src.buffer = decoded;
        src.loop = !!loop;
        src.connect(gain);
        gain.connect(ctx.destination);
        src.start();
      } catch {
        // Ignore headless decode errors
      }
      return;
    }

    if (tr.kind === 'midi') {
      if (this.activeId === trackId && this.bgmTimer && loop) return;
      this.stop();
      this.activeId = trackId;
      this.loop = !!loop;
      this._startSequencer(tr.seq, trackId, loop);
    }
  }

  /** Port of a.java:46-52 */
  stop() {
    if (this.bgmTimer) {
      clearInterval(this.bgmTimer);
      this.bgmTimer = null;
    }
    for (const osc of this.activeOscs) {
      try { osc.stop(); } catch {}
    }
    this.activeOscs.clear();
  }

  _startSequencer(seq, trackId, loop) {
    const ctx = this._ensureCtx();
    if (!ctx || !seq || !seq.notes || seq.notes.length === 0) return;

    const notes = seq.notes;
    const loopDur = Math.max(0.8, seq.duration || 4.0);
    this.bgmStartCtxTime = ctx.currentTime + 0.04;
    this.bgmCursor = 0;

    const scheduleAhead = () => {
      if (!this.enabled || this.activeId !== trackId) return;
      const now = ctx.currentTime;
      const elapsed = now - this.bgmStartCtxTime;
      if (elapsed >= loopDur) {
        if (!loop) {
          this.stop();
          return;
        }
        this.bgmStartCtxTime += Math.floor(elapsed / loopDur) * loopDur;
        this.bgmCursor = 0;
      }

      const windowEnd = (now - this.bgmStartCtxTime) + 0.3;
      while (this.bgmCursor < notes.length) {
        const [t0, dur, midi, vel, ch] = notes[this.bgmCursor];
        if (t0 > windowEnd) break;
        const when = this.bgmStartCtxTime + t0;
        if (when >= now - 0.05) {
          this._triggerMidiNote(ctx, when, Math.min(dur, 1.4), midi, vel, ch);
        }
        this.bgmCursor++;
      }
    };

    scheduleAhead();
    this.bgmTimer = setInterval(scheduleAhead, 100);
  }

  _triggerMidiNote(ctx, when, dur, midi, vel, ch) {
    if (ch === 9) return;
    const freq = 440 * Math.pow(2, (midi - 69) / 12);
    if (!Number.isFinite(freq) || freq < 35 || freq > 4500) return;

    const osc = ctx.createOscillator();
    const gain = ctx.createGain();
    osc.type = ch % 2 === 0 ? 'triangle' : 'sine';
    osc.frequency.setValueAtTime(freq, when);

    const peak = Math.min(0.055, ((vel || 64) / 127) * 0.048);
    gain.gain.setValueAtTime(0.0001, when);
    gain.gain.linearRampToValueAtTime(peak, when + 0.012);
    gain.gain.exponentialRampToValueAtTime(0.0001, when + Math.max(0.06, dur));

    osc.connect(gain);
    gain.connect(ctx.destination);
    this.activeOscs.add(osc);
    osc.onended = () => this.activeOscs.delete(osc);
    osc.start(when);
    osc.stop(when + Math.max(0.07, dur) + 0.02);
  }
}
