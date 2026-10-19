package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import com.gameportalapp.domain.game.dto.ScreenShotRequestDto;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class GameApplicationFacade {

    private final GameApplicationRepository gameApplicationRepository;

    SaveGameResponseDto saveGame(SaveGameRequestDto saveGameRequestDto){

        SystemRequirementsEntity systemRequirements = new  SystemRequirementsEntity(
                saveGameRequestDto.systemRequirements().os(),
                saveGameRequestDto.systemRequirements().processor(),
                saveGameRequestDto.systemRequirements().memory(),
                saveGameRequestDto.systemRequirements().graphics(),
                saveGameRequestDto.systemRequirements().storage()
        );

        Game gameToSave = new Game(
                saveGameRequestDto.profileUrl(),
                saveGameRequestDto.gameName(),
                saveGameRequestDto.thumbnail(),
                saveGameRequestDto.shortDescription(),
                saveGameRequestDto.description(),
                saveGameRequestDto.gameUrl(),
                saveGameRequestDto.genre(),
                saveGameRequestDto.platform(),
                saveGameRequestDto.developer(),
                saveGameRequestDto.releaseDate(),
                null,
                systemRequirements
        );
        List<ScreenShotsEntity> screenShotsEntities = mapToScreenShotsEntities(saveGameRequestDto.screenShotsDtos(), gameToSave);
        gameToSave.setScreenShots(screenShotsEntities);
        Game save = gameApplicationRepository.save(gameToSave);
        return SaveGameResponseDto.builder()
                .id(save.getGameId())
                .title(save.getGameName())
                .gameUrl(save.getGameUrl())
                .build();
    }

    private static List<ScreenShotsEntity> mapToScreenShotsEntities(

            List<ScreenShotRequestDto> dtos,
            Game parentGame
    ) {
        if (dtos == null) {
            return List.of();
        }

        return dtos.stream()
                .map(dto -> new ScreenShotsEntity(
                        parentGame,
                        dto.screenUrl()
                ))
                .toList();
    }

}
