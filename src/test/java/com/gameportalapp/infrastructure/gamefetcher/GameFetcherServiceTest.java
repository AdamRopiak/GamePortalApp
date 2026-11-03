package com.gameportalapp.infrastructure.gamefetcher;


import com.gameportalapp.infrastructure.gamefetcher.dto.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GameFetcherServiceTest {
    GameFetcherSystemRequirmentsDto systemRequirments = new GameFetcherSystemRequirmentsDto("Windows", "I3", "16GB", "GTX 5060", "150GB");
    List<GameFetcherScreenShotsDto> screenShots = List.of(
            new GameFetcherScreenShotsDto(1L, "www.screen1.com"),
            new GameFetcherScreenShotsDto(2L, "www.screen2.com"),
            new GameFetcherScreenShotsDto(3L, "www.screen3.com"));


    @Test
    void should_return_empty_list_when_no_games_was_fetched_from_server() {
        // given
        GameFetcherServiceTestConfiguration config = new GameFetcherServiceTestConfiguration(
                List.of(),
                List.of()
        );
        GameFetcherService gameFetcherService = config.gameFetcherServiceForTest();

        // when
        List<SavedGamesResponseDto> result = gameFetcherService.fetchGameListAndSaveInDatabase();

        // then
        assertThat(result).isEmpty();
    }
    @Test
    void should_fetch_one_new_game_and_save_in_database() {
        //given
        GameFetcherBasicResponseDto newGameBasicInfo = new GameFetcherBasicResponseDto(1L, "Witcher 3", "thumbnail.jpg");
        GameFetcherDetailsResponseDto gameFetcherDetailsResponseDto = new GameFetcherDetailsResponseDto(
                1L, "Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10), "www.witcher.com",
                systemRequirments, screenShots);

        GameFetcherServiceTestConfiguration config = new GameFetcherServiceTestConfiguration(List.of(newGameBasicInfo), List.of(gameFetcherDetailsResponseDto));
        GameFetcherService gameFetcherService = config.gameFetcherServiceForTest();
        //given
        List<SavedGamesResponseDto> savedGamesResponseDtos = gameFetcherService.fetchGameListAndSaveInDatabase();
        //then
        assertThat(savedGamesResponseDtos).hasSize(1);


    }

    @Test
    void should_fetch_tree_games_and_save_two_not_existing_game_and_save_in_database() {
        //given
        GameFetcherBasicResponseDto newGameBasicInfo = new GameFetcherBasicResponseDto(1L, "Witcher 3", "thumbnail.jpg");
        GameFetcherDetailsResponseDto gameFetcherDetailsResponseDto = new GameFetcherDetailsResponseDto(
                1L, "Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10), "www.witcher.com",
                systemRequirments, screenShots);
        GameFetcherServiceTestConfiguration config = new GameFetcherServiceTestConfiguration(List.of(newGameBasicInfo),List.of(gameFetcherDetailsResponseDto));
        GameFetcherService gameFetcherServiceOneGame = config.gameFetcherServiceForTest();
        List<SavedGamesResponseDto> savedGamesResponseDto = gameFetcherServiceOneGame.fetchGameListAndSaveInDatabase();

        assertThat(savedGamesResponseDto).hasSize(1);

        //when
        GameFetcherBasicResponseDto newGameBasicInfoOne = new GameFetcherBasicResponseDto(1L, "Witcher 3", "thumbnail.jpg");
        GameFetcherDetailsResponseDto gameFetcherDetailsResponseDtoOne = new GameFetcherDetailsResponseDto(
                1L, "Witcher 3", "thumbnail.jpg", "Short Description", "Long Description", "www.witcher.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2025, 9, 10), "www.witcher.com",
                systemRequirments, screenShots);
        GameFetcherBasicResponseDto newGameBasicInfoTwo = new GameFetcherBasicResponseDto(2L, "CyberPunk 2077", "thumbnail2.jpg");
        GameFetcherDetailsResponseDto gameFetcherDetailsResponseDtoTwo = new GameFetcherDetailsResponseDto(
                2L, "CyberPunk 2077", "thumbnail.jpg2", "Short Description 2", "Long Description 2", "www.cyberpunk.com",
                "RPG", "Windows", "CD Project", LocalDate.of(2024, 10, 11), "www.cyberpunk.com",
                systemRequirments, screenShots);

        GameFetcherBasicResponseDto newGameBasicInfoThree = new GameFetcherBasicResponseDto(3L, "Skyrim", "thumbnail3.jpg");
        GameFetcherDetailsResponseDto gameFetcherDetailsResponseDtoThree = new GameFetcherDetailsResponseDto(
                3L, "Skyrim", "thumbnail.jpg3", "Short Description 3", "Long Description 3", "www.skyrim.com",
                "RPG", "Windows", "Bethesda", LocalDate.of(2020, 11, 4), "www.skyrim.com",
                systemRequirments, screenShots);

        GameFetcherServiceTestConfiguration config2 = new GameFetcherServiceTestConfiguration(List.of(newGameBasicInfoOne, newGameBasicInfoTwo, newGameBasicInfoThree),
                List.of(gameFetcherDetailsResponseDtoOne, gameFetcherDetailsResponseDtoTwo, gameFetcherDetailsResponseDtoThree));
        GameFetcherService gameFetcherService = config2.gameFetcherServiceForTest();
        List<SavedGamesResponseDto> savedGamesResponseDtos = gameFetcherService.fetchGameListAndSaveInDatabase();

        //then
        assertThat(savedGamesResponseDtos).hasSize(3);

    }

}