// Port of e.java, i.java, j.java, m.java, n.java & f.java:4873-5094 (/DIA persuasion & dialogue VM)
import { u8, s16LE, s32LE } from './midp-graphics.js';
import { parseGameloftPack } from './pack-loader.js';

const VAL_TRUE = 1;
const VAL_FALSE = 0;

/**
 * Stack-based expression VM (port of i.java:1-418)
 */
class ExprNode {
  constructor(owner) {
    this.owner = owner;
    this.opcodes = null;
    this.execMode = false;
    this._fnReturn = 0;
  }

  static readArray(reader, owner) {
    const count = reader.readU8();
    if (count <= 0) return null;
    const arr = new Array(count);
    for (let i = 0; i < count; i++) {
      const node = new ExprNode(owner);
      const len = reader.readS16();
      if (len > 0) {
        node.opcodes = new Int32Array(len);
        for (let k = 0; k < len; k++) {
          node.opcodes[k] = reader.readS32();
        }
      }
      arr[i] = node;
    }
    return arr;
  }

  static evalAllFalse(arr) {
    if (!arr) return true;
    let ok = true;
    for (let i = 0; i < arr.length; i++) {
      ok = arr[i].eval(false) && ok;
    }
    return ok;
  }

  static evalAllTrue(arr) {
    if (!arr) return true;
    let ok = true;
    for (let i = 0; i < arr.length; i++) {
      ok = arr[i].eval(true) && ok;
    }
    return ok;
  }

  static _isOp(v) {
    return (v & 0x40000000) !== 0;
  }

  static _isFn(v) {
    return (v & 0x60000000) === 0x60000000;
  }

  static _isVar(v) {
    return (v & 0x20000000) !== 0;
  }

  static _isIntType(v) {
    return (v & 0x10000000) !== 0;
  }

  static _decodeVal(v) {
    if ((v & 0x40000000) !== 0) return v & 0xffff;
    return (v & -2147483648) !== 0 ? (v | 0x70000000) : (v & ~0x70000000);
  }

  static _encodeInt(v) {
    return (v & ~0x70000000) | 0x10000000;
  }

  eval(execSideEffects) {
    if (!this.opcodes) return true;
    this.execMode = execSideEffects;
    const stack = [];
    for (let idx = 0; idx < this.opcodes.length; idx++) {
      const code = this.opcodes[idx];
      if (ExprNode._isOp(code)) {
        if (ExprNode._isFn(code)) {
          stack.push(this._execFn(code, stack));
        } else {
          const op = ExprNode._decodeVal(code);
          if (op === 5 || op === 30 || op === 23 || op === 25) {
            stack.push(this._unaryOp(op, stack));
          } else if (op === 16) {
            stack.push(this._ternaryOp(stack));
          } else {
            stack.push(this._binaryOp(op, stack));
          }
        }
      } else {
        stack.push(code);
      }
    }
    if (stack.length !== 1) return true;
    const top = stack[0];
    if (top !== VAL_TRUE && top !== VAL_FALSE) return true;
    return top === VAL_TRUE;
  }

  _readOperand(v) {
    if (!ExprNode._isVar(v)) return ExprNode._decodeVal(v);
    if (!ExprNode._isIntType(v)) return this.owner.getBoolVar(ExprNode._decodeVal(v)) ? 1 : 0;
    return this.owner.getIntVar(ExprNode._decodeVal(v));
  }

  _writeVar(v, val) {
    const slot = ExprNode._decodeVal(v);
    if (!ExprNode._isIntType(v)) {
      if (this.execMode) this.owner.setBoolVar(slot, val !== 0);
      return val !== 0 ? VAL_TRUE : VAL_FALSE;
    }
    if (this.execMode) this.owner.setIntVar(slot, val | 0);
    return ExprNode._encodeInt(val | 0);
  }

