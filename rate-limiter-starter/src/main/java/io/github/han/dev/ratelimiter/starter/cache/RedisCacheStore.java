package io.github.han.dev.ratelimiter.starter.cache;

import io.github.han.dev.ratelimiter.core.cache.RateLimiterStore;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

@Slf4j
public class RedisCacheStore implements RateLimiterStore {

    private final RedisTemplate<String, Object> redis;

    public RedisCacheStore(RedisTemplate redis) {
        this.redis = redis;
    }

    @Override
    public <T> void put(String key, T value, long ttlSeconds) {
        redis.opsForValue().set(key, value, ttlSeconds, TimeUnit.SECONDS);
    }

    @Override
    public <T> T get(String key, Class<T> type) {
        return (T) redis.opsForValue().get(key);
    }

    @Override
    public void evict(String key) {
        redis.delete(key);
    }
}
