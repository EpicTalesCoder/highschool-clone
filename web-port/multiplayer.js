// Live 2-4 Player Online Multiplayer + Cross-Network Quad Transport + Synced GameModes
// Transports:
//  1) BroadcastChannel ('hs_mp_v1_<room>')
//  2) Same-Origin /api/mp Serverless Relay (stops cleanly on HTTP 404/405)
//  3) Cloud MQTT-over-WSS (EMQX & HiveMQ over TLS 443)
//  4) Cloud ntfy HTTPS/WSS Relay ('hs-hookups-v1-<room>-<dir>')

const WSS_BROKERS = [
  'wss://broker.emqx.io:8084/mqtt',
  'wss://broker.hivemq.com:8884/mqtt',
];

function isDiscordActivity() {
  if (typeof window === 'undefined' || !window.location) return false;
  const host = window.location.hostname || '';
  return host.endsWith('.discordsays.com') || (window.location.search || '').includes('frame_id=');
}

function getMqttBrokers() {
  if (isDiscordActivity()) {
    const host = window.location.host;
    return [
      `wss://${host}/emqx/mqtt`,
      `wss://${host}/.proxy/emqx/mqtt`,
      `wss://${host}/hivemq/mqtt`,
    ];
  }
  return WSS_BROKERS;
}

function getNtfyEndpoints() {
  if (isDiscordActivity()) {
    const origin = window.location.origin;
    const host = window.location.host;
    return { httpBase: `${origin}/ntfy`, wsBase: `wss://${host}/ntfy` };
  }
  return { httpBase: 'https://ntfy.sh', wsBase: 'wss://ntfy.sh' };
}

export function generateRoomCode() {
  const num = 1000 + Math.floor(Math.random() * 9000);
  return `HS${num}`;
}

export function normalizeRoomCode(raw) {
  return String(raw || '').toUpperCase().replace(/[^A-Z0-9]/g, '').slice(0, 8);
}

export function parseMpUrlParam(searchStr = (typeof window !== 'undefined' ? window.location.search : '')) {
  try {
    const params = new URLSearchParams(searchStr);
    const code = normalizeRoomCode(params.get('mp'));
    return code.length >= 4 ? code : '';
  } catch {
    return '';
  }
}

export function buildInviteUrl(roomCode, loc = (typeof window !== 'undefined' ? window.location : null)) {
  if (!loc) return `?mp=${roomCode}`;
  const url = new URL(loc.href);
  url.searchParams.set('mp', roomCode);
  return url.toString();
}

export function createClientId() {
  return `hs_${Math.random().toString(36).slice(2, 8)}${Date.now().toString(36).slice(-4)}`;
}

// --- Minimal MQTT 3.1.1 Binary Codec ---
export function mqttEncodeRemLen(len) {
  const out = [];
  do {
    let b = len % 128;
    len = Math.floor(len / 128);
    if (len > 0) b |= 0x80;
    out.push(b);
  } while (len > 0);
  return out;
}

export function mqttEncodeStr(str) {
  const bytes = new TextEncoder().encode(str);
  return [(bytes.length >> 8) & 0xff, bytes.length & 0xff, ...bytes];
}

export function mqttConnectPacket(clientId) {
  const vh = [...mqttEncodeStr('MQTT'), 4, 0x02, 0, 45];
  const pl = mqttEncodeStr(clientId);
  return new Uint8Array([0x10, ...mqttEncodeRemLen(vh.length + pl.length), ...vh, ...pl]);
}

export function mqttSubscribePacket(pid, topic) {
  const vh = [(pid >> 8) & 0xff, pid & 0xff];
  const pl = [...mqttEncodeStr(topic), 0];
  return new Uint8Array([0x82, ...mqttEncodeRemLen(vh.length + pl.length), ...vh, ...pl]);
}

export function mqttPublishPacket(topic, text) {
  const t = mqttEncodeStr(topic);
  const p = Array.from(new TextEncoder().encode(text));
  return new Uint8Array([0x30, ...mqttEncodeRemLen(t.length + p.length), ...t, ...p]);
}

class BroadcastTransport {
  constructor(room, onMsg, onReady) {
    this.ch = typeof BroadcastChannel !== 'undefined' ? new BroadcastChannel(`hs_mp_v1_${room}`) : null;
    if (this.ch) {
      this.ch.onmessage = (e) => { if (e.data) onMsg(e.data); };
      this.ch.unref?.();
      onReady?.('bc');
    }
  }
  send(dir, packet) {
    if (this.ch) {
      try { this.ch.postMessage({ dir, packet }); } catch {}
    }
  }
  close() {
    if (this.ch) {
      try { this.ch.close(); } catch {}
      this.ch = null;
    }
  }
}

