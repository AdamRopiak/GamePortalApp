package com.gameportalapp.domain.game.dto;

import lombok.Builder;

@Builder
public record ListOfGamesInfoDto(
        String thumbnail,
        String title,
        String shortDescription
) {
}
