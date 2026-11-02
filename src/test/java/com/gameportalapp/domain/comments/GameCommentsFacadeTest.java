package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import static org.junit.jupiter.api.Assertions.*;

class GameCommentsFacadeTest {

    GameCommentsFacade gameCommentsFacade = GameCommentsFacadeConfiguration.createGameCommentsFacade(
            new InMemoryCommentsRepository());


    @Test
    void should_add_new_comment_to_Game(){
        //given
        GameCommentRequestDto gameCommentRequestDto = new GameCommentRequestDto("New test comment", 1L, 1L);
        //when
        GameCommentResponseDto gameCommentResponseDto = gameCommentsFacade.addComment(gameCommentRequestDto);
        //then
        assertThat(gameCommentResponseDto).isNotNull();
        assertThat(gameCommentResponseDto.comment()).isEqualTo("New test comment");

    }

}