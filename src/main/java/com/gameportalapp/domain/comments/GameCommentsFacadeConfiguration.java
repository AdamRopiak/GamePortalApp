package com.gameportalapp.domain.comments;

public class GameCommentsFacadeConfiguration {

    public static GameCommentsFacade createGameCommentsFacade(GameCommentsRepository gameCommentsRepository, GameCommentsAdder commentsAdder, GameCommentsReceiver gameCommentsReceiver) {
        return new GameCommentsFacade(gameCommentsRepository, commentsAdder, gameCommentsReceiver);
    }
}
