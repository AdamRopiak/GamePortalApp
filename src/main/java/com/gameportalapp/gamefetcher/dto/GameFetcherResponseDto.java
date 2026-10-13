package com.gameportalapp.gamefetcher.dto;

import lombok.Builder;

@Builder
public record GameFetcherResponseDto(
        int id,
        String title,
        String gameUrl
) {
}
