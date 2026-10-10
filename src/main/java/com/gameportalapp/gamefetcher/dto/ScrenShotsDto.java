package com.gameportalapp.gamefetcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ScrenShotsDto(
        int id,
        String image
) {
}
