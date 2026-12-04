# High School Hook Ups (`High School Hook Ups`) — Standalone Clone

- **Vendor**: Gameloft SA (`GloftHUHS`, v1.1.5)
- **Resolution**: `176×208` (MIDP 2.0)
- **Genre**: Social Sim / Campus Adventure · J2ME Port

- 1:1 J2ME `176×208` Gameloft BSprite v2 (`0x05df`) + original bitmap font (VI/EN) port from `GloftHUHS`
- Lena Maddox / Ben Wright protagonist selection, 11 Chapters (`First Day` → `Starry Night`), Campus Map & 8 tilemap locations
- Compiled `/DIA` story/dialogue/flirt VM (`e`/`i`/`j`/`m`/`n`), Yearbook Cast Profiles (12 characters), Objectives, Inventory & Achievements
- Authentic `/4` WAV SFX & MIDI BGM + Math Test (`QUIZ 1.6 A`) & Hook Ups In Space arcade minigames
- Online 2–4P Campus Multiplayer via 4G/5G/WiFi (`/api/mp`, MQTT-WSS, ntfy HTTPS, BroadcastChannel)

## Project Layout

- `original/` — Original untouched J2ME `.jar`
- `analysis/` — Decompiled Java sources (Vineflower + CFR), `javap` bytecode dumps, and `CLASS-RESPONSIBILITIES.md`
- `web-port/` — HTML5 Canvas + ES Modules web port & Node unit tests
- `api/mp.mjs` — Same-origin multiplayer relay (`/api/mp`) for Vercel & Discord Activity
- `tools/build-dist.py` — Packages `web-port/` to `dist/` with cache-busting `?v=<timestamp>`
- `tools/verify-port-parity.py` — Runs syntax, unit tests, and decompilation parity checks

## Run, Test & Deploy

```bash
# Run unit tests
npm test

# Run parity checks
python3 tools/verify-port-parity.py

# Build dist/ and preview locally
npm run build
npm start
```
