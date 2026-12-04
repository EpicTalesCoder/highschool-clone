# High School Hook Ups (`GloftHUHS`) — Class & Binary Format Responsibilities

- **MIDlet**: `High School Hook Ups` (`GloftHUHS`, Gameloft SA, v1.1.5, CLDC-1.0 / MIDP-2.0)
- **Native Resolution**: `176×208` (`f.java:12438-12439`, `cw = 176`, `cx = 208`; gameplay viewport `ce = 176`, `cf = 178` above 30px HUD bar per `f.java:343-344`).
- **Fixed Tick**: `cY = 66` ms (~15.15 Hz game/animation tick, `g.java:14`, `f.java:404`).

---

## 1. Class Map (15 Classes)

| Class | Role | Key Evidence (`analysis/decompiled-vineflower/`) |
|---|---|---|
| `GloftHUHS` | MIDlet entry point (`startApp`, `pauseApp`, `destroyApp`), instantiates `f` | `GloftHUHS.java:1-30` |
| `f` | Main `Canvas` & `Runnable`, 19-state dispatcher (`F..X`), pack I/O, tile collision, cutscenes/triggers, dialogue UI, chapter transitions, RMS (`HUHS`/`HUHSOD`), menus | `f.java:1-14364` |
| `d` | World entity & actor manager (linked lists `a[0..4]`), player (`G=15`), NPCs (`G=4`), doors (`G=6`), props (`G=16,17`), pickups (`G=26`), teleports/rooms (`G=56`), triggers (`G=53,54,55`), camera zones (`G=52`), camera follow (`G=13`), modular clothing/hair remapping, pathfinding & relationship meter | `d.java:1-4207` |
| `h` | Gameloft BSprite v2 (`0x05df`) decoder & renderer + bitmap font engine (`a(short[])` hash map, `a(String, int, boolean)` line wrapper, `a(Graphics, ...)` drawRGB/primitives, 8 pixel transforms) | `h.java:1-2011` |
| `g` | Sprite animation instance (`d`=anim, `e`=frame, `f`=timer, `66ms/unit`, `c`=flip/rot) AND multi-layer 12×12 tilemap renderer (`a[m][15]`, offscreen ring buffer) | `g.java:1-895` |
| `m` | Dialogue / Story / Quest VM (`extends j`): 24 registers (`a[24][]`), flirt/persuasion outcome evaluator, attraction delta (`case 7 -> d.aa`) | `m.java:1-296` |
| `j` | Base script VM loader & runner for `/DIA` entries (`e[]` nodes, `n[]` function entrypoints) | `j.java:1-162` |
| `e` | Script graph node (condition list `i[]`, child branch table `a[]`/`i[][]`, `a`/`b` flags) | `e.java:1-139` |
| `i` | Stack-based RPN expression/opcode evaluator (`+ - * / % & | ^ == != < <= > >= && || ! ~ neg ?:`) & VM function calls | `i.java:1-418` |
| `n` | Named entrypoint record (`id`, `nodeIdx`) in `/DIA` scripts | `n.java:1-38` |
| `a` | Audio manager loading `/4` entries (`82` = `audio/x-wav`, `77` = `audio/midi`) via MMAPI `Player[15]` | `a.java:1-54` |
| `b` | Gameloft IGP cross-promotion menu (`IGP-Signature=2.1`, `dataIGP`) — non-core promo | `b.java:1-2332` |
| `c` | Static UI layout/color/curtain tables (`a[14][7]`, `b[5][3]`, `a[69]`) | `c.java:1-91` |
| `k`, `l` | Fixed-point constants (`512`, `4096`, `cT=15360`, `cU=30720`, `240<<8`, `255<<8`, `360<<8`) | `k.java:1-4`, `l.java:1-7` |

---

## 2. State Machine in `f.java` (`e(int)` at `f.java:496-568`)

Lifecycle callbacks per state: `0 = enter`, `1 = update`, `2 = paint`, `3 = exit`, `4 = resume/refresh`.

