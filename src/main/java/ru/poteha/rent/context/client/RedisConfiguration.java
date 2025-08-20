package ru.poteha.rent.context.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

@Slf4j
@EnableCaching
@Configuration
@RequiredArgsConstructor
public class RedisConfiguration {

}
