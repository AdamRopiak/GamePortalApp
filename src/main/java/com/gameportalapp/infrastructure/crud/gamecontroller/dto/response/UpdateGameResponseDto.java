package com.gameportalapp.infrastructure.crud.gamecontroller.dto.response;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record UpdateGameResponseDto(String message, HttpStatus httpStatus) {
}
