package com.gameportalapp.domain.game;


import com.gameportalapp.domain.game.dto.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class GameMapper {

    public static Game mapFromSaveGameRequestDtoToGame(SaveGameRequestDto saveGameRequestDto) {
        GameSystemRequirementsEntity systemRequirements = mapFromSaveGameRequestDtoToSystemRequirements(saveGameRequestDto);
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
        List<GameScreenShotsEntity> screenShotsEntities = mapToScreenShotsEntities(saveGameRequestDto.screenShotsDtos(), gameToSave);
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
                .gameId(game.getGameId())
                .thumbnail(game.getThumbnail())
                .title(game.getGameName())
                .shortDescription(game.getShortDescription())
                .build();

    }



    public static GameDetailsResponseDto mapFromGameToGameDetialsResponseDto(Game game){
        SystemRequirmentsDto systemRequirmentsDto = game.getSystemRequirements() !=null
                ? mapFromGameToGameDetailResponseDto(game)
                :null;
        List<ScreenShotsDto> screenShotsDtos = mapFromScreenshotstoScreenshotsDto(game.getScreenShots());

        return GameDetailsResponseDto.builder()
                .id(game.getGameId())
                .title(game.getGameName())
                .thumbnail(game.getThumbnail())
                .shortDescription(game.getShortDescription())
                .description(game.getDescription())
                .gameUrl(game.getGameUrl())
                .genre(game.getGenre())
                .platform(game.getPlatform())
                .developer(game.getDeveloper())
                .releaseDate(game.getReleaseDate())
                .profileUrl(game.getProfileUrl())
                .minimumSystemRequirements(systemRequirmentsDto)
                .screenshots(screenShotsDtos)
                .build();

    }

    private static SystemRequirmentsDto mapFromGameToGameDetailResponseDto(Game game) {
        return SystemRequirmentsDto.builder()
                .os(game.getSystemRequirements().getOs())
                .processor(game.getSystemRequirements().getProcessor())
                .memory(game.getSystemRequirements().getMemory())
                .graphics(game.getSystemRequirements().getGraphics())
                .storage(game.getSystemRequirements().getStorage())
                .build();
    }

    private static List<ScreenShotsDto> mapFromScreenshotstoScreenshotsDto(List<GameScreenShotsEntity> screenshots) {
        if (screenshots == null) {
            return List.of();
        }
        return screenshots.stream()
                .map(screenshot -> new ScreenShotsDto(screenshot.getId(), screenshot.getScreenShotUrl()))
                .toList();
    }

    private static GameSystemRequirementsEntity mapFromSaveGameRequestDtoToSystemRequirements(SaveGameRequestDto saveGameRequestDto){
        GameSystemRequirementsEntity systemRequirements = new GameSystemRequirementsEntity(
                saveGameRequestDto.systemRequirements().os(),
                saveGameRequestDto.systemRequirements().processor(),
                saveGameRequestDto.systemRequirements().memory(),
                saveGameRequestDto.systemRequirements().graphics(),
                saveGameRequestDto.systemRequirements().storage()
        );
        return systemRequirements;
    }
    private static List<GameScreenShotsEntity> mapToScreenShotsEntities(List<ScreenShotRequestDto> dtos, Game parentGame){
        if (dtos == null) {
            return List.of();
        }
        return dtos.stream()
                .map(dto -> new GameScreenShotsEntity(
                        parentGame,
                        dto.screenUrl()
                ))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
