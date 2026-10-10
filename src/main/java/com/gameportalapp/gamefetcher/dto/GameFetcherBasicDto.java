package com.gameportalapp.gamefetcher.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GameFetcherBasicDto(
        int id,
        String title,
        String game_url

) {
}
