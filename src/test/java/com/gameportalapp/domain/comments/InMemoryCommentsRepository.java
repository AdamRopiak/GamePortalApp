package com.gameportalapp.domain.comments;


import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class InMemoryCommentsRepository implements GameCommentsRepository {
    ConcurrentHashMap<Long, GameComments> db = new ConcurrentHashMap<>();
    AtomicInteger index = new AtomicInteger(1);

    @Override
    public GameComments save(GameComments gameComments) {
        if (gameComments.getId() == null) {
            long index = this.index.getAndIncrement();
            gameComments.setId(index);
            db.put(index, gameComments);
        }else {
            db.put(gameComments.getId(), gameComments);
        }
        return gameComments;
    }

    @Override
    public List<GameComments> findCommentsByGameId(Long gameId) {
        return db.values().stream()
                .filter(gameComments -> gameComments.getGameId().equals(gameId))
                .toList();
    }

    @Override
    public List<GameCommentDisplayDto> findCommentDisplaysByGameId(Long gameId) {
        return db.values().stream()
                .filter(gameComments -> gameComments.getGameId().equals(gameId))
                .map(gameComments -> new GameCommentDisplayDto(gameComments.getUserId().toString(), gameComments.getGameId(), gameComments.getComment()))
                .collect(Collectors.toList());
    }
}
