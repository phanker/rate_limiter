package io.github.han.dev.ratelimiter.core.cache;

public interface RateLimiterStore  {
    <T> void put(String key, T value, long ttlSeconds);
    <T> T get(String key, Class<T> type);
    void evict(String key);
}