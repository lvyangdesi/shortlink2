package com.example.shortlink2.service;

import com.example.shortlink2.entity.UrlMapping;
import com.example.shortlink2.mapper.ShortUrlMapper;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBloomFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class ShortUrlService {

    @Autowired
    private ShortUrlMapper shortUrlMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private RBloomFilter<String> shortCodeBloomFilter;  // 注入布隆过滤器

    private static final String CACHE_KEY_PREFIX = "short:";

    // 创建短链接（写入数据库 + 加入布隆过滤器）
    public String createShortUrl(String longUrl) {
        String shortCode = generateShortCode();
        UrlMapping mapping = new UrlMapping(shortCode, longUrl);
        shortUrlMapper.insert(mapping);

        // ✅ 把短码加入布隆过滤器（关键！）
        shortCodeBloomFilter.add(shortCode);

        // 写入 Redis 缓存
        String cacheKey = CACHE_KEY_PREFIX + shortCode;
        redisTemplate.opsForValue().set(cacheKey, longUrl, 7, TimeUnit.DAYS);

        return "http://localhost:8080/api/" + shortCode;
    }

    public String getLongUrl(String shortCode) {
        String cacheKey = CACHE_KEY_PREFIX + shortCode;
        long start = System.currentTimeMillis();

        // 🚀 第一步：布隆过滤器判断（拦截不存在的短码！）
        if (!shortCodeBloomFilter.contains(shortCode)) {
            log.info("🚫 布隆过滤器拦截不存在的短码：{}，耗时：{} ms", shortCode, System.currentTimeMillis() - start);
            return null;  // 直接返回 404，不查 Redis，不查 MySQL！
        }

        // 第二步：查 Redis
        String longUrl = (String) redisTemplate.opsForValue().get(cacheKey);
        if (longUrl != null) {
            log.info("✅ 缓存命中！短码：{}，耗时：{} ms", shortCode, System.currentTimeMillis() - start);
            return longUrl;
        }

        // 第三步：查 MySQL（走到这步说明数据一定存在，但缓存失效了）
        UrlMapping mapping = shortUrlMapper.findByShortCode(shortCode);
        if (mapping != null) {
            log.info("❌ 缓存未命中，查询 MySQL，短码：{}，耗时：{} ms", shortCode, System.currentTimeMillis() - start);
            redisTemplate.opsForValue().set(cacheKey, mapping.getLongUrl(), 7, TimeUnit.DAYS);
            return mapping.getLongUrl();
        }

        // 理论上不会走到这里（布隆过滤器已经拦截了）
        return null;
    }

    private String generateShortCode() {
        long timestamp = System.currentTimeMillis();
        int random = (int) (Math.random() * 1000);
        return Long.toHexString(timestamp) + Integer.toHexString(random);
    }
}