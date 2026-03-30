package com.ussignalsdesk.api.controller;

import com.ussignalsdesk.api.dto.DashboardResponse;
import com.ussignalsdesk.api.dto.FeedItem;
import com.ussignalsdesk.api.dto.FeedSummary;
import com.ussignalsdesk.api.dto.SourceStatus;
import com.ussignalsdesk.api.dto.Watchlist;
import com.ussignalsdesk.api.service.AggregationService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class FeedController {

    private final AggregationService aggregationService;

    public FeedController(AggregationService aggregationService) {
        this.aggregationService = aggregationService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "ok",
            "service", "US Signals Desk API"
        );
    }

    @GetMapping("/feed")
    public Map<String, Object> getFeed(
        @RequestParam(defaultValue = "all") String source,
        @RequestParam(name = "only_trump", defaultValue = "true") boolean onlyTrump,
        @RequestParam(defaultValue = "") String search
    ) {
        List<FeedItem> items = aggregationService.getFeed(source, onlyTrump, search);
        return Map.of(
            "filters", Map.of(
                "source", source,
                "only_trump", onlyTrump,
                "search", search
            ),
            "total", items.size(),
            "items", items
        );
    }

    @GetMapping("/summary")
    public FeedSummary getSummary() {
        return aggregationService.getSummary();
    }

    @GetMapping("/watchlists")
    public List<Watchlist> getWatchlists() {
        return aggregationService.getWatchlists();
    }

    @GetMapping("/sources")
    public List<SourceStatus> getSources() {
        return aggregationService.getSourceStatuses();
    }

    @GetMapping("/dashboard")
    public DashboardResponse getDashboard(
        @RequestParam(defaultValue = "all") String source,
        @RequestParam(name = "only_trump", defaultValue = "true") boolean onlyTrump,
        @RequestParam(defaultValue = "") String search
    ) {
        return new DashboardResponse(
            aggregationService.getSummary(),
            aggregationService.getFeed(source, onlyTrump, search),
            aggregationService.getWatchlists(),
            aggregationService.getSourceStatuses(),
            Map.of(
                "source", source,
                "onlyTrump", onlyTrump,
                "search", search
            )
        );
    }
}
