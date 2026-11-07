package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class GameCommentsReceiver {
    private final GameCommentsRepository gameCommentsRepository;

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
