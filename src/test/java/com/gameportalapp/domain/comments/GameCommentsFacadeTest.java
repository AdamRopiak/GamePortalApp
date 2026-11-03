package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.domain.comments.dto.GameCommentResponseDto;
import com.gameportalapp.domain.game.GameApplicationFacade;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.stubbing.OngoingStubbing;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import static org.assertj.core.api.AssertionsForClassTypes.catchThrowable;
import static org.junit.jupiter.api.Assertions.*;

class GameCommentsFacadeTest {

    GameApplicationFacade gameApplicationFacade = Mockito.mock(GameApplicationFacade.class);

    GameCommentsFacade gameCommentsFacade = GameCommentsFacadeConfiguration.createGameCommentsFacade(
            new InMemoryCommentsRepository(),
            gameApplicationFacade);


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
    void should_throw_new_exception_when_game_not_found_when_new_comment_is_added(){
        //given
        Long nonExistentGameId = 999L;
        GameCommentRequestDto gameCommentRequestDto = new GameCommentRequestDto("New test comment", 1L, nonExistentGameId);
        Mockito.when(gameApplicationFacade.checkIfGameExists(nonExistentGameId)).thenReturn(false);
        //when
        Throwable throwable = catchThrowable(() -> gameCommentsFacade.addComment(gameCommentRequestDto));
        //then
        assertThat(throwable).isInstanceOf(GameNotFoundException.class);
        assertThat(throwable.getMessage()).isEqualTo("Game with id: " + nonExistentGameId + " does not exists!");
    }

}