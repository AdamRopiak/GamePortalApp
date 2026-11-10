package com.gameportalapp.infrastructure.crud.gamecontroller.dto;

import lombok.Builder;

@Builder
public record PostGameResponseDto(Long gameId,
                                  String title,
                                  String gameUrl) {
}
