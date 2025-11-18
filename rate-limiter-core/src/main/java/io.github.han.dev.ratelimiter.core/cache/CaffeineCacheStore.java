package io.github.han.dev.ratelimiter.core.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;

@Slf4j
public class CaffeineCacheStore implements RateLimiterStore {
    private final Cache<String, Object> cache;
    public CaffeineCacheStore(long size, long expireSeconds) {
        this.cache = Caffeine.newBuilder()
                .maximumSize(size)
                .expireAfterWrite(expireSeconds, TimeUnit.SECONDS)
                .build();
    }


    @Override
    public <T> void put(String key, T value, long ttlSeconds) {
        cache.put(key, value);
    }

    @Override
    public <T> T get(String key, Class<T> type) {
        return (T) cache.getIfPresent(key);
    }

    @Override
    public void evict(String key) {
        cache.invalidate(key);
    }
}
