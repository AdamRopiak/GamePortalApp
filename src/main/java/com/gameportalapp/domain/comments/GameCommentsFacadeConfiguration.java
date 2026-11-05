package com.gameportalapp.domain.comments;

public class GameCommentsFacadeConfiguration {

    public static GameCommentsFacade createGameCommentsFacade(GameCommentsRepository gameCommentsRepository, GameCommentsAdder commentsAdder) {
        return new GameCommentsFacade(gameCommentsRepository, commentsAdder);
    }
}
