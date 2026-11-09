package com.gameportalapp.infrastructure.crud.commentscontroller.dto;

import org.springframework.http.HttpStatus;

public record GameCommentResponseDto(String message, HttpStatus httpStatus) {
}
