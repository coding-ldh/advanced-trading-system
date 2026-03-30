from __future__ import annotations

from abc import ABC, abstractmethod
from dataclasses import dataclass


@dataclass
class FeedItem:
    id: str
    kind: str
    source: str
    platform: str
    title: str
    body: str
    author: str
    url: str
    published_at: str
    symbols: list[str]
    entities: list[str]
    engagement: int
    trump_score: int
    sentiment: str

    def to_dict(self) -> dict[str, object]:
        return {
            "id": self.id,
            "kind": self.kind,
            "source": self.source,
            "platform": self.platform,
            "title": self.title,
            "body": self.body,
            "author": self.author,
            "url": self.url,
            "publishedAt": self.published_at,
            "symbols": self.symbols,
            "entities": self.entities,
            "engagement": self.engagement,
            "trumpScore": self.trump_score,
            "sentiment": self.sentiment,
        }


@dataclass
class SourceStatus:
    source: str
    collector_mode: str
    status: str
    collected_at: str
    item_count: int
    note: str

    def to_dict(self) -> dict[str, object]:
        return {
            "source": self.source,
            "collectorMode": self.collector_mode,
            "status": self.status,
            "collectedAt": self.collected_at,
            "itemCount": self.item_count,
            "note": self.note,
        }


class SourceConnector(ABC):
    source: str
    collector_mode: str = "seed"

    @abstractmethod
    def fetch_items(self) -> list[FeedItem]:
        raise NotImplementedError
