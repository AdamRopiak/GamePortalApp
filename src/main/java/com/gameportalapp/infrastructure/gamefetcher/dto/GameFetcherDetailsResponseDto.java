package com.gameportalapp.infrastructure.gamefetcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record GameFetcherDetailsResponseDto(
        Long id,
        String title,
        String thumbnail,
        @JsonProperty("short_description")
        String shortDescription,
        String description,
        @JsonProperty("game_url")
        String gameUrl,
        String genre,
        String platform,
        String developer,
        @JsonProperty("release_date")
        LocalDate releaseDate,
        @JsonProperty("profile_url")
        String profileUrl,
        @JsonProperty("minimum_system_requirements")
        GameFetcherSystemRequirmentsDto minimumSystemRequirements,
        List<GameFetcherScreenShotsDto> screenshots

) {
}
