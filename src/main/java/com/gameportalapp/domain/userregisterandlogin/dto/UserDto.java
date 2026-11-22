package com.gameportalapp.domain.userregisterandlogin.dto;

import lombok.Builder;

@Builder
public record UserDto(String email, String password) {
}
