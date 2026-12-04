# FAST SCALPER PRO — fresh starter project

This is a new source-code scaffold for the Android control app and API.

## Included now
- Native Android app shell using Kotlin + Jetpack Compose
- Demo-labelled dashboard
- Market selector for BTCUSD, XAUUSD, XAGUSD and EURUSD
- Risk-control display using the agreed demo limits
- Auto-trading controls deliberately disabled until a verified MT5 EA/VPS connection exists
- FastAPI health, markets and risk endpoints
- GitHub Actions workflow to build a debug APK

## Not implemented yet
This is NOT the complete 91-feature trading system and it does not place trades.
Live prices, AI signals, broker connection, MQL5 EA, authentication, database,
alerts, VPS deployment and all trading execution still need implementation and testing.

## Build APK
Push this project to a GitHub repository. Open Actions, run the Android APK workflow,
then download the `FAST-SCALPER-PRO-debug-apk` artifact. The APK is a debug build
for initial UI testing, not a production release.

## Run API locally
```bash
cd backend
python -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
uvicorn main:app --host 0.0.0.0 --port 8000
```

Do not put broker passwords, investor passwords, API keys or account credentials
inside source code or GitHub. Use secure secrets and least-privilege access.
