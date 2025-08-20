package com.example.url.url_shortener.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "click_event")
public class ClickEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mapping_id")
    private UrlMapping mapping;

    @Column(nullable = false)
    private Instant clickedAt;

    private String referer;
    private String ip;
    private String country;

    public ClickEvent() {}

    public ClickEvent(UrlMapping mapping, Instant clickedAt, String referer, String ip, String country) {
        this.mapping = mapping;
        this.clickedAt = clickedAt;
        this.referer = referer;
        this.ip = ip;
        this.country = country;
    }

    public Long getId() { return id; }
    public UrlMapping getMapping() { return mapping; }
    public void setMapping(UrlMapping mapping) { this.mapping = mapping; }
    public Instant getClickedAt() { return clickedAt; }
    public void setClickedAt(Instant clickedAt) { this.clickedAt = clickedAt; }
    public String getReferer() { return referer; }
    public void setReferer(String referer) { this.referer = referer; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
