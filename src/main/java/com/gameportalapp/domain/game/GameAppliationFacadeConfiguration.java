package com.gameportalapp.domain.game;

public class GameAppliationFacadeConfiguration {
    public static GameApplicationFacade createGameApplicationFacade(GameApplicationRepository gameApplicationRepository, GameUpdaterInterface gameUpdater, CompleteGameUpdateInterface completeGameUpdateInterface) {
        return new GameApplicationFacade(gameApplicationRepository, gameUpdater, completeGameUpdateInterface);
    }
}
