package com.example.url.url_shortener.dto;
import java.time.Instant;

public class CreateShortUrlResponse {
    private String shortLink;
    private Instant expiry;
    public CreateShortUrlResponse() {}
    public CreateShortUrlResponse(String link, Instant exp) { this.shortLink = link; this.expiry = exp; }
    // getters/setters …
}
