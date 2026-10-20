package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import com.gameportalapp.domain.game.dto.ScreenShotRequestDto;

import java.util.List;

public class GameMapper {

    public static Game mapFromSaveGameRequestDtoToGame(SaveGameRequestDto saveGameRequestDto) {
        SystemRequirementsEntity systemRequirements = mapFromSaveGameRequestDtoToSystemRequirements(saveGameRequestDto);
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
                systemRequirements);
        List<ScreenShotsEntity> screenShotsEntities = mapToScreenShotsEntities(saveGameRequestDto.screenShotsDtos(), gameToSave);
        gameToSave.setScreenShots(screenShotsEntities);
        return gameToSave;
    }

    public static SaveGameResponseDto mapFromGameToSaveGameResponseDto(Game game) {
        return new SaveGameResponseDto(
                game.getGameId(),
                game.getGameName(),
                game.getGameUrl());
    }

    public static ListOfGamesInfoDto mapFromGameToListOfGamesInfoDto(Game game){
        return ListOfGamesInfoDto.builder()
                .thumbnail(game.getThumbnail())
                .title(game.getGameName())
                .shortDescription(game.getShortDescription())
                .build();

    }

    private static SystemRequirementsEntity mapFromSaveGameRequestDtoToSystemRequirements(SaveGameRequestDto saveGameRequestDto){
        SystemRequirementsEntity systemRequirements = new SystemRequirementsEntity(
                saveGameRequestDto.systemRequirements().os(),
                saveGameRequestDto.systemRequirements().processor(),
                saveGameRequestDto.systemRequirements().memory(),
                saveGameRequestDto.systemRequirements().graphics(),
                saveGameRequestDto.systemRequirements().storage()
        );
        return systemRequirements;
    }
    private static List<ScreenShotsEntity> mapToScreenShotsEntities(List<ScreenShotRequestDto> dtos,Game parentGame){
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
