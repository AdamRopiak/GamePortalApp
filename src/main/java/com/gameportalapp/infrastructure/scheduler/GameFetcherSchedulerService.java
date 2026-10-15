package com.gameportalapp.infrastructure.scheduler;

import com.gameportalapp.infrastructure.gamefetcher.GameFetcherService;
import com.gameportalapp.infrastructure.gamefetcher.dto.SavedGamesResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@Log4j2
@AllArgsConstructor
public class GameFetcherSchedulerService {

    private final GameFetcherService gameFetcherService;

    @Scheduled(fixedDelayString = "${spring.game.fetcher.scheduler.delay}")
    public void scheduleGameFetcher() {
        log.info("Fetching games started");
        List<SavedGamesResponseDto> savedGamesResponseDtos = gameFetcherService.fetchGameListAndSaveInDatabase();
        log.info("Fetched: " + savedGamesResponseDtos.size() + " games");
    }
}
