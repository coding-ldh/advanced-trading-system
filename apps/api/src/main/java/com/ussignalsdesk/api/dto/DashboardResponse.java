package com.ussignalsdesk.api.dto;

import java.util.List;
import java.util.Map;

public record DashboardResponse(
    FeedSummary summary,
    List<FeedItem> feed,
    List<Watchlist> watchlists,
    List<SourceStatus> sourceStatuses,
    Map<String, Object> activeFilters
) {
}
