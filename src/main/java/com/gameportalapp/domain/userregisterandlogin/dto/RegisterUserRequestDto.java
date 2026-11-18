package com.gameportalapp.domain.userregisterandlogin.dto;


import lombok.Builder;

@Builder
public record RegisterUserRequestDto(
        String name,
        String surname,
        String password,
        String email,
        boolean isEnabled
) {
}
