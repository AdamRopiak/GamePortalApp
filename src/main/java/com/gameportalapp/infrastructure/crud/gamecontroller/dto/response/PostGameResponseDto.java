package com.gameportalapp.infrastructure.crud.gamecontroller.dto.response;

import lombok.Builder;

@Builder
public record PostGameResponseDto(Long gameId,
                                  String title,
                                  String gameUrl) {
}
