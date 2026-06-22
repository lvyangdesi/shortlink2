package com.example.shortlink2.controller;

import com.example.shortlink2.service.ShortUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@RequestMapping("/api")  // ← 加上这行！
public class ShortUrlController {

    @Autowired
    private ShortUrlService shortUrlService;

    @PostMapping("/create")
    public String createShortUrl(@RequestParam("url") String longUrl) {
        if (longUrl == null || longUrl.isEmpty()) {
            return "URL不能为空哦！(｀へ´)";
        }
        return shortUrlService.createShortUrl(longUrl);
    }

    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable String shortCode, HttpServletResponse response) throws IOException {
        String longUrl = shortUrlService.getLongUrl(shortCode);
        if (longUrl == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("短链接不存在啦！(╥﹏╥)");
            return;
        }
        response.sendRedirect(longUrl);
    }
}