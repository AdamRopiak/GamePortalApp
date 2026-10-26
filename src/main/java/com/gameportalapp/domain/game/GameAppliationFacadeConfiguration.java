package com.gameportalapp.domain.game;

public class GameAppliationFacadeConfiguration {
    public static GameApplicationFacade createGameApplicationFacade(GameApplicationRepository MemoryGameApplicationRepository, GameUpdaterInterface gameUpdater) {
        return new GameApplicationFacade(MemoryGameApplicationRepository, gameUpdater);
    }
}