| State `b` | Handler | Screen / Purpose | Evidence |
|---:|---|---|---|
| `1` | `F(int)` | Boot initialization (`UTF-8`, `Image[3]`, `h[36]`, `bs = 0` EN) → `2` | `f.java:10717-10732` |
| `2` | `G(int)` | Gameloft logo splash (`/5` entry 0, white bg, 4000ms) → `4` (`f=0, g=24`) | `f.java:10734-10773` |
| `3` | `U(int)` | Title screen (`/3` entry 0 `176×208` PNG, blinking `PRESS 5`, `© 2010 Gameloft`) → `6` | `f.java:12968-13002` |
| `4` | `H(int)` | Multi-phase Loading / Chapter Intro screen (`f=0` boot, `f=1` chapter/room load, `f=2` return to menu, `f=3` room transition, `f=4` chapter switch); renders campus map path (`110`, `d[]`), chapter intro text (`519 + cj - 11`), loading bar (`ac()`) | `f.java:652-1525, 10775-11077` |
| `6` | `I(int)` | Main Menu (`NEW GAME`, `CONTINUE`, `CHAPTERS`, `OPTIONS`, `HELP`, `CONVERSATIONS`, `ABOUT`, `EXIT`) | `f.java:11117-11304` |
| `7` | `J(int)` | Character Selection (`Lena` vs `Ben` portrait + description `1119`/`1120` + T9 name entry `1721`) → `4` (`f=1, g=15`) | `f.java:11306-11560` |
| `8` | `K(int)` | Options (`SOUND`, `TIPS`, `RESET GAME`) | `f.java:11562-11673` |
| `9` | `L(int)` | Chapters Menu (`First Day`, `Makeover`, `Boo!`, `Be My Valentine`, `I Heart You`, `V.I.P. List`, `Peer Pressure`, `Par-Tay`, `The Aftermath`, `Revenge Strikes`, `Prom Prep`, `Starry Night`) | `f.java:11675-11906` |
| `11` | `M(int)` | Option On/Off toggle (`SOUND` / `TIPS`) | `f.java:11908-12044` |
| `12` | `N(int)` | In-Game Pause / Phone Menu (`RESUME`, `OPTIONS`, `HELP`, `MAIN MENU`, `EXIT`) + `Objectives` / `Inventory` / `Friends` panels (`d(1219+I)`) | `f.java:12046-12220` |
| `13` | `V(int)` | In-Game Options | `f.java:13004-13073` |
| `14` | `W(int)` | In-Game Option On/Off | `f.java:13075-13180` |
| `15` | `P(int)` | **Active World Gameplay** (`bL`: `0`=roam, `1`=dialogue box, `2`=cutscene, `5`=yearbook card, `7`=flirt persuasion `/DIA`, `8`=flirt result/fail, `9`=level up celebration, `27`=end-of-game credits) | `f.java:4038-4671, 12330-12377` |
| `16` | `O(int)` | About / Credits smooth vertical scroller (`d(99)`) | `f.java:12267-12328` |
| `21` | `Q(int)` | Campus Mini-Map (`d(785)`, 3×3px averaged tile colors `I[]`, NPC/door/objective markers, tutorial `ar`) | `f.java:10377-10715, 12379-12458` |
| `22` | `R(int)` | Conversations Replay mode (26 `/DIA` encounters, `Press 7` gender swap) | `f.java:12460-12592` |
| `23` | `S(int)` | Help (5 pages: `d(913..917)`) | `f.java:12594-12723` |
| `24` | `T(int)` | Confirmation modal (`t=1` Sound?, `t=2/3` Exit?, `t=4` Main Menu?, `t=5` Reset?, `t=6` New Game?) | `f.java:12725-12966` |
| `25` | `X(int)` | IGP Cross-Promo (`b.java`) | `f.java:13182-13245` |

---

## 3. Binary Pack & Resource Schemas

1. **Gameloft Pack Format** (`f.java:13643-13845`):
   - Single-part (`parts == 1`): `u16 LE totalCount`, `u32 LE parts (1)`, `u32 LE offsets[totalCount + 1]` (absolute byte offsets in file).
   - Multi-part (`parts > 1`, e.g. `EN` & `CHARACTERS`): `u16 LE totalCount`, `u32 LE parts`, `u16 LE part0Count`, `u32 LE offsets0[part0Count + 1]`; chunk `.1` starts directly with `u32 LE offsets1[(totalCount - part0Count) + 1]`.
   - Every non-empty entry starts with a **1-byte type tag**: `0x00 = audio/x-wav`, `0x01 = audio/midi`, `0x02 = binary` (`f.java:13755-13845`, `a.java:16-24`).

