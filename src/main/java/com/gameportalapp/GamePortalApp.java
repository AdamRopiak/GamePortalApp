package com.gameportalapp;

import com.gameportalapp.gamefetcher.GameFetcherBasicInfoService;
import com.gameportalapp.gamefetcher.GameFetcherDetailsInfoService;
import com.gameportalapp.gamefetcher.dto.GameFetcherBasicDto;
import com.gameportalapp.gamefetcher.dto.GameFetcherDetailsDto;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;

import java.util.List;

@SpringBootApplication
@Log4j2
public class GamePortalApp {
	@Autowired
	GameFetcherBasicInfoService gameFetcherBasicInfoService;
	@Autowired
	GameFetcherDetailsInfoService gameFetcherDetailsInfoService;

	public static void main(String[] args) {
		SpringApplication.run(GamePortalApp.class, args);
	}

	@EventListener(ApplicationStartedEvent.class)
	public void makeQueryRequest() {
		List<GameFetcherBasicDto> randomReposne = gameFetcherBasicInfoService.fetchGamesFromRemote();
		for (GameFetcherBasicDto random : randomReposne) {
			log.info("Result:");
			log.info(random);
		}
		GameFetcherDetailsDto gameFetcherDetailsDto = gameFetcherDetailsInfoService.fetchGameInfoFromRemote(1238L);
		log.info("Single Game Details:");
		log.info(gameFetcherDetailsDto);

	}

}
