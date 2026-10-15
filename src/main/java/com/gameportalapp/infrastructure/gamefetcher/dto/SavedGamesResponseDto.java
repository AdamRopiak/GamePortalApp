package com.gameportalapp.infrastructure.gamefetcher.dto;

import lombok.Builder;

@Builder
public record SavedGamesResponseDto(
        String title,
        String gameUrl
) {
}
