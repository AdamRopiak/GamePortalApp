package com.gameportalapp.gamefetcher;

import com.gameportalapp.gamefetcher.dto.GameFetcherDetailsDto;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Configuration
@AllArgsConstructor
public class GameFetcherDetailsInfoService {

    private final WebClient webClient;

    public GameFetcherDetailsDto fetchGameInfoFromRemote(Long id){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("www.mmobomb.com")
                        .port(80)
                        .path("api1/game")
                        .queryParam("id", id)
                        .build())
                .retrieve()
                .bodyToMono(GameFetcherDetailsDto.class)
                .block();
    }
}
