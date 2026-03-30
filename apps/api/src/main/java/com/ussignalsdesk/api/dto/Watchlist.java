package com.ussignalsdesk.api.dto;

import java.util.List;

public record Watchlist(
    String id,
    String name,
    String description,
    List<String> rules,
    String priority
) {
}
