package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import com.gameportalapp.domain.game.GameApplicationFacade;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
class GameCommentsAdder {
    private final GameCommentsRepository gameCommentsRepository;
    private final GameApplicationFacade gameApplicationFacade;

    public GameCommentResponseDto addComment(GameCommentRequestDto requestDto){
        boolean checkIfGameExists = gameApplicationFacade.checkIfGameExists(requestDto.gameId());
        if(!checkIfGameExists){
            throw new GameNotFoundException("Game with id: " + requestDto.gameId() + " does not exists!");
        }
        GameComments gameComments = gameCommentsRepository.save(new GameComments(requestDto.comment(), requestDto.userId(), requestDto.gameId()));
        return GameCommentResponseDto.builder()
                .comment(gameComments.getComment())
                .gameId(gameComments.getGameId())
                .build();
    }
}
