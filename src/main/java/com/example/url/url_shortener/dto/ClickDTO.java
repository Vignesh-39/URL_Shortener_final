package com.example.url.url_shortener.dto;
import java.time.Instant;

public class ClickDTO {
    private Instant timestamp;
    private String referrer;
    private String country;
    public ClickDTO() {}
    public ClickDTO(Instant t, String r, String c){this.timestamp=t; this.referrer=r; this.country=c;}
    // getters/setters …
}
