package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import com.gameportalapp.domain.game.GameApplicationFacade;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.Mockito;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import static org.assertj.core.api.AssertionsForClassTypes.catchThrowable;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class GameCommentsFacadeTest {

    GameApplicationFacade gameApplicationFacade = mock(GameApplicationFacade.class);
    GameCommentsRepository gameCommentsRepository = new InMemoryCommentsRepository();
    GameCommentsAdder gameCommentsAdder = new GameCommentsAdder(gameCommentsRepository, gameApplicationFacade);
    GameCommentsReceiver gameCommentsReceiver = new GameCommentsReceiver(gameCommentsRepository);

    GameCommentsFacade gameCommentsFacade = GameCommentsFacadeConfiguration.createGameCommentsFacade(
            gameCommentsRepository,
            gameCommentsAdder,
            gameCommentsReceiver);

    Long userId = 1L;


    @Test
    void should_add_new_comment_to_Game(){
        //given
        when(gameApplicationFacade.checkIfGameExists(anyLong())).thenReturn(true);
        Long gameId = 1L;
        GameCommentRequestDto gameCommentRequestDto = new GameCommentRequestDto("New test comment");
        //when
        GameCommentResponseDto gameCommentResponseDto = gameCommentsFacade.addComment(gameId, userId,gameCommentRequestDto);
        //then
        assertThat(gameCommentResponseDto).isNotNull();
        assertThat(gameCommentResponseDto.comment()).isEqualTo("New test comment");

    }
    @Test
    void should_find_two_comment_for_game_with_id_1_when_there_are_three_comments_in_database(){
        //given
        Long gameId = 1L;
        when(gameApplicationFacade.checkIfGameExists(anyLong())).thenReturn(true);
        gameCommentsFacade.addComment(gameId, userId, new GameCommentRequestDto("New test comment"));
        gameCommentsFacade.addComment(gameId, userId, new GameCommentRequestDto("New test comment2"));
        gameCommentsFacade.addComment(2L, userId, new GameCommentRequestDto("New test comment3"));

        //when
        List<GameCommentDisplayDto> commentByGameId = gameCommentsFacade.findCommentsByGameId(1L);

        //then
        assertThat(commentByGameId.size()).isEqualTo(2);
        assertThat(commentByGameId.get(0).comment()).isEqualTo("New test comment");


    }

    @Test
    void should_throw_new_exception_when_game_not_found_when_new_comment_is_added(){
        //given
        Long nonExistentGameId = 999L;
        GameCommentRequestDto gameCommentRequestDto = new GameCommentRequestDto("New test comment");
        Mockito.when(gameApplicationFacade.checkIfGameExists(nonExistentGameId)).thenReturn(false);
        //when
        Throwable throwable = catchThrowable(() -> gameCommentsFacade.addComment(nonExistentGameId, userId,gameCommentRequestDto));
        //then
        assertThat(throwable).isInstanceOf(GameNotFoundException.class);
        assertThat(throwable.getMessage()).isEqualTo("Game with id: " + nonExistentGameId + " does not exists!");
    }

}