package com.gameportalapp.domain.game;

public class GameAppliationFacadeConfiguration {
    public static GameApplicationFacade createGameApplicationFacade(
            GameApplicationRepository gameApplicationRepository,
            GameUpdaterInterface gameUpdater,
            CompleteGameUpdateInterface completeGameUpdateInterface) {
        GameAdder gameAdder = new GameAdder(gameApplicationRepository);
        GameReceiver gameRecievier = new GameReceiver(gameApplicationRepository);
        GameDeleter gameDeleter = new GameDeleter(gameApplicationRepository);
        return new GameApplicationFacade(
                gameApplicationRepository,
                gameAdder,
                gameRecievier,
                gameDeleter,
                gameUpdater,
                completeGameUpdateInterface);
    }
}
