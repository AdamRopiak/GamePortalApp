package com.gameportalapp.gamefetcher;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GameFetcherService {

    private final GameFetcherDetailsInfoService gameFetcherDetailsInfoService;
    private final GameFetcherBasicInfoService gameFetcherBasicInfoService;
    private final GameFetcherRepository gameFetcherRepository;



}