class HttpApiTransport {
  constructor(room, clientId, listenDir, onMsg, onReady) {
    this.room = room;
    this.clientId = clientId;
    this.listenDir = listenDir;
    this.onMsg = onMsg;
    this.onReady = onReady;
    this.closed = false;
    this.ready = false;
    this.after = 0;
    this.afterSnap = 0;
    this.timer = null;
    this.disabled = false;
  }
  start() {
    if (typeof fetch === 'undefined' || this.closed || typeof window === 'undefined') return;
    if (!window.location?.origin?.startsWith('http')) return;
    const host = window.location.hostname || '';
    if ((host === '127.0.0.1' || host === 'localhost') && !window.__HS_ENABLE_API_MP__) {
      this.disabled = true;
      return;
    }
    const poll = async () => {
      if (this.closed || this.disabled) return;
      let delayMs = 240;
      try {
        const q = `room=${encodeURIComponent(this.room)}&dir=${this.listenDir}&after=${this.after}&afterSnap=${this.afterSnap}&from=${encodeURIComponent(this.clientId)}`;
        const res = await fetch(`/api/mp?${q}`, { cache: 'no-store' });
        if (res.status === 404 || res.status === 405 || res.status === 501) {
          this.disabled = true;
          return;
        }
        if (res.ok) {
          if (!this.ready) {
            this.ready = true;
            this.onReady?.('http');
          }
          const data = await res.json();
          const list = Array.isArray(data.msgs) ? data.msgs : (Array.isArray(data.packets) ? data.packets : []);
          if (typeof data.seq === 'number' && data.seq > this.after) this.after = data.seq;
          for (const item of list) {
            if (item?.seq && item.seq > this.after) this.after = item.seq;
            this.onMsg({ dir: this.listenDir, packet: item?.packet ?? item });
          }
          const snapObj = data.snap?.packet ?? data.snap;
          if (snapObj && (data.snapSeq || 0) > this.afterSnap) {
            this.afterSnap = data.snapSeq;
            this.onMsg({ dir: 'h2c', packet: snapObj });
          }
          delayMs = snapObj ? 160 : 220;
        } else {
          delayMs = 1500;
        }
      } catch {
        delayMs = 1200;
      }
      if (!this.closed && !this.disabled) this.timer = setTimeout(poll, delayMs);
    };
    this.timer = setTimeout(poll, 45);
  }
  async send(dir, packet, { keepalive = false } = {}) {
    if (typeof fetch === 'undefined' || this.disabled || this.closed || !this.ready || typeof window === 'undefined') return;
    if (!window.location?.origin?.startsWith('http')) return;
    const body = JSON.stringify({ room: this.room, dir, from: this.clientId, packet });
    if (keepalive && typeof navigator !== 'undefined' && typeof navigator.sendBeacon === 'function') {
      try { navigator.sendBeacon('/api/mp', new Blob([body], { type: 'application/json' })); } catch {}
    }
    try {
      const res = await fetch('/api/mp', {
        method: 'POST',
        headers: { 'content-type': 'application/json' },
        body,
        keepalive: !!keepalive,
      });
      if (res.status === 404 || res.status === 405 || res.status === 501) this.disabled = true;
    } catch {}
  }
  close() {
    this.closed = true;
    this.ready = false;
    if (this.timer) clearTimeout(this.timer);
  }
}

