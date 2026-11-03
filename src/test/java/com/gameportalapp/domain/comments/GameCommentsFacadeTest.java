package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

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

    @Test
    void should_find_two_comment_for_game_with_id_1_when_there_are_three_comments_in_database(){
        //given
        gameCommentsFacade.addComment(new GameCommentRequestDto("New test comment", 1L, 1L));
        gameCommentsFacade.addComment(new GameCommentRequestDto("New test comment2", 2L, 1L));
        gameCommentsFacade.addComment(new GameCommentRequestDto("New test comment3", 3L, 2L));

        //when
        List<GameCommentDisplayDto> commentByGameId = gameCommentsFacade.findCommentsByGameId(1L);

        //then
        assertThat(commentByGameId.size()).isEqualTo(2);
        assertThat(commentByGameId.get(0).comment()).isEqualTo("New test comment");


    }
    @Test
    void should_return_empty_array_when_there_is_no_comments_in_database_for_game(){
        //given
        gameCommentsFacade.addComment(new GameCommentRequestDto("New test comment", 1L, 1L));
        gameCommentsFacade.addComment(new GameCommentRequestDto("New test comment2", 2L, 1L));
        //when
        List<GameCommentDisplayDto> commentByGameId = gameCommentsFacade.findCommentsByGameId(2L);
        //then
        assertThat(commentByGameId.size()).isEqualTo(0);
    }

}