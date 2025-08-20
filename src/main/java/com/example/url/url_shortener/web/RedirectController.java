package com.example.url.url_shortener.web;

import com.example.url.url_shortener.service.ShortenerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class RedirectController {
    private final ShortenerService service;
    public RedirectController(ShortenerService s){ this.service = s; }

    @GetMapping("/r/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code, HttpServletRequest req){
        String target = service.resolveAndRecord(code, req);
        return ResponseEntity.status(302).header(HttpHeaders.LOCATION, target).build();
    }
}
