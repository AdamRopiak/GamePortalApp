package com.gameportalapp.domain.game.dto;

import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record GameDetailsResponseDto(
    Long id,
    String title,
    String thumbnail,
    String shortDescription,
    String description,
    String gameUrl,
    String genre,
    String platform,
    String developer,
    LocalDate releaseDate,
    String profileUrl,
    SystemRequirmentsDto minimumSystemRequirements,
    List<ScreenShotsDto> screenshots) {
}
