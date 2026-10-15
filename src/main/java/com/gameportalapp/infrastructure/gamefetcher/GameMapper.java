package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;
import com.gameportalapp.infrastructure.gamefetcher.dto.SavedGamesResponseDto;

import java.util.List;

public class GameMapper {

    static GameEntity mapFromGameFetcherDetailsDtoToGameEntity(GameFetcherDetailsResponseDto gameFetcherDetailsResponseDto){
        GameEntity game = new GameEntity();
                game.setExternalGameId(gameFetcherDetailsResponseDto.id());
                game.setProfileUrl(gameFetcherDetailsResponseDto.profileUrl());
                game.setGameName(gameFetcherDetailsResponseDto.title());
                game.setThumbnail(gameFetcherDetailsResponseDto.thumbnail());
                game.setShortDescription(gameFetcherDetailsResponseDto.description());
                game.setDescription(gameFetcherDetailsResponseDto.description());
                game.setGameUrl(gameFetcherDetailsResponseDto.gameUrl());
                game.setGenre(gameFetcherDetailsResponseDto.genre());
                game.setPlatform(gameFetcherDetailsResponseDto.platform());
                game.setDeveloper(gameFetcherDetailsResponseDto.developer());
                game.setReleaseDate(gameFetcherDetailsResponseDto.releaseDate());

        if(gameFetcherDetailsResponseDto.minimumSystemRequirements() !=null){
            SystemRequirementsEntity requirements = new SystemRequirementsEntity();
            requirements.setOs(gameFetcherDetailsResponseDto.minimumSystemRequirements().os());
            requirements.setGraphics(gameFetcherDetailsResponseDto.minimumSystemRequirements().graphics());
            requirements.setMemory(gameFetcherDetailsResponseDto.minimumSystemRequirements().memory());
            requirements.setProcessor(gameFetcherDetailsResponseDto.minimumSystemRequirements().processor());
            requirements.setStorage(gameFetcherDetailsResponseDto.minimumSystemRequirements().storage());

            game.setSystemRequirements(requirements);
        }

        if(gameFetcherDetailsResponseDto.screenshots() !=null){
            List<ScreenShotsEntity> screenShots = gameFetcherDetailsResponseDto.screenshots().stream()
                    .map(screenShotsDto -> {
                        ScreenShotsEntity screenShot = new ScreenShotsEntity();
                        screenShot.setExternalImageId((long) screenShotsDto.id());
                        screenShot.setScreenShotUrl(screenShotsDto.image());
                        screenShot.setGame(game);
                        return screenShot;
                    })
                    .toList();
            game.setScreenShots(screenShots);
        }

        return game;

    }

    static SavedGamesResponseDto mapFromEntityToResponseDto(GameEntity gameEntity) {
        return SavedGamesResponseDto.builder()
                .title(gameEntity.getGameName())
                .gameUrl(gameEntity.getGameUrl())
                .build();

    }
}
