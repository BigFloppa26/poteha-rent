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

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@EnableCaching
@Configuration
@RequiredArgsConstructor
public class CacheConfiguration {

    @Bean
    CacheManager embeddedCacheManager(CacheProperties props) {
        var caffeine = new CaffeineCacheManager();
        props.getEmbedded().forEach((name, duration) -> {
            caffeine.registerCustomCache(name, Caffeine.newBuilder().expireAfterAccess(duration).build());
            log.info("Инициализация embedded-кеша \"{}\" [TTL: {}]", name, duration);
        });
        return caffeine;
    }

    @Bean
    @ConfigurationProperties("cache")
    CacheProperties cacheProperties() {
        return new CacheProperties();
    }

    @Data
    private static class CacheProperties {
        private Map<String, Duration> embedded = new HashMap<>();
    }
}
