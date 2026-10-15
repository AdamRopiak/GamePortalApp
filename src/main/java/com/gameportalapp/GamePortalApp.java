package com.gameportalapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class GamePortalApp {


	public static void main(String[] args) {
		SpringApplication.run(GamePortalApp.class, args);
	}


}