2. **BSprite v2 (`0x05df`)** (`h.java:113-1257`):
   - `u16 LE magic (0x05df)`, `u32 LE flags`.
   - Modules (`nModules u16 LE`): opcode `0` = bitmap (`w u8, h u8`, optional `x,y` if `flags & 0x20`), `255`/`254` = rect/fillRect, `252`/`251` = arc/fillArc, `250`/`249` = triangle/fillTriangle.
   - FModules (`u16 LE`): `4 * s8` (`modIdLo, ox, oy, flags`; high bits `(flags & 0xc0) << 2`; bit `0x10` = subframe).
   - Frames (`u16 LE`): `u8 fmCount, u16 LE firstFm`.
   - AFrames (`u16 LE`): `5 * s8` (`frameIdLo, durationUnits66ms, ox, oy, flags`).
   - Anims (`u16 LE`): `u8 afCount, u16 LE firstAf`.
   - Palettes (`flags & 0x01000000`): `u16 palFmt` (`-30584`=ARGB8888, `17476`=ARGB4444, `21781`=ARGB1555, `25861`=RGB565), `u8 nPalettes`, `u8 nColors (0→256)`.
   - Pixel Formats (`u16 pixFmt`): `25840` (bit-packed RLE), `10225` (RLE >127), `22258` (signed RLE), `5632` (4bpp), `1024` (2bpp), `512` (1bpp), `22018` (8bpp raw).
   - Pixel Transforms (`h.java:1905-1989`): `0`=none, `1`=flipX, `2`=flipY, `3`=rot180, `4..7`=90°/270° combinations. `g.a(int)` maps MIDP transform to BSprite transform (`0→0, 1→2, 2→1, 3→3, 4→5, 5→4, 6→7, 7→6`, `g.java:102-129`).

3. **Modular Characters (`CHARACTERS` + `*_MM`)** (`f.java:383-384, 705-730`, `h.java:413-431`):
   - `CHARACTERS[2]` (`b`, male rig) and `CHARACTERS[3]` (`a`, female rig) + `CHARACTERS[4..6]` (other body types).
   - `*_MM` packs contain pairs of `(u16 LE baseModuleIdx, u16 LE replacementModuleIdx)` remapping outfits/hairstyles (`SKINNYGUY_MM` 51, `SKINNYGIRL_MM` 55, `CHUBBYGIRL_MM` 9, `STRONGGUY_MM` 34, `GIANTGUY_MM` 3).

4. **Tilemaps (`/32`..`/39`) & Tilesets (`/TILESETS`)** (`f.java:388-391, 940-980`, `g.java:257-672`):
   - 8 rooms (`ck = 1..8`, `c[ck]`): `/32`..`/39`, 12×12 px tiles, each map pack has `[0]=dims (u16 w, u16 h)`, `[1]=tileIdx[w*h]`, `[2]=tileFlags[w*h]` (bit 0=flipX, bit 1=flipY, bit 2=rot90).
   - Tileset lookup `S[ck]` in `/TILESETS`; tile collision array `K` unpacked 4-bit nibbles from `d[ck][1]` (`f.java:7548-7584`) where `a(nibble)` maps `1/2/3/6/7/9..` -> `0`, `4/5 -> 8` (foreground overdraw), `8 -> 9` (wall+overdraw), `12/13 -> 1` (solid wall).

5. **Rooms, Spawns, Objects & Triggers (`/40`..`/57`)** (`f.java:385-390, 9921-10375`):
   - `/40`: global actor profile/quest rows (`200`, `201`).
   - `/41..47, 49`: room-specific spawn/object/door/camera/trigger lists (`d[ck]`), `/51, 52, 55, 56`: chapter scripts (`b[cj]`).
   - Entity `G` types (`d.java:551-902`): `4`=NPC, `6`=Door (level-gated by `e[4]`), `15`=Player, `16`/`17`=Props/Furniture, `18`=Objective Compass Arrow, `26`=Collectible Item, `52`=Camera Bounds Zone, `53`=Script Trigger Box, `54`=Timer Trigger, `55`=Speech/Examine Zone, `56`=Room Portal/Warp.

6. **Strings (`/EN` + `/EN.1`)** (`f.java:14110-14226, 2661-2773`):
   - 39 banks (`0..38`), each `u8 bankId, u32 LE count (<=512), u32 LE endOffsets[count], UTF-8 payload`.
   - Global string ID `gid = (bankId << 9) | localIdx`.
   - Tokens: `\^...\^` (bold/highlight), `\_...\_` (underline), `\0..\9` (palette index), `\{female|male}` (`d.g==0` vs `d.g==1`), `%l` / `%b` (Lena/Ben custom name), `\%A..\%G` (numeric counters `N[0..6]`), `%s0` (param substitution), `\[a|b|c]` (emote/face icon markers).

7. **Dialogue / Flirt Scripts (`/DIA`)** (`e.java`, `i.java`, `j.java`, `m.java`, `n.java`, `f.java:4873-5249`):
   - 26 `/DIA` entries (`0..25`), parsed via `j.a(idx)`: `e[]` dialogue nodes (conditions + choices), `n[]` entrypoints, `i[]` RPN conditions/actions, `m` register state (`a[24][]`, `var 7` updates relationship meter `d.aa` vs target `d.ad`).
   - Used in gameplay `bL == 7` (`P()`/`Q()`) and Main Menu `Conversations` (`state 22` / `R()`).
