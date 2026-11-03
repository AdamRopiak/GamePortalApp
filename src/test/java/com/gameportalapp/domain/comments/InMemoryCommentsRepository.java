package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryCommentsRepository implements GameCommentsRepository {
    ConcurrentHashMap<Long, GameComments> db = new ConcurrentHashMap<>();
    AtomicInteger index = new AtomicInteger(1);

    @Override
    public GameComments save(GameComments gameComments) {
        if (gameComments.getId() == null) {
            long index = this.index.getAndIncrement();
            gameComments.setGameId(index);
            db.put(index, gameComments);
        }else {
            db.put(gameComments.getId(), gameComments);
        }
        return gameComments;
    }
}
