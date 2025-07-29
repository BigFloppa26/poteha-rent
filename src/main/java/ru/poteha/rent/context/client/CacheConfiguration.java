package ru.poteha.rent.context.client;

import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@EnableCaching
@Configuration
@RequiredArgsConstructor
public class CacheConfiguration {

    @Bean
    CacheManager embeddedCacheManager(CacheTtlProperties properties) {
        var caffeine = new CaffeineCacheManager();
        properties.getEmbedded().forEach((cacheName, duration) -> {
            caffeine.registerCustomCache(cacheName, Caffeine.newBuilder().expireAfterAccess(duration).build());
            log.info("Cached {} in {}", cacheName, duration);
        });
        return caffeine;
    }

    @Data
    @Component
    @ConfigurationProperties("cache")
    private static class CacheTtlProperties {
        private Map<String, Duration> embedded = new HashMap<>();
    }
}
