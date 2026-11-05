package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
public class GameCommentsFacade {

    private final GameCommentsRepository gameCommentsRepository;
    private final GameCommentsAdder commentsAdder;

   public GameCommentResponseDto addComment(GameCommentRequestDto requestDto){
       return commentsAdder.addComment(requestDto);
   }

   public List<GameCommentDisplayDto> findCommentsByGameId(Long gameId){
       List<GameComments> commentsByGameId = gameCommentsRepository.findCommentsByGameId(gameId);
       if(commentsByGameId == null) {
           return new ArrayList<>();
       }
       return commentsByGameId.stream()
               .map(gameComment -> new GameCommentDisplayDto(
                       gameComment.getUserId(),
                       gameId,
                       gameComment.getComment()
               ))
               .collect(Collectors.toCollection(ArrayList::new));
   }
}
