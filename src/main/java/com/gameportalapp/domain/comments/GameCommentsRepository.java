package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import org.springframework.data.repository.Repository;

public interface GameCommentsRepository extends Repository<GameComments, Long> {

    GameComments save(GameComments gameComments);
}
