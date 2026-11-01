package com.gameportalapp.infrastructure.gamefetcher;

import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherBasicResponseDto;
import com.gameportalapp.infrastructure.gamefetcher.dto.GameFetcherDetailsResponseDto;
import com.gameportalapp.infrastructure.gamefetcher.dto.SavedGamesResponseDto;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class GameFetcherService {

    private final GameFetcherDetailsInterface gameFetcherDetailsInfo;
    private final GameFetcherBasicInfoInterface gameFetcherBasicInfo;
    private final GameFetcherRepository gameFetcherRepository;

    @Transactional
    public List<SavedGamesResponseDto> fetchGameListAndSaveInDatabase(){

        List<GameFetcherBasicResponseDto> gameFetcherBasicResponseDtos = gameFetcherBasicInfo.fetchGamesFromRemote();

        Set<Long> externalIds = gameFetcherRepository.findAllExternalIds();

        List<Long> gameIdsList = gameFetcherBasicResponseDtos.stream()
                .map(GameFetcherBasicResponseDto::id)
                .filter(id -> !externalIds.contains(id))
                .toList();

        if(gameIdsList.isEmpty()){
            return List.of();
        }

        List<GameFetcherDetailsResponseDto> gameFetcherDetailsResponseDtos = gameFetcherDetailsInfo.fetchGameDetailsInfo(gameIdsList);


        List<GameEntity> gamesToSave = gameFetcherDetailsResponseDtos.stream()
                .filter(dto -> dto.id() != null)
                .map(GameMapper::mapFromGameFetcherDetailsDtoToGameEntity)
                .toList();

        List<GameEntity> savedGames = (List<GameEntity>) gameFetcherRepository.saveAll(gamesToSave);

        return savedGames.stream()
                .map(GameMapper::mapFromEntityToResponseDto)
                .toList();

    }

}
