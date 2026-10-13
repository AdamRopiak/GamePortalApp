package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicDto;
import lombok.AllArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@AllArgsConstructor
class GameFetcherBasicInfoService {

    private final WebClient webClient;

    public List<GameFetcherBasicDto> fetchGamesFromRemote(){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("www.mmobomb.com")
                        .port(80)
                        .path("api1/games")
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<GameFetcherBasicDto>>(){})
                .block();
    }



}