  _binaryOp(op, stack) {
    const rhs = stack.pop();
    const lhs = stack.pop();
    if (!ExprNode._isIntType(rhs) && !ExprNode._isIntType(lhs)) {
      const b2 = this._readOperand(rhs) !== 0;
      const b1 = this._readOperand(lhs) !== 0;
      if (op === 22) return (b1 && b2) ? VAL_TRUE : VAL_FALSE;
      if (op === 1) return (b1 || b2) ? VAL_TRUE : VAL_FALSE;
      if (op === 19) return (b1 === b2) ? VAL_TRUE : VAL_FALSE;
      if (op === 4) return (b1 !== b2) ? VAL_TRUE : VAL_FALSE;
      if (op === 14 && ExprNode._isVar(lhs)) return this._writeVar(lhs, b2 ? 1 : 0);
      return VAL_TRUE;
    }

    const v2 = this._readOperand(rhs) | 0;
    const v1 = this._readOperand(lhs) | 0;
    switch (op) {
      case 19: return v1 === v2 ? VAL_TRUE : VAL_FALSE;
      case 4: return v1 !== v2 ? VAL_TRUE : VAL_FALSE;
      case 17: return v1 > v2 ? VAL_TRUE : VAL_FALSE;
      case 0: return v1 >= v2 ? VAL_TRUE : VAL_FALSE;
      case 15: return v1 < v2 ? VAL_TRUE : VAL_FALSE;
      case 2: return v1 <= v2 ? VAL_TRUE : VAL_FALSE;
      case 9: return ExprNode._encodeInt(v1 + v2);
      case 11: return ExprNode._encodeInt(v1 - v2);
      case 10: return ExprNode._encodeInt(Math.imul(v1, v2));
      case 12: return ExprNode._encodeInt(v2 !== 0 ? ((v1 / v2) | 0) : 0);
      case 6: return ExprNode._encodeInt(v2 !== 0 ? (v1 % v2) : 0);
      case 8: return ExprNode._encodeInt(v1 & v2);
      case 28: return ExprNode._encodeInt(v1 | v2);
      case 24: return ExprNode._encodeInt(v1 ^ v2);
      case 14: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v2) : VAL_TRUE;
      case 29: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v1 + v2) : VAL_TRUE;
      case 27: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v1 - v2) : VAL_TRUE;
      case 21: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v1 & v2) : VAL_TRUE;
      case 20: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v1 | v2) : VAL_TRUE;
      case 7: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v1 ^ v2) : VAL_TRUE;
      case 18: return ExprNode._isVar(lhs) ? this._writeVar(lhs, Math.imul(v1, v2)) : VAL_TRUE;
      case 26: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v2 !== 0 ? ((v1 / v2) | 0) : 0) : VAL_TRUE;
      case 3: return ExprNode._isVar(lhs) ? this._writeVar(lhs, v2 !== 0 ? (v1 % v2) : 0) : VAL_TRUE;
      default: return VAL_TRUE;
    }
  }

  _unaryOp(op, stack) {
    const v = stack.pop();
    if (!ExprNode._isIntType(v)) {
      if (op === 5) return this._readOperand(v) === 0 ? VAL_TRUE : VAL_FALSE;
      return VAL_TRUE;
    }
    const val = this._readOperand(v) | 0;
    if (op === 30) return ExprNode._encodeInt(~val);
    if (op === 25) return ExprNode._encodeInt(-val);
    if (op === 23) return v;
    return VAL_TRUE;
  }

  _ternaryOp(stack) {
    const falseVal = stack.pop();
    const trueVal = stack.pop();
    const cond = stack.pop();
    if (!ExprNode._isIntType(cond)) {
      return this._readOperand(cond) !== 0 ? trueVal : falseVal;
    }
    return VAL_TRUE;
  }

  _execFn(code, stack) {
    const fnId = ExprNode._decodeVal(code);
    const argc = (code & 0x00ff0000) >> 16;
    const args = new Array(argc);
    for (let i = argc - 1; i >= 0; i--) {
      args[i] = this._readOperand(stack.pop());
    }
    this.owner._fnReturn = ExprNode._encodeInt(VAL_TRUE);
    this.owner.dispatchFunction(fnId, args, this.execMode);
    return this.owner._fnReturn;
  }
}

/**
 * Dialogue graph node (port of e.java:1-145)
 */
class DiaNode {
  constructor(owner) {
    this.owner = owner;
    this.isChoiceHub = false; // e.a: node presents choices to player
    this.isAutoSkip = false;  // e.b: pass-through node
    this.nodeExprs = null;
    this.childIds = null;
    this.childExprs = null;
    this.childOpen = null;
    this.openCount = 0;
  }

  readHeader(reader) {
    this.isChoiceHub = reader.readU8() !== 0;
    this.isAutoSkip = reader.readU8() !== 0;
    this.nodeExprs = ExprNode.readArray(reader, this.owner);
    const edgeCount = reader.readU8();
    if (edgeCount > 0) {
      this.childIds = new Int16Array(edgeCount);
      this.childExprs = new Array(edgeCount);
      this.childOpen = new Array(edgeCount).fill(false);
      for (let i = 0; i < edgeCount; i++) {
        this.childIds[i] = reader.readS16();
        this.childExprs[i] = ExprNode.readArray(reader, this.owner);
      }
    }
  }

