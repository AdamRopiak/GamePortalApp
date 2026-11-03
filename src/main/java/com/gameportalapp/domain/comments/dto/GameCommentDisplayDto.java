package com.gameportalapp.domain.comments.dto;

import lombok.Builder;

@Builder
public record GameCommentDisplayDto(
        Long userId,
        Long gameId,
        String comment
) {
}
