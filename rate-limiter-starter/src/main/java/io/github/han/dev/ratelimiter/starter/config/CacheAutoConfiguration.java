package io.github.han.dev.ratelimiter.starter.config;

import io.github.han.dev.ratelimiter.core.cache.CaffeineCacheStore;
import io.github.han.dev.ratelimiter.core.cache.RateLimiterStore;
import io.github.han.dev.ratelimiter.starter.cache.RedisCacheStore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
@ConditionalOnClass(RateLimiterStore.class)
@EnableConfigurationProperties(CacheProperties.class)
public class CacheAutoConfiguration {

    @Bean
    @ConditionalOnProperty(name = "cache.type", havingValue = "caffeine", matchIfMissing = true)
    public RateLimiterStore caffeineCache(CacheProperties props) {
        return new CaffeineCacheStore(props.getSize(), props.getExpire());
    }

    @Bean
    @ConditionalOnProperty(name = "cache.type", havingValue = "redis")
    public RateLimiterStore redisCache(StringRedisTemplate redisTemplate) {
        return new RedisCacheStore(redisTemplate);
    }
}