class MqttSingleBroker {
  constructor(url, subTopic, pubTopic, listenDir, { onReady, onMsg } = {}) {
    this.url = url;
    this.subTopic = subTopic;
    this.pubTopic = pubTopic;
    this.listenDir = listenDir;
    this.onReady = onReady;
    this.onMsg = onMsg;
    this.ws = null;
    this.ready = false;
    this.closed = false;
    this.pingTimer = null;
    this.retryTimer = null;
    this._decoder = typeof TextDecoder !== 'undefined' ? new TextDecoder() : null;
    this._connect();
  }
  _connect() {
    if (this.closed || typeof WebSocket === 'undefined') return;
    this.ready = false;
    let ws;
    try {
      ws = new WebSocket(this.url, 'mqtt');
      ws.binaryType = 'arraybuffer';
    } catch {
      this._scheduleRetry();
      return;
    }
    this.ws = ws;
    const mqttCid = `hs_${Math.random().toString(36).slice(2, 10)}_${Date.now().toString(36).slice(-4)}`;
    ws.onopen = () => {
      if (this.closed || this.ws !== ws) return;
      try { ws.send(mqttConnectPacket(mqttCid)); } catch {}
    };
    ws.onmessage = (ev) => {
      if (this.closed || this.ws !== ws || !this._decoder) return;
      const u8 = ev.data instanceof ArrayBuffer ? new Uint8Array(ev.data) : null;
      if (!u8 || u8.length < 2) return;
      let offset = 0;
      while (offset + 2 <= u8.length) {
        const header = u8[offset];
        const pktType = header >> 4;
        let mult = 1, rem = 0, idx = offset + 1, lenDone = false;
        while (idx < u8.length) {
          const b = u8[idx++];
          rem += (b & 127) * mult;
          if ((b & 128) === 0) { lenDone = true; break; }
          mult *= 128;
        }
        if (!lenDone || idx + rem > u8.length) break;
        if (pktType === 2) {
          try { ws.send(mqttSubscribePacket(1, this.subTopic)); } catch {}
        } else if (pktType === 9) {
          if (!this.ready) {
            this.ready = true;
            this._startPing();
            this.onReady?.();
          }
        } else if (pktType === 3) {
          const tLen = (u8[idx] << 8) | u8[idx + 1];
          const qos = (header >> 1) & 3;
          const pStart = idx + 2 + tLen + (qos > 0 ? 2 : 0);
          const pEnd = idx + rem;
          if (pStart <= pEnd) {
            const text = this._decoder.decode(u8.subarray(pStart, pEnd));
            try { this.onMsg?.({ dir: this.listenDir, packet: JSON.parse(text) }); } catch {}
          }
        }
        offset = idx + rem;
      }
    };
    ws.onerror = () => {};
    ws.onclose = () => {
      this._stopPing();
      this.ready = false;
      if (!this.closed && this.ws === ws) this._scheduleRetry();
    };
  }
  _startPing() {
    this._stopPing();
    this.pingTimer = setInterval(() => {
      if (this.ws && this.ws.readyState === WebSocket.OPEN) {
        try { this.ws.send(new Uint8Array([0xc0, 0x00])); } catch {}
      }
    }, 20000);
  }
  _stopPing() {
    if (this.pingTimer) { clearInterval(this.pingTimer); this.pingTimer = null; }
  }
  _scheduleRetry() {
    if (this.closed) return;
    if (this.retryTimer) clearTimeout(this.retryTimer);
    this.retryTimer = setTimeout(() => this._connect(), 2600);
  }
  send(text) {
    if (!this.ready || !this.ws || this.ws.readyState !== WebSocket.OPEN) return false;
    try { this.ws.send(mqttPublishPacket(this.pubTopic, text)); return true; } catch { return false; }
  }
  close() {
    this.closed = true;
    this.ready = false;
    this._stopPing();
    if (this.retryTimer) { clearTimeout(this.retryTimer); this.retryTimer = null; }
    try {
      if (this.ws && this.ws.readyState === WebSocket.OPEN) this.ws.send(new Uint8Array([0xe0, 0x00]));
      this.ws?.close();
    } catch {}
    this.ws = null;
  }
}

class MqttWssRelay {
  constructor(roomCode, listenDir, onMsg, onReady) {
    const pubDir = listenDir === 'c2h' ? 'h2c' : 'c2h';
    const subTopic = `hs/mp/v2/${roomCode}/${listenDir}`;
    const pubTopic = `hs/mp/v2/${roomCode}/${pubDir}`;
    this.pubDir = pubDir;
    this.ready = false;
    this.brokers = [];
    if (typeof WebSocket === 'undefined' || typeof window === 'undefined') return;
    this.brokers = getMqttBrokers().map((url) => new MqttSingleBroker(url, subTopic, pubTopic, listenDir, {
      onReady: () => { if (!this.ready) { this.ready = true; onReady?.('wss'); } },
      onMsg,
    }));
  }
  send(dir, packet) {
    if (!this.brokers.length || dir !== this.pubDir) return false;
    const text = JSON.stringify(packet);
    let sent = false;
    for (const b of this.brokers) if (b.send(text)) sent = true;
    return sent;
  }
  close() {
    this.ready = false;
    for (const b of this.brokers) b.close();
    this.brokers = [];
  }
}

