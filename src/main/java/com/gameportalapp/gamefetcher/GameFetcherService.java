package com.gameportalapp.gamefetcher;

import com.gameportalapp.gamefetcher.dto.GameFetcherBasicDto;
import com.gameportalapp.gamefetcher.dto.GameFetcherDetailsResponseDto;
import com.gameportalapp.gamefetcher.dto.GameFetcherResponseDto;
import com.gameportalapp.gamefetcher.dto.SavedGamesResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class GameFetcherService {

    private final GameFetcherDetailsInfoService gameFetcherDetailsInfoService;
    private final GameFetcherBasicInfoService gameFetcherBasicInfoService;
    private final GameFetcherRepository gameFetcherRepository;

    public List<SavedGamesResponseDto> fetchGameListAndSaveInDatabase(){

        List<GameFetcherBasicDto> gameFetcherBasicDtos = gameFetcherBasicInfoService.fetchGamesFromRemote();

        Set<String> allProfileUrls = gameFetcherRepository.findAllProfileUrls();

        List<Long> gameIdsList = gameFetcherBasicDtos.stream()
                .map(GameFetcherBasicDto::id)
                .filter(id -> !allProfileUrls.contains(id))
                .toList();

        if(gameIdsList.isEmpty()){
            return List.of();
        }

        List<GameFetcherDetailsResponseDto> gameFetcherDetailsResponseDtos = gameFetcherDetailsInfoService.fetchGameDetailsInfo(gameIdsList);


        List<GameEntity> gamesToSave = gameFetcherDetailsResponseDtos.stream()
                .filter(dto -> dto.id() != null)
                .map(GameMapper::mapFromGameFetcherDetailsDtoToGameEntity)
                .toList();

        List<GameEntity> savedGames = (List<GameEntity>) gameFetcherRepository.saveAll(gamesToSave);

        return savedGames.stream()
                .map(GameMapper::mapFromEntityToResponseDto)
                .toList();

    }

    private void saveGamesToDatabase(List<GameFetcherDetailsResponseDto> gamesToSave){
        List<GameEntity> gameToSave = gamesToSave.stream()
                .map(GameMapper::mapFromGameFetcherDetailsDtoToGameEntity)
                .toList();

        gameFetcherRepository.saveAll(gameToSave);
    }

}
