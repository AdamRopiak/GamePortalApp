package com.gameportalapp.domain.game.dto;

public record SystemRequirmentsDto(
        String os,
        String processor,
        String memory,
        String graphics,
        String storage
) {
}