class NtfyHttpsRelay {
  constructor(roomCode, listenDir, onMsg, onReady) {
    this.listenDir = listenDir;
    this.pubDir = listenDir === 'c2h' ? 'h2c' : 'c2h';
    this.subTopic = `hs-hookups-v1-${roomCode}-${listenDir}`;
    this.pubTopic = `hs-hookups-v1-${roomCode}-${this.pubDir}`;
    this.onMsg = onMsg;
    this.onReady = onReady;
    this.endpoints = getNtfyEndpoints();
    this.ws = null;
    this.ready = false;
    this.closed = false;
    this.retryTimer = null;
    if (typeof WebSocket !== 'undefined' && typeof window !== 'undefined' && window.location?.origin?.startsWith('http')) {
      this._connect();
    }
  }
  _connect() {
    if (this.closed || typeof WebSocket === 'undefined') return;
    this.ready = false;
    let ws;
    try { ws = new WebSocket(`${this.endpoints.wsBase}/${encodeURIComponent(this.subTopic)}/ws`); } catch {
      this._scheduleRetry();
      return;
    }
    this.ws = ws;
    ws.onopen = () => {
      if (this.closed || this.ws !== ws) return;
      this.ready = true;
      this.onReady?.('ntfy');
    };
    ws.onmessage = (ev) => {
      if (this.closed || this.ws !== ws) return;
      try {
        const frame = JSON.parse(String(ev.data || ''));
        if (frame?.event === 'message' && typeof frame.message === 'string') {
          this.onMsg?.({ dir: this.listenDir, packet: JSON.parse(frame.message) });
        }
      } catch {}
    };
    ws.onerror = () => {};
    ws.onclose = () => {
      this.ready = false;
      if (!this.closed && this.ws === ws) this._scheduleRetry();
    };
  }
  _scheduleRetry() {
    if (this.closed) return;
    if (this.retryTimer) clearTimeout(this.retryTimer);
    this.retryTimer = setTimeout(() => this._connect(), 3000);
  }
  send(dir, packet, { keepalive = false } = {}) {
    if (this.closed || dir !== this.pubDir || typeof fetch === 'undefined' || !this.ready) return false;
    try {
      fetch(`${this.endpoints.httpBase}/${encodeURIComponent(this.pubTopic)}`, {
        method: 'POST',
        body: JSON.stringify(packet),
        keepalive: !!keepalive,
      }).catch(() => {});
      return true;
    } catch { return false; }
  }
  close() {
    this.closed = true;
    this.ready = false;
    if (this.retryTimer) { clearTimeout(this.retryTimer); this.retryTimer = null; }
    try { this.ws?.close(); } catch {}
    this.ws = null;
  }
}

// Inline Blob Web Worker ticker so Host continues running even when tab is backgrounded
export function startHostBlobWorker(onTick, intervalMs = 150) {
  if (typeof Worker === 'undefined' || typeof Blob === 'undefined') {
    const id = setInterval(onTick, intervalMs);
    return () => clearInterval(id);
  }
  try {
    const code = `setInterval(() => postMessage(1), ${Math.max(40, intervalMs | 0)});`;
    const blob = new Blob([code], { type: 'application/javascript' });
    const url = URL.createObjectURL(blob);
    const worker = new Worker(url);
    worker.onmessage = () => onTick();
    return () => {
      try { worker.terminate(); } catch {}
      try { URL.revokeObjectURL(url); } catch {}
    };
  } catch {
    const id = setInterval(onTick, intervalMs);
    return () => clearInterval(id);
  }
}

export class MultiplayerClient {
  constructor({
    onRoomUpdate,
    onGameState,
    onAction,
    onChatMessage,
    onTransportChange,
    onError,
    onPlayerLeft,
    onRoomClosed,
    peerTimeoutMs = 12000,
    hostTimeoutMs = 14000,
    heartbeatIntervalMs = 2500,
  } = {}) {
    this.clientId = createClientId();
    this.roomCode = '';
    this.isHost = false;
    this.playerName = 'Player';
    this.avatarId = 0; // 0=Lena, 1=Ben, 2=Chloe, 3=Carter, 4=Ty

    this.onRoomUpdate = onRoomUpdate || (() => {});
    this.onGameState = onGameState || (() => {});
    this.onAction = onAction || (() => {});
    this.onChatMessage = onChatMessage || (() => {});
    this.onTransportChange = onTransportChange || (() => {});
    this.onError = onError || (() => {});
    this.onPlayerLeft = onPlayerLeft || (() => {});
    this.onRoomClosed = onRoomClosed || (() => {});

    this.peerTimeoutMs = peerTimeoutMs;
    this.hostTimeoutMs = hostTimeoutMs;
    this.heartbeatIntervalMs = heartbeatIntervalMs;

    this.seats = [null, null, null, null];
    this.roomConfig = {
      mode: 'flirt', // 'flirt' | 'roam'
      totalRounds: 5,
    };
    this.inMatch = false;

    this.seenMsgs = new Set();
    this.outSeq = 1;
    this.hostLobbySeq = 0;
    this.hostSnapSeq = 0;
    this.lastLobbySeq = -1;
    this.lastMatchSeq = -1;
    this.lastHostSeen = 0;
    this.activeTransports = new Set();

    this.bc = null;
    this.http = null;
    this.mqtt = null;
    this.ntfy = null;
    this.heartbeatTimer = null;
    this.presenceTimer = null;
  }

