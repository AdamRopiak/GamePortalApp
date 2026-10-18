package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicResponseDto;
import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;

import java.util.List;

public class GameFetcherServiceTestConfiguration {
    private final InMemoryGameFetcherBasicInfoService mockedBasicInfo;
    private final InMemoryGameFetcherDetailsInfoService mockedDetailsInfo;
    private final InMemoryGameFetcherRepository mockedGameFetcherRepository;

    public GameFetcherServiceTestConfiguration() {

        this.mockedBasicInfo = new InMemoryGameFetcherBasicInfoService();
        this.mockedDetailsInfo = new InMemoryGameFetcherDetailsInfoService();
        this.mockedGameFetcherRepository = new InMemoryGameFetcherRepository();
    }
    public GameFetcherServiceTestConfiguration(InMemoryGameFetcherBasicInfoService basicInfoService,
                                               InMemoryGameFetcherDetailsInfoService detailsInfoService,
                                               InMemoryGameFetcherRepository repo) {
        this.mockedBasicInfo = basicInfoService;
        this.mockedDetailsInfo = detailsInfoService;
        this.mockedGameFetcherRepository = repo;
    }
    public GameFetcherServiceTestConfiguration(
            List<GameFetcherBasicResponseDto> remoteBasicGames,
            List<GameFetcherDetailsResponseDto> remoteDetailsGames) {
        this.mockedBasicInfo = new InMemoryGameFetcherBasicInfoService(remoteBasicGames);
        this.mockedDetailsInfo = new InMemoryGameFetcherDetailsInfoService(remoteDetailsGames);
        this.mockedGameFetcherRepository = new InMemoryGameFetcherRepository();
    }

    public GameFetcherService gameFetcherServiceForTest() {
        return new GameFetcherService(mockedDetailsInfo, mockedBasicInfo, mockedGameFetcherRepository);
    }

}
