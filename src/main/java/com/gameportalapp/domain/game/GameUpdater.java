package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
class GameUpdater {
    private final GameApplicationRepository gameApplicationRepository;
    private final GameUpdaterInterface gameUpdaterInterface;
    private final CompleteGameUpdateInterface completeGameUpdateInterface;


    public SaveGameResponseDto partiallyUpdateGame(Long id, SaveGameRequestDto saveGameRequestDto) {
        Game game = gameApplicationRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + id + " not found"));
        gameUpdaterInterface.updateGameFromDto(saveGameRequestDto, game);
        Game save = gameApplicationRepository.save(game);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }

    public SaveGameResponseDto completeUpdateGame(Long id, SaveGameRequestDto saveGameRequestDto) {
        Game game = gameApplicationRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + id + " not found"));
        completeGameUpdateInterface.completeUpdateGameFromDto(saveGameRequestDto, game);
        game.getScreenShots().clear();
        if (saveGameRequestDto.screenShotsDtos() != null) {
            for (var screenDto : saveGameRequestDto.screenShotsDtos()) {
                GameScreenShotsEntity entity = new GameScreenShotsEntity(game, screenDto.screenUrl());
                game.addScreenShot(entity);
            }
        }
        Game save = gameApplicationRepository.save(game);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }
}
