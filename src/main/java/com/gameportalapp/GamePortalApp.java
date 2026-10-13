package com.gameportalapp;

import com.gameportalapp.infrastructure.gamefetcher.GameFetcherService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@Log4j2
public class GamePortalApp {

	@Autowired
	GameFetcherService gameFetcherService;
	public static void main(String[] args) {
		SpringApplication.run(GamePortalApp.class, args);
	}


}
