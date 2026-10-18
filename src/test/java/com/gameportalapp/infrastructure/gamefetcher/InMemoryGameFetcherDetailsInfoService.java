package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;

import java.util.List;

public class InMemoryGameFetcherDetailsInfoService implements GameFetcherDetailsInterface{

    private final List<GameFetcherDetailsResponseDto> mockedDetailsInfo;

    InMemoryGameFetcherDetailsInfoService() {
        this.mockedDetailsInfo = List.of();
    }
    InMemoryGameFetcherDetailsInfoService(List<GameFetcherDetailsResponseDto> mockedDetailsInfo) {
        this.mockedDetailsInfo = mockedDetailsInfo;
    }

    @Override
    public List<GameFetcherDetailsResponseDto> fetchGameDetailsInfo(List<Long> gameIds) {
        return mockedDetailsInfo.stream()
                .filter(dto -> gameIds.contains(dto.id()))
                .toList();
    }
}
