package com.gameportalapp.infrastructure.gamefetcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GameFetcherScreenShotsDto(
        Long id,
        String image
) {
}