  _resetRoomState() {
    this.seats = [null, null, null, null];
    this.inMatch = false;
    this.seenMsgs.clear();
    this.hostLobbySeq = 0;
    this.hostSnapSeq = 0;
    this.lastLobbySeq = -1;
    this.lastMatchSeq = -1;
    this.lastHostSeen = 0;
  }

  hostRoom(playerName, avatarId = 0) {
    this.leaveRoom({ silent: true });
    this.roomCode = generateRoomCode();
    this.isHost = true;
    this.playerName = String(playerName || 'Host').slice(0, 14);
    this.avatarId = Number.isFinite(Number(avatarId)) ? Number(avatarId) : 0;
    this._resetRoomState();
    this.seats[0] = {
      id: this.clientId,
      name: this.playerName,
      seat: 0,
      avatarId: this.avatarId,
      ready: true,
    };
    this._connectTransports('c2h');
    this._broadcastLobby();

    this.presenceTimer = setInterval(() => {
      if (!this.roomCode || !this.isHost) return;
      const now = Date.now();
      for (let s = 1; s < 4; s++) {
        const seat = this.seats[s];
        if (seat && seat.lastSeen && now - seat.lastSeen > this.peerTimeoutMs) {
          this._removeGuestSeat(s, 'timeout');
        }
      }
      this.broadcastFromHost({ type: 'host_ping', inMatch: this.inMatch, ts: now });
      if (!this.inMatch) this._broadcastLobby();
    }, this.heartbeatIntervalMs);
    this.presenceTimer.unref?.();

    this.onRoomUpdate(this.getRoomSnapshot());
    return this.roomCode;
  }

  joinRoom(code, playerName, avatarId = 1) {
    const clean = normalizeRoomCode(code);
    if (!clean) {
      this.onError('Invalid room code');
      return false;
    }
    this.leaveRoom({ silent: true });
    this.roomCode = clean;
    this.isHost = false;
    this.playerName = String(playerName || 'Guest').slice(0, 14);
    this.avatarId = Number.isFinite(Number(avatarId)) ? Number(avatarId) : 1;
    this._resetRoomState();
    this.lastHostSeen = Date.now();
    this._connectTransports('h2c');

    const sendJoin = () => {
      this.sendToHost({ type: 'join_req', name: this.playerName, avatarId: this.avatarId });
    };
    sendJoin();

    this.heartbeatTimer = setInterval(() => {
      if (!this.roomCode || this.isHost) return;
      if (this.getMySeat() < 0) sendJoin();
    }, 900);
    this.heartbeatTimer.unref?.();

    this.presenceTimer = setInterval(() => {
      if (!this.roomCode || this.isHost) return;
      if (this.getMySeat() >= 0) {
        this.sendToHost({ type: 'ping' });
        if (this.lastHostSeen > 0 && Date.now() - this.lastHostSeen > this.hostTimeoutMs) {
          this.leaveRoom({ silent: true });
          this.onRoomClosed('timeout');
        }
      }
    }, this.heartbeatIntervalMs);
    this.presenceTimer.unref?.();

    this.onRoomUpdate(this.getRoomSnapshot());
    return true;
  }

  updateProfile(playerName, avatarId) {
    if (playerName) this.playerName = String(playerName).slice(0, 14) || this.playerName;
    if (avatarId !== undefined) this.avatarId = Number(avatarId) || 0;
    if (!this.roomCode) return;
    if (this.isHost && this.seats[0]) {
      this.seats[0] = { ...this.seats[0], name: this.playerName, avatarId: this.avatarId };
      this._broadcastLobby();
      this.onRoomUpdate(this.getRoomSnapshot());
    } else if (!this.isHost) {
      this.sendToHost({ type: 'profile_update', name: this.playerName, avatarId: this.avatarId });
    }
  }

