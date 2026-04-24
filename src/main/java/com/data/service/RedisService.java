package com.data.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    public RedisService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // Increment score
    public void incrementScore(String key, int value) {
        redisTemplate.opsForValue().increment(key, value);
    }

    // Get value
    public String getValue(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // Set with TTL
    public void setWithExpiry(String key, String value, long seconds) {
        redisTemplate.opsForValue().set(key, value, seconds, TimeUnit.SECONDS);
    }

    // Check exists
    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
    
    public Long incrementAndGet(String key) {
        return redisTemplate.opsForValue().increment(key);
    }
    
    public void setCooldown(String key, long seconds) {
        redisTemplate.opsForValue().set(key, "1", seconds, TimeUnit.SECONDS);
    }

    public void pushToQueue(String key, String value) {
        redisTemplate.opsForList().rightPush(key, value);
    }

    public String popFromQueue(String key) {
        return redisTemplate.opsForList().leftPop(key);
    }
}