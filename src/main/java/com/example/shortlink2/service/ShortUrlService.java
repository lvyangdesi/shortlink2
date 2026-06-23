package com.example.shortlink2.service;

import com.example.shortlink2.entity.UrlMapping;
import com.example.shortlink2.mapper.ShortUrlMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShortUrlService {

    @Autowired
    private ShortUrlMapper shortUrlMapper;

    private String generateShortCode() {
        long timestamp = System.currentTimeMillis();
        int random = (int) (Math.random() * 1000);
        return Long.toHexString(timestamp) + Integer.toHexString(random);
    }

    public String createShortUrl(String longUrl) {
        String shortCode = generateShortCode();
        UrlMapping mapping = new UrlMapping(shortCode, longUrl);
        shortUrlMapper.insert(mapping);
        return "http://localhost:8080/api/" + shortCode;
    }

    public String getLongUrl(String shortCode) {
        UrlMapping mapping = shortUrlMapper.findByShortCode(shortCode);
        return mapping != null ? mapping.getLongUrl() : null;
    }
}