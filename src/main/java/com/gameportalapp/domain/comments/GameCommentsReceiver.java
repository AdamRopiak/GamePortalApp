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

    public List<GameCommentDisplayDto> findCommentsByGameId(Long gameId) {
        return gameCommentsRepository.findCommentDisplaysByGameId(gameId);
    }
}
