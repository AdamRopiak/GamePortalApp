package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Configuration
@AllArgsConstructor
@Log4j2
class GameFetcherDetailsInfoService implements  GameFetcherDetailsInterface {

    private final RestClient restClient;

    @Override
    public List<GameFetcherDetailsResponseDto> fetchGameDetailsInfo(List<Long> gameIds) {
        List<GameFetcherDetailsResponseDto> results = new ArrayList<>();

        for (Long id : gameIds) {
            try {
                GameFetcherDetailsResponseDto details = restClient.get()
                        .uri("/game?id={id}", id)
                        .retrieve()
                        .body(GameFetcherDetailsResponseDto.class);
                if (details != null) {
                    results.add(details);
                }
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error("Wątek pobierający dane gier został przerwany", e);
                break;
            } catch (Exception e) {
                log.error("Nie udało się pobrać szczegółów dla gry o ID: {}", id, e);
            }
        }

        return results;
    }
}
