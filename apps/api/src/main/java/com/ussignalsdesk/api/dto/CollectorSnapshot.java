package com.ussignalsdesk.api.dto;

import java.time.Instant;
import java.util.List;

public record CollectorSnapshot(
    Instant generatedAt,
    List<SourceStatus> sourceStatuses,
    List<FeedItem> items
) {
}
