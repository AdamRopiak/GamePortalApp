package com.gameportalapp.infrastructure.security.jwt.dto;

import lombok.Builder;

@Builder
public record JwtAuthenticatedUser(String email,
                                   Long userId) {
}
