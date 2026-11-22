package com.gameportalapp.infrastructure.security.logincontroller.dto;

import lombok.Builder;

@Builder
public record LoginRequestDto(
        String userName,
        String password
) {
}
