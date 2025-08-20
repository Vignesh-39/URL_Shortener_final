package com.example.url.url_shortener.dto;

import java.time.Instant;

public record CreateShortUrlResponse(String shortLink, Instant expiry) {}
