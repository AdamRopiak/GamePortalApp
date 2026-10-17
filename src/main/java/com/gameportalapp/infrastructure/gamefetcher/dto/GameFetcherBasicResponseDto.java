package com.gameportalapp.infrastructure.gamefetcher.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record GameFetcherBasicResponseDto(
        long id,
        String title,
        @JsonProperty("game_url")
        String gameUrl

) {
}
