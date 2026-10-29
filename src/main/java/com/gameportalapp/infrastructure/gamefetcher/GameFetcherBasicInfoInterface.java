package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicResponseDto;

import java.util.List;

interface GameFetcherBasicInfoInterface {
    List<GameFetcherBasicResponseDto> fetchGamesFromRemote();
}
