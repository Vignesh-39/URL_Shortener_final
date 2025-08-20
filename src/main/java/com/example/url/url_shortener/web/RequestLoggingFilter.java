package com.example.url.url_shortener.web;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.UUID;

@Component
public class RequestLoggingFilter implements Filter {
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        String id = UUID.randomUUID().toString().substring(0,8);
        long start = System.currentTimeMillis();
        log.info("[{}] {} {}", id, req.getMethod(), req.getRequestURI());
        chain.doFilter(request, response);
        log.info("[{}] completed in {} ms", id, System.currentTimeMillis() - start);
    }
}
