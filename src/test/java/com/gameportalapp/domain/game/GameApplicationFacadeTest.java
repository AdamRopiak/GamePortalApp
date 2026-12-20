package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.*;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.ThrowableAssert.catchThrowable;


class GameApplicationFacadeTest {
    SystemRequirmentsDto systemRequirments = new SystemRequirmentsDto("Windows", "I3", "16GB", "GTX 5060", "150GB");
    List<ScreenShotRequestDto> screenShots = List.of(
            new ScreenShotRequestDto("www.screen1.com"),
            new ScreenShotRequestDto("www.screen2.com"),
            new ScreenShotRequestDto("www.screen3.com"));

    GameApplicationFacade gameApplicationFacade = GameApplicationFacadeConfiguration.createGameApplicationFacade(
            new InMemoryGameApplicationRepository(),
            new GameUpdaterInterfaceImpl(),
            new CompleteGameUpdateInterfaceImpl()
    );


    @Test
    void should_save_game_in_database(){
        //given
        SaveGameRequestDto saveGameRequestDto = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        //when
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDto);
        //then
        assertThat(saveGameResponseDto).isNotNull();
        assertThat(saveGameResponseDto.title()).isEqualTo("Witcher 3");
        assertThat(saveGameResponseDto.id()).isEqualTo(1L);
    }

    @Test
    void should_return_true_if_game_exists_in_database(){
        //given
        SaveGameRequestDto saveGameRequestDto = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDto);
        //when
        boolean byId = gameApplicationFacade.exitsById(saveGameResponseDto.id());
        //then
        assertThat(byId).isTrue();
    }

    @Test
    void should_return_two_games_from_database(){
        //given
        SaveGameRequestDto saveGameRequestDtoOne = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameRequestDto saveGameRequestDtoTwo = new SaveGameRequestDto("www.cyberpunk.com", "CyberPunk 2077", "thumbnail.jpg2", "Short Description 2",
            "Long Description 2", "www.cyberpunk.com","RPG", "Windows", "CD Project", LocalDate.of(2024, 10, 11),
                systemRequirments, screenShots);
        gameApplicationFacade.saveGame(saveGameRequestDtoOne);
        gameApplicationFacade.saveGame(saveGameRequestDtoTwo);
        //when
        List<ListOfGamesInfoDto> allGames = gameApplicationFacade.findAllGames("",Pageable.unpaged());
        //then
        assertThat(allGames.size()).isEqualTo(2);

    }

    @Test
    void should_find_game_by_id(){
        //given
        SaveGameRequestDto saveGameRequestDtoOne = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDtoOne);
        //when
        GameDetailsResponseDto gameById = gameApplicationFacade.findGameById(saveGameResponseDto.id());
        //then
        assertThat(gameById.id()).isEqualTo(1L);
        assertThat(gameById.title()).isEqualTo("Witcher 3");
        assertThat(gameById.gameUrl()).isEqualTo("www.witcher.com");
    }

    @Test
    void should_throw_exception_when_game_not_found(){
        //given && when
        Throwable throwable = catchThrowable(() -> gameApplicationFacade.findGameById(1L));
        //then
        assertThat(throwable).isInstanceOf(GameNotFoundException.class);
        assertThat(throwable.getMessage()).isEqualTo("Game with id: 1 not found");
    }

    @Test
    void should_delete_game_by_id(){
        //given
        SaveGameRequestDto saveGameRequestDtoOne = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDtoOne);
        //when
        gameApplicationFacade.deleteGameById(saveGameResponseDto.id());
        List<ListOfGamesInfoDto> allGames = gameApplicationFacade.findAllGames("",Pageable.unpaged());
        //then
        assertThat(allGames.size()).isEqualTo(0);
    }

    @Test
    void should_throw_exception_when_delete_game_by_id(){
        //given && when
        Throwable throwable = catchThrowable(() -> gameApplicationFacade.deleteGameById(1L));
        //then
        assertThat(throwable).isInstanceOf(GameNotFoundException.class);
        assertThat(throwable.getMessage()).isEqualTo("Game with id: 1 not found");
    }

    @Test
    void should_partially_update_game_entry(){
        //given
        SaveGameRequestDto saveGameRequestDtoOne = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDtoOne);
        assertThat(saveGameResponseDto.title()).isEqualTo("Witcher 3");
        assertThat(saveGameResponseDto.id()).isEqualTo(1L);
        SaveGameRequestDto saveGameRequestDtoUpdate = new SaveGameRequestDto(
                null,"Witcher 3 Wild Hunt", null, "Changed short Description", null, "www.witcher2.com",
                null, null, null,null,
                null, null
        );

        //when
        SaveGameResponseDto updatedGameResponseDto = gameApplicationFacade.partiallyUpdateGame(saveGameResponseDto.id(), saveGameRequestDtoUpdate);
        GameDetailsResponseDto gameById = gameApplicationFacade.findGameById(updatedGameResponseDto.id());
        //then
        assertThat(gameById.id()).isEqualTo(1L);
        assertThat(gameById.title()).isEqualTo("Witcher 3 Wild Hunt");
        assertThat(gameById.shortDescription()).isEqualTo("Changed short Description");
        assertThat(gameById.description()).isEqualTo("Long Description");
        assertThat(gameById.gameUrl()).isEqualTo("www.witcher2.com");
    }

    @Test
    void should_complete_update_game_entry(){
        //given
        SaveGameRequestDto saveGameRequestDtoOne = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDtoOne);
        assertThat(saveGameResponseDto.title()).isEqualTo("Witcher 3");
        assertThat(saveGameResponseDto.id()).isEqualTo(1L);
        SaveGameRequestDto completeUpdateGameRequestDto = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3 Wild Hunt", null, "New short Description", "Long Description", "www.witcher.com",
                "RPG", null, "CD Project", LocalDate.of(2025, 9, 10),
                null, null
        );
        //when
        SaveGameResponseDto updatedGame = gameApplicationFacade.completeUpdateGame(saveGameResponseDto.id(), completeUpdateGameRequestDto);
        GameDetailsResponseDto gameById = gameApplicationFacade.findGameById(updatedGame.id());
        assertThat(gameById.title()).isEqualTo("Witcher 3 Wild Hunt");
        assertThat(gameById.thumbnail()).isNull();
        assertThat(gameById.shortDescription()).isEqualTo("New short Description");
        assertThat(gameById.description()).isEqualTo("Long Description");
        assertThat(gameById.platform()).isNull();
        assertThat(gameById.minimumSystemRequirements()).isNull();
        assertThat(gameById.screenshots().isEmpty());
    }

    @Test
    void should_find_game_by_game_name(){
        //given
        SaveGameRequestDto saveGameRequestDtoOne = new SaveGameRequestDto(
                "www.witcher.com","Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10),
                systemRequirments, screenShots
        );
        SaveGameRequestDto saveGameRequestDtoTwo = new SaveGameRequestDto("www.cyberpunk.com", "CyberPunk 2077", "thumbnail.jpg2", "Short Description 2",
                "Long Description 2", "www.cyberpunk.com","RPG", "Windows", "CD Project", LocalDate.of(2024, 10, 11),
                systemRequirments, screenShots);
        gameApplicationFacade.saveGame(saveGameRequestDtoOne);
        gameApplicationFacade.saveGame(saveGameRequestDtoTwo);

        //when
        List<ListOfGamesInfoDto> searchedGame = gameApplicationFacade.findAllGames("CyberPunk 2077", Pageable.unpaged());

        //then
        assertThat(searchedGame.size()).isEqualTo(1);
        assertThat(searchedGame.get(0).title()).isEqualTo("CyberPunk 2077");
    }

}