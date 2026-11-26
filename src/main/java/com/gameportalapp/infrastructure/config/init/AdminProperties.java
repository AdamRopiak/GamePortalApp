package com.gameportalapp.infrastructure.config.init;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(value="admin.properties")
public record AdminProperties (
        String adminEmail,
        String password,
        String nickname,
        String name
){
}
