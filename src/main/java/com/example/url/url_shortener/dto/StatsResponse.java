package com.example.url.url_shortener.dto;
import java.time.Instant;
import java.util.List;

public class StatsResponse {
    private String shortcode;
    private String originalUrl;
    private Instant createdAt;
    private Instant expiry;
    private long totalClicks;
    private List<ClickDTO> clicks;
    public StatsResponse() {}
    public StatsResponse(String sc, String url, Instant created, Instant exp, long total, List<ClickDTO> details){
        this.shortcode=sc; this.originalUrl=url; this.createdAt=created; this.expiry=exp; this.totalClicks=total; this.clicks=details;
    }
    // getters/setters …
}
