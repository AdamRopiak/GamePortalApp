package com.gameportalapp.domain.game.dto;

import lombok.Builder;

@Builder
public record ScreenShotsDto(Long id,
                             String image) {
}
