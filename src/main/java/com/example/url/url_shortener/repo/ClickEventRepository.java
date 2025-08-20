package com.example.url.url_shortener.repo;

import com.example.url.url_shortener.model.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {}