  leaveRoom({ unloading = false, silent = false } = {}) {
    if (this.roomCode && !silent) {
      if (this.isHost) {
        this._send('h2c', { type: 'room_closed', from: this.clientId }, { keepalive: true });
      } else {
        this.sendToHost({ type: 'leave', name: this.playerName }, { keepalive: true });
      }
    }
    const oldBc = this.bc, oldHttp = this.http, oldMqtt = this.mqtt, oldNtfy = this.ntfy;
    this.bc = null; this.http = null; this.mqtt = null; this.ntfy = null;
    if (oldHttp) oldHttp.close();
    if (unloading) {
      oldBc?.close(); oldMqtt?.close(); oldNtfy?.close();
    } else if (oldBc || oldMqtt || oldNtfy) {
      const t = setTimeout(() => { oldBc?.close(); oldMqtt?.close(); oldNtfy?.close(); }, 25);
      t.unref?.();
    }
    if (this.heartbeatTimer) { clearInterval(this.heartbeatTimer); this.heartbeatTimer = null; }
    if (this.presenceTimer) { clearInterval(this.presenceTimer); this.presenceTimer = null; }
    this.activeTransports.clear();
    this.roomCode = '';
    this.isHost = false;
    this._resetRoomState();
    this.onTransportChange(this.getTransportSummary());
    this.onRoomUpdate(this.getRoomSnapshot());
  }

  _connectTransports(listenDir) {
    const handler = (ev) => this._handleIncoming(ev);
    const markReady = (kind) => {
      if (!this.activeTransports.has(kind)) {
        this.activeTransports.add(kind);
        this.onTransportChange(this.getTransportSummary());
        if (kind === 'wss' || kind === 'ntfy' || kind === 'http') {
          if (this.isHost && !this.inMatch) this._broadcastLobby();
          else if (!this.isHost && this.getMySeat() < 0) {
            this.sendToHost({ type: 'join_req', name: this.playerName, avatarId: this.avatarId });
          }
        }
      }
    };
    this.bc = new BroadcastTransport(this.roomCode, handler, markReady);
    this.http = new HttpApiTransport(this.roomCode, this.clientId, listenDir, handler, markReady);
    this.http.start();
    this.mqtt = new MqttWssRelay(this.roomCode, listenDir, handler, markReady);
    this.ntfy = new NtfyHttpsRelay(this.roomCode, listenDir, handler, markReady);
    this.onTransportChange(this.getTransportSummary());
  }

  getTransportSummary() {
    const online = this.activeTransports.has('wss') || this.activeTransports.has('ntfy') || this.activeTransports.has('http');
    const channels = [];
    if (this.activeTransports.has('wss')) channels.push('WSS');
    if (this.activeTransports.has('ntfy')) channels.push('HTTPS');
    if (this.activeTransports.has('http')) channels.push('Relay');
    if (this.activeTransports.has('bc')) channels.push('Local');
    return { online, channels, connected: !!this.roomCode };
  }

  _send(dir, packet, opts = {}) {
    if (!this.roomCode) return;
    const seqNum = this.outSeq++;
    const envelope = { ...packet, _mid: `${this.clientId}_${seqNum}`, _from: this.clientId, _seq: seqNum };
    this.bc?.send(dir, envelope);
    this.http?.send(dir, envelope, opts);
    this.mqtt?.send(dir, envelope);
    this.ntfy?.send(dir, envelope, opts);
  }

  sendToHost(packet, opts = {}) {
    this._send('c2h', { ...packet, from: this.clientId }, opts);
  }

  broadcastFromHost(packet, opts = {}) {
    if (!this.isHost) return;
    this._send('h2c', { ...packet, from: this.clientId }, opts);
  }

  sendChat(rawText, isEmote = false) {
    const text = String(rawText || '').trim().slice(0, 80);
    if (!text || !this.roomCode) return false;
    if (this.isHost) {
      const chatPkt = {
        type: 'chat_msg',
        id: `c_${this.clientId}_${this.outSeq}`,
        from: this.clientId,
        seat: 0,
        name: this.playerName,
        avatarId: this.avatarId,
        text,
        isEmote: !!isEmote,
        ts: Date.now(),
      };
      this.onChatMessage(chatPkt);
      this.broadcastFromHost(chatPkt);
      return true;
    }
    this.sendToHost({ type: 'chat_req', text, isEmote: !!isEmote });
    return true;
  }

