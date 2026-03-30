from __future__ import annotations

from datetime import datetime, timedelta, timezone

from .base import FeedItem, SourceConnector


def minutes_ago(minutes: int) -> str:
    return (datetime.now(timezone.utc) - timedelta(minutes=minutes)).isoformat()


class SeedNewsConnector(SourceConnector):
    source = "news"

    def fetch_items(self) -> list[FeedItem]:
        return [
            FeedItem(
                id="news-1",
                kind="news",
                source="news",
                platform="MarketWatch",
                title="Trump tariff rhetoric returns to the tape as industrial names turn active",
                body="Early market coverage tracks renewed tariff comments, with industrial and shipping names reacting during the pre-market session.",
                author="Desk Wire",
                url="https://example.com/news/trump-tariff-rhetoric",
                published_at=minutes_ago(18),
                symbols=["CAT", "DE", "UPS"],
                entities=["Donald Trump", "tariffs", "industrial stocks"],
                engagement=122,
                trump_score=98,
                sentiment="mixed",
            ),
            FeedItem(
                id="news-2",
                kind="news",
                source="news",
                platform="Reuters-style feed",
                title="Treasury yields drift while traders reprice election-sensitive sectors",
                body="Macro desks note stronger activity in defense and energy names as election-linked narratives circulate across financial media.",
                author="Macro Briefing",
                url="https://example.com/news/election-sensitive-sectors",
                published_at=minutes_ago(46),
                symbols=["XLE", "XAR", "LMT"],
                entities=["US election", "rates", "energy"],
                engagement=86,
                trump_score=61,
                sentiment="neutral",
            ),
            FeedItem(
                id="news-3",
                kind="news",
                source="news",
                platform="Financial Post",
                title="Semiconductor traders stay cautious as campaign tech policy claims spread",
                body="Analysts say viral social posts are outpacing confirmed policy details, leaving chip names headline-sensitive.",
                author="Tech Policy Desk",
                url="https://example.com/news/semiconductor-traders-cautious",
                published_at=minutes_ago(61),
                symbols=["NVDA", "AMD", "INTC"],
                entities=["technology policy", "Donald Trump", "semiconductors"],
                engagement=73,
                trump_score=72,
                sentiment="negative",
            ),
        ]


class SeedXConnector(SourceConnector):
    source = "x"

    def fetch_items(self) -> list[FeedItem]:
        return [
            FeedItem(
                id="x-1",
                kind="social",
                source="x",
                platform="X",
                title="Large discussion cluster around Trump's latest comments on China policy",
                body="Accounts focused on macro and policy are amplifying clips and reacting to possible cross-border trade implications.",
                author="@policyflow",
                url="https://x.com/example/status/1001",
                published_at=minutes_ago(8),
                symbols=["AAPL", "NVDA", "FXI"],
                entities=["Donald Trump", "China policy", "trade"],
                engagement=1490,
                trump_score=97,
                sentiment="negative",
            ),
            FeedItem(
                id="x-2",
                kind="social",
                source="x",
                platform="X",
                title="Retail traders track Trump's campaign stop for energy messaging",
                body="Energy-focused accounts connect campaign language to near-term momentum in oil services and pipeline names.",
                author="@tapeaction",
                url="https://x.com/example/status/1002",
                published_at=minutes_ago(25),
                symbols=["SLB", "HAL", "XOM"],
                entities=["Donald Trump", "energy policy"],
                engagement=930,
                trump_score=92,
                sentiment="positive",
            ),
        ]


class SeedTruthSocialConnector(SourceConnector):
    source = "truth-social"

    def fetch_items(self) -> list[FeedItem]:
        return [
            FeedItem(
                id="truth-1",
                kind="social",
                source="truth-social",
                platform="Truth Social",
                title="Primary account post drives immediate pickup across election-watch lists",
                body="A fresh post from Trump's Truth Social orbit is being reposted into market and political monitoring groups.",
                author="@realDonaldTrump",
                url="https://truthsocial.com/@realDonaldTrump/posts/example-1",
                published_at=minutes_ago(5),
                symbols=["DJT", "RUM", "CFVI"],
                entities=["Donald Trump", "campaign messaging"],
                engagement=2240,
                trump_score=100,
                sentiment="positive",
            ),
            FeedItem(
                id="truth-2",
                kind="social",
                source="truth-social",
                platform="Truth Social",
                title="Follow-on reactions point to spillover into meme and media-linked tickers",
                body="Smaller accounts are repackaging the post with ticker callouts, which often creates short-lived bursts in thin liquidity names.",
                author="@electionpulse",
                url="https://truthsocial.com/@electionpulse/posts/example-2",
                published_at=minutes_ago(13),
                symbols=["DJT", "RUM"],
                entities=["Donald Trump", "media stocks"],
                engagement=1215,
                trump_score=95,
                sentiment="mixed",
            ),
        ]
