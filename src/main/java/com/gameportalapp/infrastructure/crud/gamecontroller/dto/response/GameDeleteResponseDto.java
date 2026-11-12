package com.gameportalapp.infrastructure.crud.gamecontroller.dto.response;

import org.springframework.http.HttpStatus;

public record GameDeleteResponseDto(String message, HttpStatus httpStatus) {
}
