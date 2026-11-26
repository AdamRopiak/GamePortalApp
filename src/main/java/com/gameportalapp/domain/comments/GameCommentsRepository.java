package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

interface GameCommentsRepository extends Repository<GameComments, Long> {

    GameComments save(GameComments gameComments);

    List<GameComments> findCommentsByGameId(Long gameId);

    @Query("""
    SELECT new com.gameportalapp.domain.comments.dto.GameCommentDisplayDto(
        COALESCE(NULLIF(TRIM(u.nickname), ''), 'Anonim'),
        c.gameId,
        c.comment
    )
    FROM GameComments c
    LEFT JOIN User u ON u.userId = c.userId
    WHERE c.gameId = :gameId
    """)
    List<GameCommentDisplayDto> findCommentDisplaysByGameId(@Param("gameId") Long gameId);
}
