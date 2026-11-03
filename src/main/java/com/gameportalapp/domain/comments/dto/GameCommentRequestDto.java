package com.gameportalapp.domain.comments.dto;

public record GameCommentRequestDto(
        String commnet,
        Long userId,
        Long gameId
) {
}
