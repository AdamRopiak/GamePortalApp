package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicDto;

import java.util.List;

public interface GameFetcherBasicInfoInterface {
    List<GameFetcherBasicDto> fetchGamesFromRemote();
}
