package com.example.url.url_shortener.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CreateShortUrlRequest {

    @NotBlank(message = "url is required")
    private String url;

    @Min(value = 1, message = "validity must be >= 1 minute")
    @Max(value = 525600, message = "validity too large")
    private Integer validity; // minutes, optional

    private String shortcode; // optional

    public CreateShortUrlRequest() {}

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Integer getValidity() { return validity; }
    public void setValidity(Integer validity) { this.validity = validity; }

    public String getShortcode() { return shortcode; }
    public void setShortcode(String shortcode) { this.shortcode = shortcode; }
}
