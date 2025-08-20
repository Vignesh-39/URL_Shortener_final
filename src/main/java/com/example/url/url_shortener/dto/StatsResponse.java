package com.example.url.url_shortener.dto;

import java.time.Instant;
import java.util.List;

public record StatsResponse(
        String shortcode,
        String originalUrl,
        Instant createdAt,
        Instant expiry,
        long totalClicks,
        List<ClickDTO> clicks
) {}
