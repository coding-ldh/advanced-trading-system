from __future__ import annotations

import json
import os
import time
from datetime import datetime, timezone
from pathlib import Path

from .base import FeedItem, SourceStatus
from .connectors import SeedNewsConnector, SeedTruthSocialConnector, SeedXConnector


def build_snapshot() -> dict[str, object]:
    connectors = [SeedNewsConnector(), SeedXConnector(), SeedTruthSocialConnector()]
    generated_at = datetime.now(timezone.utc).isoformat()

    items: list[dict[str, object]] = []
    statuses: list[dict[str, object]] = []

    for connector in connectors:
        feed_items: list[FeedItem] = connector.fetch_items()
        items.extend(item.to_dict() for item in feed_items)
        statuses.append(
            SourceStatus(
                source=connector.source,
                collector_mode=connector.collector_mode,
                status="ok",
                collected_at=generated_at,
                item_count=len(feed_items),
                note="Seed collector is active. Replace this connector with a live source client next.",
            ).to_dict()
        )

    return {
        "generatedAt": generated_at,
        "sourceStatuses": statuses,
        "items": items,
    }


def write_snapshot(output_file: Path) -> None:
    output_file.parent.mkdir(parents=True, exist_ok=True)
    snapshot = build_snapshot()
    output_file.write_text(json.dumps(snapshot, indent=2), encoding="utf-8")
    print(f"collector wrote snapshot to {output_file}")


def main() -> None:
    output_file = Path(os.getenv("OUTPUT_FILE", "./data/feed-snapshot.json"))
    run_once = os.getenv("RUN_ONCE", "false").lower() == "true"
    interval_seconds = int(os.getenv("RUN_INTERVAL_SECONDS", "300"))

    while True:
        write_snapshot(output_file)
        if run_once:
            return
        time.sleep(interval_seconds)


if __name__ == "__main__":
    main()
