package com.gameportalapp.domain.comments;

public class GameCommentsFacadeConfiguration {

    public static GameCommentsFacade createGameCommentsFacade(GameCommentsRepository gameCommentsRepository){
        return new GameCommentsFacade(gameCommentsRepository);
    }
}