  enter() {
    this.evaluateEdges();
    this.execActions();
  }

  evalWithMode(exec) {
    this.evaluateEdgesMode(exec);
    if (exec) this.execActions();
    else this.evalCondsOnly();
  }

  execActions() {
    ExprNode.evalAllTrue(this.nodeExprs);
  }

  evalCondsOnly() {
    ExprNode.evalAllFalse(this.nodeExprs);
  }

  selectChoice(visibleIdx) {
    const child = this.getVisibleChild(visibleIdx);
    if (child) child.evalCondsOnly();
  }

  getFirstChild() {
    return this.getVisibleChild(0);
  }

  getVisibleChild(visibleIdx) {
    if (!this.childIds) return null;
    let skipped = 0;
    let cursor = 0;
    let picked = 0;
    do {
      if (!this.childOpen[cursor]) skipped++;
      picked = cursor++;
    } while (cursor < this.childIds.length && picked - skipped < visibleIdx);

    const cid = this.childIds[picked];
    return cid >= 0 && this.childOpen[picked] ? this.owner.getNode(cid) : null;
  }

  evaluateEdges() {
    this.openCount = 0;
    if (!this.childExprs) return;
    for (let i = 0; i < this.childExprs.length; i++) {
      this.childOpen[i] = this.childExprs[i] ? ExprNode.evalAllTrue(this.childExprs[i]) : true;
      if (this.childOpen[i]) this.openCount++;
    }
  }

  evaluateEdgesMode(exec) {
    this.openCount = 0;
    if (!this.childExprs) return;
    for (let i = 0; i < this.childExprs.length; i++) {
      const expr = this.childExprs[i];
      this.childOpen[i] = expr
        ? (exec ? ExprNode.evalAllTrue(expr) : ExprNode.evalAllFalse(expr))
        : true;
      if (this.childOpen[i]) this.openCount++;
    }
  }
}

class BinaryReader {
  constructor(bytes) {
    this.bytes = bytes instanceof Uint8Array ? bytes : new Uint8Array(bytes);
    this.pos = 0;
  }

  readU8() {
    if (this.pos >= this.bytes.length) return 0;
    return u8(this.bytes, this.pos++);
  }

  readS16() {
    if (this.pos + 2 > this.bytes.length) return 0;
    const v = s16LE(this.bytes, this.pos);
    this.pos += 2;
    return v;
  }

  readS32() {
    if (this.pos + 4 > this.bytes.length) return 0;
    const v = s32LE(this.bytes, this.pos);
    this.pos += 4;
    return v;
  }
}

/**
 * Complete /DIA conversation & flirt persuasion VM (port of j.java + m.java).
 */
export class DialogueVM {
  constructor() {
    this.nodes = [];
    this.curNode = null;
    this.entryNode = null;
    this.entryPoints = [];
    this.entryId = -1;
    this.boolVars = [false];
    this.intVars = [0];
    this.whitelistActive = true;
    this.whitelistedFns = [];
    this.slots = new Array(24).fill(null);

    // Game context synced with dialogue VM (matches d.g, d.aa, d.ab, d.ac, d.ad, f.N)
    this.gender = 0; // d.g: 0 = Lena (female), 1 = Ben (male)
    this.attraction = 0; // d.aa
    this.prevAttraction = 0; // d.ab
    this.maxAttraction = 100; // d.ac
    this.threshold = 50; // d.ad
    this.npcVars = new Array(16).fill(0); // f.N
    this.lastTone = -1; // f.aU

    // Bound evaluation stats (m.b / m.c / m.d)
    this.filterFn = -1;
    this.maxOutcome = -0x7fffffff;
    this.minOutcome = 0x7fffffff;
    this._fnReturn = 0;
  }

  setBoolVar(slot, val) {
    this.boolVars[slot] = !!val;
  }

  getBoolVar(slot) {
    return !!this.boolVars[slot];
  }

  setIntVar(slot, val) {
    this.intVars[slot] = val | 0;
  }

  getIntVar(slot) {
    return this.intVars[slot] | 0;
  }

  clearSlots() {
    this.filterFn = -1;
    for (let i = 0; i < this.slots.length; i++) {
      this.slots[i] = null;
    }
  }

  getSlot(slotId, idx = 0) {
    const arr = this.slots[slotId];
    return arr && idx < arr.length ? arr[idx] : 0;
  }

  _setSlot(slotId, args) {
    this.slots[slotId] = args.slice();
  }

  _setSlotScalar(slotId, val) {
    this.slots[slotId] = [val | 0];
  }

