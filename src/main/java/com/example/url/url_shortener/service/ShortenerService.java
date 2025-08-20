package com.example.url.url_shortener.service;

import com.example.url.url_shortener.dto.*;
import com.example.url.url_shortener.exception.*;
import com.example.url.url_shortener.model.*;
import com.example.url.url_shortener.repo.*;
import com.example.url.url_shortener.repo.ClickEventRepository;
import com.example.url.url_shortener.repo.UrlMappingRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.net.URI;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class ShortenerService {
    private final UrlMappingRepository mapRepo;
    private final ClickEventRepository clickRepo;
    private final ShortcodeGenerator gen;
    private final Pattern shortcodePattern;
    private final int defaultValidity;
    private final String baseUrl;

    public ShortenerService(UrlMappingRepository m, ClickEventRepository c, ShortcodeGenerator g,
                            @Value("${app.shortcodeRegex}") String regex,
                            @Value("${app.defaultValidityMinutes:30}") int def,
                            @Value("${app.baseUrl}") String baseUrl) {
        this.mapRepo = m; this.clickRepo = c; this.gen = g;
        this.shortcodePattern = Pattern.compile(regex);
        this.defaultValidity = def; this.baseUrl = baseUrl;
    }

    private boolean isValidUrl(String url){
        try { var u = URI.create(url); return StringUtils.hasText(u.getScheme()) && StringUtils.hasText(u.getHost()); }
        catch(Exception e){ return false; }
    }

    @Transactional
    public UrlMapping createMapping(CreateShortUrlRequest req){
        if(!isValidUrl(req.getUrl())) throw new BadRequestException("Invalid URL format");

        int minutes = req.getValidity() != null ? req.getValidity() : defaultValidity;
        if(minutes <= 0) throw new BadRequestException("validity must be positive");

        String code = req.getShortcode();
        if(StringUtils.hasText(code)){
            if(!shortcodePattern.matcher(code).matches()) throw new BadRequestException("shortcode is invalid");
            if(mapRepo.existsByShortcode(code)) throw new BadRequestException("shortcode already in use");
        }else{
            do { code = gen.generate(6); } while(mapRepo.existsByShortcode(code));
        }

        Instant now = Instant.now();
        UrlMapping m = new UrlMapping(code, req.getUrl(), now, now.plus(minutes, ChronoUnit.MINUTES));
        return mapRepo.save(m);
    }

    @Transactional
    public String resolveAndRecord(String code, HttpServletRequest req){
        UrlMapping m = mapRepo.findByShortcode(code).orElseThrow(() -> new NotFoundException("shortcode not found"));
        if(Instant.now().isAfter(m.getExpiryAt())) throw new GoneException("short link expired");

        String ref = req.getHeader("Referer");
        String ip = req.getRemoteAddr();
        String country = req.getHeader("X-Country");  // optional; can be added by a proxy
        clickRepo.save(new ClickEvent(m, Instant.now(), ref, ip, country));
        return m.getOriginalUrl();
    }

    public String shortLink(String code){ return baseUrl + "/r/" + code; }

    @Transactional(readOnly = true)
    public StatsResponse stats(String code){
        UrlMapping m = mapRepo.findByShortcode(code).orElseThrow(() -> new NotFoundException("shortcode not found"));
        List<ClickDTO> details = m.getClicks().stream()
                .map(c -> new ClickDTO(c.getClickedAt(), c.getReferer(), c.getCountry()))
                .collect(Collectors.toList());
        return new StatsResponse(m.getShortcode(), m.getOriginalUrl(), m.getCreatedAt(), m.getExpiryAt(), m.getClicks().size(), details);
    }
}
