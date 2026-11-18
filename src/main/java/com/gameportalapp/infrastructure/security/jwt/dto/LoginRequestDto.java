package com.gameportalapp.infrastructure.security.jwt.dto;

import lombok.Builder;

@Builder
public record LoginRequestDto(
        String userName,
        String password
) {
}
