package com.gameportalapp.infrastructure.crud.gamecontroller.error;

import org.springframework.http.HttpStatus;

public record GameErrorResponseDto(String message, HttpStatus httpStatus){
}
