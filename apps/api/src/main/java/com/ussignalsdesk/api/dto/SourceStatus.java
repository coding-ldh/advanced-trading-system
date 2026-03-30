package com.ussignalsdesk.api.dto;

import java.time.Instant;

public record SourceStatus(
    String source,
    String collectorMode,
    String status,
    Instant collectedAt,
    int itemCount,
    String note
) {
}
