package com.gameportalapp.infrastructure.security.logincontroller.dto;

import lombok.Builder;

@Builder
public record LoginResponseDto(String token) {
}
