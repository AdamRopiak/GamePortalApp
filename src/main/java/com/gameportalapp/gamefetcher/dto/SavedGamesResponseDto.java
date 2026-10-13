package com.gameportalapp.gamefetcher.dto;

import lombok.Builder;

@Builder
public record SavedGamesResponseDto(
        String title,
        String gameUrl
) {
}
