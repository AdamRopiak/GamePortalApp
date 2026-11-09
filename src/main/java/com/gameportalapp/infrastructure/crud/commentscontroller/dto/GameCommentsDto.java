package com.gameportalapp.infrastructure.crud.commentscontroller.dto;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;

import java.util.List;

public record GameCommentsDto(List<GameCommentDisplayDto> comments) {
}
