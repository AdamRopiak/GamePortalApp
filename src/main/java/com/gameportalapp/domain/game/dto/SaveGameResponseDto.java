package com.gameportalapp.domain.game.dto;

import lombok.Builder;

@Builder
public record SaveGameResponseDto(Long id,
                                  String title,
                                  String gameUrl) {
}
