package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicResponseDto;

import java.util.List;

public class InMemoryGameFetcherBasicInfoService implements GameFetcherBasicInfoInterface {

    private final List<GameFetcherBasicResponseDto> mockedBasicInfo;

    InMemoryGameFetcherBasicInfoService() {
        this.mockedBasicInfo = List.of();
    }

    InMemoryGameFetcherBasicInfoService(List<GameFetcherBasicResponseDto> mockedBasicInfo){
        this.mockedBasicInfo = mockedBasicInfo;
    }


    @Override
    public List<GameFetcherBasicResponseDto> fetchGamesFromRemote() {
        return mockedBasicInfo;
    }
}

