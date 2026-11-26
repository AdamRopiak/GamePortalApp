package com.gameportalapp.domain.comments.dto;

import lombok.Builder;

@Builder
public record GameCommentDisplayDto(
        String username,
        Long gameId,
        String comment
) {
}