  _handleIncoming({ dir, packet }) {
    if (!packet || packet.from === this.clientId) return;
    if (packet._mid) {
      if (this.seenMsgs.has(packet._mid)) return;
      this.seenMsgs.add(packet._mid);
      if (this.seenMsgs.size > 500) {
        this.seenMsgs.delete(this.seenMsgs.values().next().value);
      }
    }
    if (this.isHost && dir === 'c2h') this._handleClientPacket(packet);
    else if (!this.isHost && dir === 'h2c') this._handleHostPacket(packet);
  }

  _removeGuestSeat(idx, reason = 'leave') {
    const leaving = this.seats[idx];
    if (!leaving) return;
    this.seats[idx] = null;
    this.broadcastFromHost({ type: 'player_left', seat: idx, name: leaving.name, reason, inMatch: this.inMatch });
    this._broadcastLobby();
    this.onRoomUpdate(this.getRoomSnapshot());
    this.onPlayerLeft({ seat: idx, name: leaving.name, reason, inMatch: this.inMatch });
  }

  _handleClientPacket(pkt) {
    const senderIdx = this.seats.findIndex((s) => s && s.id === pkt.from);
    if (senderIdx > 0 && this.seats[senderIdx]) this.seats[senderIdx].lastSeen = Date.now();

    if (pkt.type === 'join_req') {
      let idx = senderIdx;
      if (idx < 0) {
        if (this.inMatch) {
          this.broadcastFromHost({ type: 'room_in_match', target: pkt.from });
          return;
        }
        idx = this.seats.findIndex((s) => s === null);
      }
      if (idx >= 0) {
        this.seats[idx] = {
          id: pkt.from,
          name: String(pkt.name || `Player ${idx + 1}`).slice(0, 14),
          seat: idx,
          avatarId: Number.isFinite(Number(pkt.avatarId)) ? Number(pkt.avatarId) : idx,
          ready: idx === 0,
          lastSeen: Date.now(),
        };
        this._broadcastLobby();
        this.onRoomUpdate(this.getRoomSnapshot());
      } else {
        this.broadcastFromHost({ type: 'room_full', target: pkt.from });
      }
    } else if (pkt.type === 'leave') {
      if (senderIdx > 0) this._removeGuestSeat(senderIdx, 'leave');
    } else if (pkt.type === 'profile_update') {
      if (senderIdx > 0 && this.seats[senderIdx]) {
        this.seats[senderIdx] = {
          ...this.seats[senderIdx],
          name: pkt.name ? String(pkt.name).slice(0, 14) : this.seats[senderIdx].name,
          avatarId: Number.isFinite(Number(pkt.avatarId)) ? Number(pkt.avatarId) : this.seats[senderIdx].avatarId,
          lastSeen: Date.now(),
        };
        this._broadcastLobby();
        this.onRoomUpdate(this.getRoomSnapshot());
      }
    } else if (pkt.type === 'set_ready') {
      if (senderIdx > 0) {
        this.seats[senderIdx].ready = !!pkt.ready;
        this._broadcastLobby();
        this.onRoomUpdate(this.getRoomSnapshot());
      }
    } else if (pkt.type === 'action') {
      if (senderIdx >= 0) this.onAction({ seat: senderIdx, clientId: pkt.from, action: pkt.action });
    } else if (pkt.type === 'chat_req') {
      const occ = senderIdx >= 0 ? this.seats[senderIdx] : null;
      const text = String(pkt.text || '').trim().slice(0, 80);
      if (!text) return;
      const chatPkt = {
        type: 'chat_msg',
        id: pkt._mid || `c_${pkt.from}_${Date.now()}`,
        from: pkt.from,
        seat: senderIdx >= 0 ? senderIdx : 1,
        name: occ?.name || 'Player',
        avatarId: occ?.avatarId ?? 1,
        text,
        isEmote: !!pkt.isEmote,
        ts: Date.now(),
      };
      this.onChatMessage(chatPkt);
      this.broadcastFromHost(chatPkt);
    }
  }

