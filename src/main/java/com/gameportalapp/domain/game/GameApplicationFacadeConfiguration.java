package com.gameportalapp.domain.game;

public class GameApplicationFacadeConfiguration {
    public static GameApplicationFacade createGameApplicationFacade(
            GameApplicationRepository gameApplicationRepository,
            GameUpdaterInterface gameUpdaterInterface,
            CompleteGameUpdateInterface completeGameUpdateInterface) {
        GameAdder gameAdder = new GameAdder(gameApplicationRepository);
        GameReceiver gameRecievier = new GameReceiver(gameApplicationRepository);
        GameUpdater gameUpdater = new GameUpdater(gameApplicationRepository, gameUpdaterInterface, completeGameUpdateInterface);
        GameDeleter gameDeleter = new GameDeleter(gameApplicationRepository);
        return new GameApplicationFacade(
                gameAdder,
                gameRecievier,
                gameDeleter,
                gameUpdater);
    }
}