  dispatchFunction(fnId, args, exec) {
    if (!this.whitelistActive) {
      let ok = false;
      for (const wf of this.whitelistedFns) {
        if (wf === fnId) {
          ok = true;
          break;
        }
      }
      if (!ok) return;
    }

    switch (fnId) {
      case 0:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        if (this.gender !== 0 && args.length > 1) args[0] = args[1];
        this._setSlot(16, args);
        return;
      case 1:
      case 4:
      case 13:
      case 15:
      case 16:
      case 17:
      case 21:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        this._setSlot(fnId, args);
        return;
      case 2:
      case 11:
      case 19:
        this._fnReturn = ExprNode._encodeInt(this.attraction);
        return;
      case 3:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        if (this.gender !== 0 && args.length > 1) args[0] = args[1];
        this._setSlot(15, args);
        return;
      case 5:
        return;
      case 6:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        this.threshold = args[0] ?? 50;
        return;
      case 7: {
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        this._setSlot(7, args);
        const delta = args[0] ?? 0;
        const cur0 = Math.max(0, Math.min(100, this.getSlot(0, 0) + delta));
        this._setSlotScalar(0, cur0);
        if (exec) {
          this.attraction = Math.max(0, Math.min(this.maxAttraction, this.attraction + delta));
        }
        return;
      }
      case 8:
      case 23:
        return;
      case 9:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        this.maxAttraction = args[0] ?? 100;
        return;
      case 10:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        this.attraction = args[0] ?? 0;
        this.prevAttraction = this.attraction;
        return;
      case 12:
        this._fnReturn = ExprNode._encodeInt(this.threshold);
        return;
      case 18:
        this._fnReturn = ExprNode._encodeInt(this.npcVars[args[0] ?? 0] ?? 0);
        return;
      case 20:
        if (this.filterFn !== -1 && fnId !== this.filterFn) return;
        this.lastTone = args[0] ?? -1;
        return;
      case 22:
        this._fnReturn = ExprNode._encodeInt(this.gender);
        return;
      default:
        return;
    }
  }

  getNode(id) {
    return id >= 0 && id < this.nodes.length ? this.nodes[id] : null;
  }

  /**
   * Load compiled /DIA buffer and initialize at entry point `entryIndex` (usually 0).
   */
  loadBuffer(diaBytes, { gender = 0, entryIndex = 0 } = {}) {
    this.gender = gender | 0;
    this.attraction = 0;
    this.prevAttraction = 0;
    this.maxAttraction = 100;
    this.threshold = 50;
    this.boolVars = [false];
    this.intVars = [0];
    this.clearSlots();

    const reader = new BinaryReader(diaBytes);
    const nodeCount = reader.readS16();
    this.nodes = new Array(Math.max(0, nodeCount));
    for (let i = 0; i < nodeCount; i++) {
      this.nodes[i] = new DiaNode(this);
    }
    for (let i = 0; i < nodeCount; i++) {
      reader.readS16(); // node id in stream
      this.nodes[i].readHeader(reader);
    }

    const setupNodeId = reader.readS16();
    this.entryNode = this.getNode(setupNodeId);

    const epCount = reader.readU8();
    this.entryPoints = [];
    for (let i = 0; i < epCount; i++) {
      this.entryPoints.push({
        id: reader.readS32(),
        nodeId: reader.readS16(),
      });
    }

    const chosenEp = this.entryPoints[entryIndex] || this.entryPoints[0];
    this.startEntry(chosenEp ? chosenEp.id : 0);
  }

  startEntry(epId) {
    this.clearSlots();
    if (this.entryNode && this.entryId < 0) {
      this.entryNode.execActions();
    }
    this.curEntry = this.entryPoints.find((e) => e.id === epId) || this.entryPoints[0] || null;
    this.curNode = null;
    let entryAnchor = this.curEntry ? this.getNode(this.curEntry.nodeId) : null;
    let safety = 0;
    while (entryAnchor && entryAnchor.isAutoSkip && safety++ < 64) {
      this.curNode = entryAnchor;
      this.curNode.enter();
      entryAnchor = this.curNode.getFirstChild();
      if (this.curNode.isChoiceHub) break;
    }
    this.entryId = -1;
    this.maxOutcome = this.maxAttraction;
    this.minOutcome = 0;
    // Enter first node immediately so speaker/line/choices are populated
    this.step();
  }

