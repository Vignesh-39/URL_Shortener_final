package com.example.url.url_shortener.dto;

import java.time.Instant;

public record ClickDTO(Instant timestamp, String referrer, String country) {}
