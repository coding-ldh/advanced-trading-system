package com.ussignalsdesk.api.dto;

import java.time.Instant;
import java.util.List;

public record FeedItem(
    String id,
    String kind,
    String source,
    String platform,
    String title,
    String body,
    String author,
    String url,
    Instant publishedAt,
    List<String> symbols,
    List<String> entities,
    int engagement,
    int trumpScore,
    String sentiment,
    Integer rankScore,
    String alertLevel
) {
}
