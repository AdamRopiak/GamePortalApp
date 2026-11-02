package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class GameCommentsFacade {

    private final GameCommentsRepository gameCommentsRepository;

   public GameCommentResponseDto addComment(GameCommentRequestDto requestDto){
       GameComments gameComments = gameCommentsRepository.save(new GameComments(requestDto.commnet(), requestDto.userId(), requestDto.gameId()));
       return GameCommentResponseDto.builder()
               .comment(gameComments.getComment())
               .gameId(gameComments.getGameId())
               .build();
   }
}
