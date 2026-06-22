package com.example.shortlink2.service;

import com.example.shortlink2.entity.UrlMapping;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ShortUrlService {
    private final Map<String, UrlMapping> urlMap = new ConcurrentHashMap<>();

    private String generateShortCode() {
        long timestamp = System.currentTimeMillis();
        int random = (int) (Math.random() * 1000);
        return Long.toHexString(timestamp) + Integer.toHexString(random);
    }

    public String createShortUrl(String longUrl) {
        String shortCode = generateShortCode();
        UrlMapping mapping = new UrlMapping(shortCode, longUrl);
        urlMap.put(shortCode, mapping);
        return "http://localhost:8080/api/" + shortCode;
    }

    public String getLongUrl(String shortCode) {
        UrlMapping mapping = urlMap.get(shortCode);
        if (mapping == null) return null;
        return mapping.getLongUrl();
    }
}
