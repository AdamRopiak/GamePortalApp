package com.gameportalapp.domain.comments;

import org.springframework.data.repository.Repository;

import java.util.List;

public interface GameCommentsRepository extends Repository<GameComments, Long> {

    GameComments save(GameComments gameComments);

    List<GameComments> findCommentsByGameId(Long gameId);
}
