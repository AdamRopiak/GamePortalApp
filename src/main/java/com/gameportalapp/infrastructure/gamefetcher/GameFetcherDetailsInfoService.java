package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

@Configuration
@AllArgsConstructor
@Log4j2
class GameFetcherDetailsInfoService {

    private final WebClient webClient;

    public List<GameFetcherDetailsResponseDto> fetchGameDetailsInfo(List<Long> gameIds) {
            if(gameIds.isEmpty()) {
                return Collections.emptyList();
            }

        List<GameFetcherDetailsResponseDto> results = Flux.fromIterable(gameIds)
                .delayElements(Duration.ofMillis(150))
                .flatMap(this::fetchSingleGameInfoFromRemote)
                .collectList()
                .block();

        return results;
    }


    Mono<GameFetcherDetailsResponseDto> fetchSingleGameInfoFromRemote(Long id) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("www.mmobomb.com")
                        .port(80)
                        .path("api1/game")
                        .queryParam("id", id)
                        .build())
                .retrieve()
                .bodyToMono(GameFetcherDetailsResponseDto.class)
                .onErrorResume(error ->{
                    log.error("Error during fetch data for game with id: " + id);
                    log.error(error.getMessage());
                    return Mono.empty();
                });
    }
}
