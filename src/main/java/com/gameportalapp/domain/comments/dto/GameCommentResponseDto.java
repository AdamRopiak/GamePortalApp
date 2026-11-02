package com.gameportalapp.domain.comments.dto;

import lombok.Builder;

@Builder
public record GameCommentResponseDto(
        Long gameId,
        String comment
) {
}