  /** Advance one step along narration / non-choice edges (port of j.a()). */
  step() {
    if (!this.curEntry) return false;
    let safety = 0;
    do {
      if (this.curNode === null) {
        this.curNode = this.getNode(this.curEntry.nodeId);
        if (!this.curNode) return false;
      } else {
        if (this.curNode.isChoiceHub) {
          return false;
        }
        const next = this.curNode.getFirstChild();
        if (!next) {
          if (this.entryId > 0) {
            const jumpId = this.entryId;
            this.entryId = -1;
            this.startEntry(jumpId);
            return true;
          }
          return false;
        }
        this.curNode = next;
      }
      this.curNode.enter();
      if (safety++ > 64) break;
    } while (this.curNode.isAutoSkip);
    return true;
  }

  getChoiceCount() {
    return this.curNode && this.curNode.isChoiceHub ? this.curNode.openCount : 0;
  }

  /** Port of m.a(7) / m.a(4): read choice text string IDs & attraction deltas for every visible option. */
  getChoices(banks, resolveFn) {
    if (!this.curNode || !this.curNode.isChoiceHub || this.curNode.openCount <= 0) return [];
    const n = this.curNode.openCount;
    const savedState = {
      ints: this.intVars.slice(),
      bools: this.boolVars.slice(),
    };
    const choices = [];
    for (let i = 0; i < n; i++) {
      this._setSlotScalar(4, 0);
      this._setSlotScalar(7, 0);
      this.curNode.selectChoice(i);
      const textId = this.getSlot(4, 0);
      const delta = this.getSlot(7, 0);
      const raw = textId > 0 ? (banks ? getBankText(banks, textId) : `#${textId}`) : '';
      choices.push({
        index: i,
        textId,
        text: resolveFn ? resolveFn(raw) : raw,
        delta,
      });
    }
    this.curNode.execActions();
    this.intVars = savedState.ints;
    this.boolVars = savedState.bools;
    return choices;
  }

  /** Execute player choice at index (port of m.b(int) + quality classification from f.java:4884-4902). */
  choose(visibleIdx) {
    if (!this.curNode || !this.curNode.isChoiceHub || visibleIdx < 0 || visibleIdx >= this.getChoiceCount()) {
      return { ok: false, quality: 'good', delta: 0 };
    }
    const choices = this.getChoices(null, null);
    const picked = choices[visibleIdx];
    const bestDelta = choices.reduce((m, c) => Math.max(m, c.delta), -9999);

    let quality = 'best';
    if ((picked?.delta ?? 0) < 0) {
      quality = 'bad';
    } else if ((picked?.delta ?? 0) < bestDelta) {
      quality = 'good';
    }

    const child = this.curNode.getVisibleChild(visibleIdx);
    this.curNode = child;
    if (this.curNode) {
      this.curNode.enter();
      if (this.curNode.isAutoSkip) this.step();
    }
    return {
      ok: true,
      quality,
      delta: picked ? picked.delta : 0,
      attraction: this.attraction,
      threshold: this.threshold,
      maxAttraction: this.maxAttraction,
    };
  }

  getCurrentState(banks, resolveFn) {
    const speakerId = this.getSlot(17, this.gender) || this.getSlot(1, this.gender) || 0;
    const topicId = this.getSlot(21, 0);
    const textId = this.getSlot(4, 0);
    const mood = this.getSlot(13, 0);
    const choices = this.getChoices(banks, resolveFn);

    const rawText = textId > 0 && banks ? getBankText(banks, textId) : '';
    const rawTopic = topicId > 0 && banks ? getBankText(banks, topicId) : '';

    return {
      speakerId,
      mood,
      topicId,
      topic: resolveFn ? resolveFn(rawTopic) : rawTopic,
      textId,
      text: resolveFn ? resolveFn(rawText) : rawText,
      attraction: this.attraction,
      threshold: this.threshold,
      maxAttraction: this.maxAttraction,
      choices,
      finished: choices.length === 0 && (!this.curNode || (!this.curNode.isChoiceHub && !this.curNode.getFirstChild())),
      won: this.attraction >= this.threshold,
    };
  }
}

function getBankText(banks, gid) {
  if (!banks || gid < 0) return '';
  const bankId = gid >> 9;
  const idx = gid & 0x1ff;
  const list = banks.get(bankId);
  return list && idx < list.length ? (list[idx] || '') : '';
}

/**
 * Parse all 26 entries of /DIA and return Map<diaIdx, Uint8Array> of playable encounters.
 */
export function loadDiaBank(diaBuffer) {
  const entries = parseGameloftPack(diaBuffer, null, { stripTypeTag: true });
  const playable = new Map();
  for (let i = 0; i < entries.length; i++) {
    if (entries[i] && entries[i].data && entries[i].data.length > 0) {
      playable.set(i, entries[i].data);
    }
  }
  return playable;
}
