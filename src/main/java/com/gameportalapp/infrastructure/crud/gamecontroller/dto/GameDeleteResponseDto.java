package com.gameportalapp.infrastructure.crud.gamecontroller.dto;

import org.springframework.http.HttpStatus;

public record GameDeleteResponseDto(String message, HttpStatus httpStatus) {
}
