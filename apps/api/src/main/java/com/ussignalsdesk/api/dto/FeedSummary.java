package com.ussignalsdesk.api.dto;

import java.time.Instant;
import java.util.List;

public record FeedSummary(
    int headlineCount,
    int trumpHeadlineCount,
    List<SourceBreakdown> sourceBreakdown,
    List<SymbolMention> topSymbols,
    Instant lastUpdatedAt
) {
}
