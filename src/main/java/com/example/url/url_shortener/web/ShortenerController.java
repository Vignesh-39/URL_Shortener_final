package com.example.url.url_shortener.web;

import com.example.url.url_shortener.dto.CreateShortUrlRequest;
import com.example.url.url_shortener.dto.CreateShortUrlResponse;
import com.example.url.url_shortener.dto.StatsResponse;
import com.example.url.url_shortener.model.UrlMapping;
import com.example.url.url_shortener.service.ShortenerService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shorturls")
public class ShortenerController {

    private final ShortenerService service;

    public ShortenerController(ShortenerService service) {
        this.service = service;
    }

    // Health/debug
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<CreateShortUrlResponse> create(@Valid @RequestBody CreateShortUrlRequest body) {
        UrlMapping m = service.createMapping(body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateShortUrlResponse(service.shortLink(m.getShortcode()), m.getExpiryAt()));
    }

    @GetMapping(value = "/{code}", produces = MediaType.APPLICATION_JSON_VALUE)
    public StatsResponse stats(@PathVariable String code) {
        return service.stats(code);
    }
}
