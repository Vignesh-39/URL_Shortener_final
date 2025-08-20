package com.example.url.url_shortener.repo;

import com.example.url.url_shortener.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
    Optional<UrlMapping> findByShortcode(String shortcode);
    boolean existsByShortcode(String shortcode);
}
