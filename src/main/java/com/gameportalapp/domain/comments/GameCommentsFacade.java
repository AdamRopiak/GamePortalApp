package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Setter
public class GameCommentsFacade {

    private final GameCommentsRepository gameCommentsRepository;
    private final GameCommentsAdder commentsAdder;
    private final GameCommentsReceiver gameCommentsReceiver;

   public GameCommentResponseDto addComment(GameCommentRequestDto requestDto){
       return commentsAdder.addComment(requestDto);
   }

   public List<GameCommentDisplayDto> findCommentsByGameId(Long gameId){
       return gameCommentsReceiver.findCommentsByGameId(gameId);
   }
}