  _handleHostPacket(pkt) {
    this.lastHostSeen = Date.now();
    if (pkt.type === 'lobby_state') {
      const seq = Number(pkt.lobbySeq ?? 0);
      if (seq > 0 && seq <= this.lastLobbySeq) return;
      if (seq > 0) this.lastLobbySeq = seq;
      this.seats = pkt.seats;
      this.roomConfig = { ...this.roomConfig, ...(pkt.roomConfig || {}) };
      this.inMatch = !!pkt.inMatch;
      this.onRoomUpdate(this.getRoomSnapshot());
    } else if (pkt.type === 'player_left') {
      if (pkt.seat > 0 && pkt.seat < 4) {
        this.seats[pkt.seat] = null;
        this.onRoomUpdate(this.getRoomSnapshot());
      }
      this.onPlayerLeft({ seat: pkt.seat, name: pkt.name, reason: pkt.reason, inMatch: !!pkt.inMatch });
    } else if (pkt.type === 'room_closed') {
      this.leaveRoom({ silent: true });
      this.onRoomClosed('closed');
    } else if (pkt.type === 'room_in_match' && pkt.target === this.clientId) {
      this.onError('Match already in progress');
      this.leaveRoom({ silent: true });
    } else if (pkt.type === 'room_full' && pkt.target === this.clientId) {
      this.onError('Room is full (4 players max)');
      this.leaveRoom({ silent: true });
    } else if (pkt.type === 'match_snap') {
      const seq = Number(pkt.snapSeq ?? 0);
      if (seq > 0 && seq < this.lastMatchSeq) return;
      if (seq > 0) this.lastMatchSeq = seq;
      this.inMatch = true;
      let mySeat = Array.isArray(pkt.seatIds) ? pkt.seatIds.indexOf(this.clientId) : -1;
      if (mySeat < 0) mySeat = this.getMySeat();
      const view = (pkt.views && mySeat >= 0 && pkt.views[mySeat]) ? pkt.views[mySeat] : pkt.state;
      if (view) this.onGameState(view, mySeat);
    } else if (pkt.type === 'chat_msg') {
      this.onChatMessage(pkt);
    }
  }

  _publicSeats() {
    return this.seats.map((s) => {
      if (!s) return null;
      const { lastSeen, ...pub } = s;
      return pub;
    });
  }

  _broadcastLobby() {
    this.hostLobbySeq += 1;
    this.broadcastFromHost({
      type: 'lobby_state',
      lobbySeq: this.hostLobbySeq,
      seats: this._publicSeats(),
      roomConfig: this.roomConfig,
      inMatch: this.inMatch,
    });
  }

  setReady(ready) {
    if (this.isHost) return;
    this.sendToHost({ type: 'set_ready', ready: !!ready });
  }

  updateHostSettings({ roomConfig } = {}) {
    if (!this.isHost) return;
    if (roomConfig) this.roomConfig = { ...this.roomConfig, ...roomConfig };
    this._broadcastLobby();
    this.onRoomUpdate(this.getRoomSnapshot());
  }

  sendMatchAction(action) {
    if (this.isHost) this.onAction({ seat: 0, clientId: this.clientId, action });
    else this.sendToHost({ type: 'action', action });
  }

  broadcastMatchSnapshot(packForSeat) {
    if (!this.isHost) return;
    this.inMatch = true;
    this.hostSnapSeq += 1;
    const views = {};
    const seatIds = [null, null, null, null];
    for (let s = 0; s < 4; s++) {
      if (this.seats[s]) {
        seatIds[s] = this.seats[s].id;
        views[s] = typeof packForSeat === 'function' ? packForSeat(s, this.seats[s]) : packForSeat;
      }
    }
    this.broadcastFromHost({
      type: 'match_snap',
      snapSeq: this.hostSnapSeq,
      seatIds,
      views,
    });
  }

  getMySeat() {
    return this.seats.findIndex((s) => s && s.id === this.clientId);
  }

  getConnectedCount() {
    return this.seats.filter(Boolean).length;
  }

  getRoomSnapshot() {
    return {
      connected: !!this.roomCode,
      roomCode: this.roomCode,
      isHost: this.isHost,
      mySeat: this.getMySeat(),
      myId: this.clientId,
      seats: this._publicSeats(),
      roomConfig: { ...this.roomConfig },
      inMatch: this.inMatch,
      transport: this.getTransportSummary(),
    };
  }
}

/** Avatar presets backed by real CHARACTERS[2..6] BSprites & variants */
export const MP_AVATARS = [
  { id: 0, label: 'Lena', archetype: 3, variant: 0 },
  { id: 1, label: 'Ben', archetype: 2, variant: 0 },
  { id: 2, label: 'Chloe', archetype: 3, variant: 2 },
  { id: 3, label: 'Carter', archetype: 2, variant: 3 },
  { id: 4, label: 'Ty', archetype: 5, variant: 1 },
  { id: 5, label: 'Emma', archetype: 4, variant: 0 },
];
