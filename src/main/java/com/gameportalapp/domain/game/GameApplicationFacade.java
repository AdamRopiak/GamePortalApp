package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@AllArgsConstructor
@Log4j2
public class GameApplicationFacade {

    private final GameApplicationRepository gameApplicationRepository;
    private final GameUpdaterInterface gameUpdater;
    private final CompleteGameUpdateInterface completeGameUpdater;

    SaveGameResponseDto saveGame(SaveGameRequestDto saveGameRequestDto) {
        if(saveGameRequestDto == null){
            return null;
        }
        Game gameToSave = GameMapper.mapFromSaveGameRequestDtoToGame(saveGameRequestDto);
        Game save = gameApplicationRepository.save(gameToSave);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }

    List<ListOfGamesInfoDto> findAllGames(){
        return gameApplicationRepository.findAll()
                .stream()
                .map(GameMapper::mapFromGameToListOfGamesInfoDto)
                .toList();

    }
    public boolean exitsById(Long id) {
        return gameApplicationRepository.existsById(id);
    }

    public GameDetailsResponseDto findGameById(Long id) {
        return gameApplicationRepository.findById(id)
                .map(GameMapper::mapFromGameToGameDetialsResponseDto)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " +id+" not found"));

    }

    public void deleteGameById(Long id) {
        if(!gameApplicationRepository.existsById(id)) {
            throw new GameNotFoundException("Game with id: " +id+" not found");
        }
        log.info("Deleting Game with id: " +id);
        gameApplicationRepository.deleteGameById(id);
    }

    public SaveGameResponseDto partialyUpdateGame(Long id, SaveGameRequestDto saveGameRequestDto) {
        Game game = gameApplicationRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + id + " not found"));
        gameUpdater.updateGameFromDto(saveGameRequestDto, game);
        Game save = gameApplicationRepository.save(game);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }

    public SaveGameResponseDto completeUpdateGame(Long id, SaveGameRequestDto saveGameRequestDto) {
        Game game = gameApplicationRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + id + " not found"));
        completeGameUpdater.completeUpdateGameFromDto(saveGameRequestDto, game);
        game.getScreenShots().clear();
        if (saveGameRequestDto.screenShotsDtos() != null) {
            for (var screenDto : saveGameRequestDto.screenShotsDtos()) {
                ScreenShotsEntity entity = new ScreenShotsEntity(game, screenDto.screenUrl());
                game.addScreenShot(entity);
            }
        }
        Game save = gameApplicationRepository.save(game);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }
}
