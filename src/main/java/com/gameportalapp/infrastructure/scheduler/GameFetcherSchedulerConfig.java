package com.gameportalapp.infrastructure.scheduler;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
@ConditionalOnProperty(name="spring.game.fetcher.scheduler.enabled", matchIfMissing = false)
public class GameFetcherSchedulerConfig {
}
