package com.gameportalapp.domain.userregister.dto;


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
