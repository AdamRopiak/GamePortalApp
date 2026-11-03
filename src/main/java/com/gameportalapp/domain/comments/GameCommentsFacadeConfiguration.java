package com.gameportalapp.domain.comments;

import com.gameportalapp.domain.game.GameApplicationFacade;

public class GameCommentsFacadeConfiguration {

    public static GameCommentsFacade createGameCommentsFacade(GameCommentsRepository gameCommentsRepository, GameApplicationFacade gameApplicationFacade){
        return new GameCommentsFacade(gameCommentsRepository, gameApplicationFacade);
    }
}
