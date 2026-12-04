from fastapi import FastAPI
from pydantic import BaseModel
from datetime import datetime, timezone

app = FastAPI(title="FAST SCALPER PRO API", version="0.1.0")

class Health(BaseModel):
    status: str
    mode: str
    timestamp: str

@app.get("/health", response_model=Health)
def health():
    return Health(
        status="ok",
        mode="demo-scaffold",
        timestamp=datetime.now(timezone.utc).isoformat()
    )

@app.get("/api/v1/markets")
def markets():
    # No fabricated prices: a real broker/data-feed adapter must be connected.
    return {
        "symbols": ["BTCUSD", "XAUUSD", "XAGUSD", "EURUSD"],
        "feed_status": "not_connected",
        "message": "Connect an authorized live/demo market data provider."
    }

@app.get("/api/v1/risk")
def risk():
    return {
        "risk_per_trade_percent": [0.5, 1.0],
        "daily_loss_limit_percent": 2.0,
        "max_open_trades": 1,
        "mandatory_stop_loss": True,
        "martingale_enabled": False
    }
