package com.gameportalapp.infrastructure.crud.gamecontroller.dto;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record UpdateGameResponseDto(String message, HttpStatus httpStatus) {
}
