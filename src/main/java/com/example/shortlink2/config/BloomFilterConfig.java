package com.example.shortlink2.config;

import org.redisson.api.RBloomFilter;
import org.redisson.api.RedissonClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BloomFilterConfig {

    @Bean
    public RBloomFilter<String> shortCodeBloomFilter(RedissonClient redissonClient) {
        // 创建布隆过滤器，名为 "shortCodeFilter"
        RBloomFilter<String> bloomFilter = redissonClient.getBloomFilter("shortCodeFilter");

        // 初始化：预计插入 100 万条数据，误判率 1%
        bloomFilter.tryInit(1000000L, 0.01);

        return bloomFilter;
    }
}