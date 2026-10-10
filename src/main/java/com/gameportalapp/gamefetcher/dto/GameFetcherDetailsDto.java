package com.gameportalapp.gamefetcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GameFetcherDetailsDto(
        int id,
        String title,
        String thumbnail,
        String short_description,
        String description,
        String game_url,
        String genre,
        String platform,
        String developer,
        String release_date,
        String profile_url,
        SystemRequirmentsDto minimum_system_requirements,
        List<ScreenShotsDto> screenshots

) {
}
