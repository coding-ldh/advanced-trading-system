package com.ussignalsdesk.api.service;

import com.ussignalsdesk.api.dto.CollectorSnapshot;
import com.ussignalsdesk.api.dto.FeedItem;
import com.ussignalsdesk.api.dto.FeedSummary;
import com.ussignalsdesk.api.dto.SourceBreakdown;
import com.ussignalsdesk.api.dto.SourceStatus;
import com.ussignalsdesk.api.dto.SymbolMention;
import com.ussignalsdesk.api.dto.Watchlist;
import com.ussignalsdesk.api.source.SourceConnector;
import com.ussignalsdesk.api.source.SnapshotLoader;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AggregationService {

    private final List<SourceConnector> connectors;
    private final SnapshotLoader snapshotLoader;

    public AggregationService(List<SourceConnector> connectors, SnapshotLoader snapshotLoader) {
        this.connectors = connectors;
        this.snapshotLoader = snapshotLoader;
    }

    public List<FeedItem> getFeed(String source, boolean onlyTrump, String search) {
        String normalizedSearch = search == null ? "" : search.trim().toLowerCase();

        return collectItems().stream()
            .filter(item -> matchesSource(item, source))
            .filter(item -> matchesTrump(item, onlyTrump))
            .filter(item -> matchesSearch(item, normalizedSearch))
            .map(this::decorate)
            .sorted(Comparator.comparingInt(item -> item.rankScore() == null ? 0 : item.rankScore()).reversed())
            .toList();
    }

    public FeedSummary getSummary() {
        List<FeedItem> items = getFeed("all", false, "");
        long trumpHeadlineCount = items.stream().filter(item -> item.trumpScore() >= 80).count();

        Map<String, Long> symbolCounts = items.stream()
            .flatMap(item -> item.symbols().stream())
            .collect(Collectors.groupingBy(symbol -> symbol, Collectors.counting()));

        List<SymbolMention> topSymbols = symbolCounts.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(5)
            .map(entry -> new SymbolMention(entry.getKey(), entry.getValue().intValue()))
            .toList();

        return new FeedSummary(
            items.size(),
            (int) trumpHeadlineCount,
            List.of(
                new SourceBreakdown("news", countBySource(items, "news")),
                new SourceBreakdown("x", countBySource(items, "x")),
                new SourceBreakdown("truth-social", countBySource(items, "truth-social"))
            ),
            topSymbols,
            Instant.now()
        );
    }

    public List<Watchlist> getWatchlists() {
        return List.of(
            new Watchlist(
                "wl-1",
                "Trump Pulse",
                "Only keep high-signal Trump-linked items from X, Truth Social and market news.",
                List.of("trumpScore >= 90", "source in [x, truth-social, news]"),
                "critical"
            ),
            new Watchlist(
                "wl-2",
                "Election Sensitive Sectors",
                "Highlight energy, defense, media and industrial names when election-linked narratives accelerate.",
                List.of("symbols intersects [XOM, HAL, LMT, DJT, CAT]", "engagement >= 80"),
                "high"
            ),
            new Watchlist(
                "wl-3",
                "China / Tariff Shock",
                "Track tariff and China-policy narratives that can impact semiconductors, logistics and exporters.",
                List.of("entities contains trade", "symbols intersects [AAPL, NVDA, FXI, UPS]"),
                "high"
            )
        );
    }

    public List<SourceStatus> getSourceStatuses() {
        Optional<CollectorSnapshot> snapshot = snapshotLoader.load();
        if (snapshot.isPresent() && snapshot.get().sourceStatuses() != null && !snapshot.get().sourceStatuses().isEmpty()) {
            return snapshot.get().sourceStatuses();
        }

        Instant now = Instant.now();
        return connectors.stream()
            .map(connector -> new SourceStatus(
                connector.source(),
                "embedded-fallback",
                "ok",
                now,
                connector.fetchItems().size(),
                "Collector snapshot not found. API is serving embedded seed data."
            ))
            .toList();
    }

    private List<FeedItem> collectItems() {
        Optional<CollectorSnapshot> snapshot = snapshotLoader.load();
        if (snapshot.isPresent() && snapshot.get().items() != null && !snapshot.get().items().isEmpty()) {
            return snapshot.get().items();
        }

        List<FeedItem> items = new ArrayList<>();
        for (SourceConnector connector : connectors) {
            items.addAll(connector.fetchItems());
        }
        return items;
    }

    private FeedItem decorate(FeedItem item) {
        return new FeedItem(
            item.id(),
            item.kind(),
            item.source(),
            item.platform(),
            item.title(),
            item.body(),
            item.author(),
            item.url(),
            item.publishedAt(),
            item.symbols(),
            item.entities(),
            item.engagement(),
            item.trumpScore(),
            item.sentiment(),
            rank(item),
            alertLevel(item.trumpScore())
        );
    }

    private boolean matchesSource(FeedItem item, String source) {
        return source == null || source.isBlank() || "all".equals(source) || item.source().equals(source);
    }

    private boolean matchesTrump(FeedItem item, boolean onlyTrump) {
        if (!onlyTrump) {
            return true;
        }
        return item.trumpScore() >= 80
            || item.entities().stream().anyMatch(entity -> entity.toLowerCase().contains("trump"));
    }

    private boolean matchesSearch(FeedItem item, String search) {
        if (search.isBlank()) {
            return true;
        }

        String haystack = String.join(
            " ",
            item.title(),
            item.body(),
            item.author(),
            item.platform(),
            String.join(" ", item.entities()),
            String.join(" ", item.symbols())
        ).toLowerCase();

        return haystack.contains(search);
    }

    private int rank(FeedItem item) {
        long ageMinutes = Math.max(1, Duration.between(item.publishedAt(), Instant.now()).toMinutes());
        int recencyScore = (int) Math.max(10, 120 - ageMinutes);
        int engagementScore = Math.min(item.engagement(), 2000) / 10;
        return (int) Math.round(item.trumpScore() * 0.55 + recencyScore * 0.25 + engagementScore * 0.2);
    }

    private String alertLevel(int trumpScore) {
        if (trumpScore >= 95) {
            return "high";
        }
        if (trumpScore >= 80) {
            return "medium";
        }
        return "watch";
    }

    private int countBySource(List<FeedItem> items, String source) {
        return (int) items.stream().filter(item -> item.source().equals(source)).count();
    }
}
