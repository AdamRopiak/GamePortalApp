package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicDto;
import lombok.AllArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@AllArgsConstructor
class GameFetcherBasicInfoService {

    private final RestClient restClient;

    public List<GameFetcherBasicDto> fetchGamesFromRemote(){
        return restClient.get()
                .uri("/games")
                .retrieve()
                .body(new ParameterizedTypeReference<List<GameFetcherBasicDto>>() {
                });
    }
}
