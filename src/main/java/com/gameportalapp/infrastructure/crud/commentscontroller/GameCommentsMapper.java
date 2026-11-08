package com.gameportalapp.infrastructure.crud.commentscontroller;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.infrastructure.crud.commentscontroller.dto.GameCommentsDto;

import java.util.List;

public class GameCommentsMapper {
    public static GameCommentsDto mapFromGameCommentDisplayDtoToGameCommentsDto(List<GameCommentDisplayDto> commentsByGameId) {
        return new GameCommentsDto(commentsByGameId);

    }
}
