package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;

import java.util.List;

public interface GameFetcherDetailsInterface {
    List<GameFetcherDetailsResponseDto> fetchGameDetailsInfo(List<Long> gameIds);
}
