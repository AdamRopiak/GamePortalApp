package com.gameportalapp.infrastructure.crud.dto;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record PutGameResponseDto(String message, HttpStatus httpStatus) {
}
