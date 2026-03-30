package com.ussignalsdesk.api.source;

import com.ussignalsdesk.api.dto.FeedItem;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class MockNewsConnector implements SourceConnector {

    @Override
    public String source() {
        return "news";
    }

    @Override
    public List<FeedItem> fetchItems() {
        Instant now = Instant.now();
        return List.of(
            new FeedItem(
                "news-1",
                "news",
                "news",
                "MarketWatch",
                "Trump tariff rhetoric returns to the tape as industrial names turn active",
                "Early market coverage tracks renewed tariff comments, with industrial and shipping names reacting during the pre-market session.",
                "Desk Wire",
                "https://example.com/news/trump-tariff-rhetoric",
                now.minus(18, ChronoUnit.MINUTES),
                List.of("CAT", "DE", "UPS"),
                List.of("Donald Trump", "tariffs", "industrial stocks"),
                122,
                98,
                "mixed",
                null,
                null
            ),
            new FeedItem(
                "news-2",
                "news",
                "news",
                "Reuters-style feed",
                "Treasury yields drift while traders reprice election-sensitive sectors",
                "Macro desks note stronger activity in defense and energy names as election-linked narratives circulate across financial media.",
                "Macro Briefing",
                "https://example.com/news/election-sensitive-sectors",
                now.minus(46, ChronoUnit.MINUTES),
                List.of("XLE", "XAR", "LMT"),
                List.of("US election", "rates", "energy"),
                86,
                61,
                "neutral",
                null,
                null
            ),
            new FeedItem(
                "news-3",
                "news",
                "news",
                "Financial Post",
                "Semiconductor traders stay cautious as campaign tech policy claims spread",
                "Analysts say viral social posts are outpacing confirmed policy details, leaving chip names headline-sensitive.",
                "Tech Policy Desk",
                "https://example.com/news/semiconductor-traders-cautious",
                now.minus(61, ChronoUnit.MINUTES),
                List.of("NVDA", "AMD", "INTC"),
                List.of("technology policy", "Donald Trump", "semiconductors"),
                73,
                72,
                "negative",
                null,
                null
            )
        );
    }
}
