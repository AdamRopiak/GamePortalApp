package com.gameportalapp.infrastructure.gamefetcher;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;


@Configuration
public class RestClientConfig {

    @Bean
    public RestClient mmoBombRestClient() {
        return RestClient.builder()
                .baseUrl("https://www.mmobomb.com/api1")
                .defaultHeader("Accept", "application/json")
                .build();
    }
}

