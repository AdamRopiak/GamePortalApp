package com.gameportalapp.domain.game.dto;

import lombok.Builder;

@Builder
public record SystemRequirmentsDto(
        String os,
        String processor,
        String memory,
        String graphics,
        String storage
) {
}
