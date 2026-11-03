package com.gameportalapp.domain.comments.dto;

public record GameCommentRequestDto(
        String comment,
        Long userId,
        Long gameId
) {
}
