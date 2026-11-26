package com.gameportalapp;

import com.gameportalapp.infrastructure.config.init.AdminProperties;
import com.gameportalapp.infrastructure.security.jwt.JwtConfigurationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


@SpringBootApplication
@EnableConfigurationProperties(value = {JwtConfigurationProperties.class, AdminProperties.class})
public class GamePortalApp {


	public static void main(String[] args) {
		SpringApplication.run(GamePortalApp.class, args);
	}


}
