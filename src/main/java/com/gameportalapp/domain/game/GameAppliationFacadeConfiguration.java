package com.gameportalapp.domain.game;

public class GameAppliationFacadeConfiguration {
    public static GameApplicationFacade createGameApplicationFacade(GameApplicationRepository MemoryGameApplicationRepository) {
        return new GameApplicationFacade(MemoryGameApplicationRepository);
    }
}
