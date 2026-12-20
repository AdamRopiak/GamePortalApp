package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Log4j2
@Service
public class GameApplicationFacade {

    private final GameAdder gameAdder;
    private final GameReceiver gameReceiver;
    private final GameDeleter gameDeleter;
    private final GameUpdater gameUpdater;

    public SaveGameResponseDto saveGame(SaveGameRequestDto saveGameRequestDto) {
         return gameAdder.saveGame(saveGameRequestDto);
    }

    public List<ListOfGamesInfoDto> findAllGames(String search, Pageable pageable){
        return gameReceiver.findAllGames(search, pageable);
    }

    public boolean exitsById(Long id) {
        return gameReceiver.existsById(id);
    }

    public GameDetailsResponseDto findGameById(Long id) {
        return gameReceiver.findGameById(id);
    }

    public void deleteGameById(Long id) {
        gameDeleter.deleteGameById(id);
    }

    public SaveGameResponseDto partiallyUpdateGame(Long id, SaveGameRequestDto saveGameRequestDto) {
        return gameUpdater.partiallyUpdateGame(id, saveGameRequestDto);
    }

    public SaveGameResponseDto completeUpdateGame(Long id, SaveGameRequestDto saveGameRequestDto) {
        return  gameUpdater.completeUpdateGame(id, saveGameRequestDto);
    }

    public boolean checkIfGameExists(Long gameId) {
        return gameReceiver.existsById(gameId);
    }
}
