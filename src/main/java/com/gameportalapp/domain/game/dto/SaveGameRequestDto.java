package com.gameportalapp.domain.game.dto;

import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record SaveGameRequestDto(
        String profileUrl,
        String gameName,
        String thumbnail,
        String shortDescription,
        String description,
        String gameUrl,
        String genre,
        String platform,
        String developer,
        LocalDate releaseDate,
        SystemRequirmentsDto systemRequirements,
        List<ScreenShotRequestDto> screenShotsDtos
) {
}
