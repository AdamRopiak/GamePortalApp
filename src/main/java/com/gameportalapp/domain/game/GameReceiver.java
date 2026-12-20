package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
class GameReceiver {
    private  final GameApplicationRepository gameApplicationRepository;

    List<ListOfGamesInfoDto> findAllGames(String search, Pageable pageable){
        List<Game> games = (search == null || search.isBlank())
                ? gameApplicationRepository.findAll(pageable)
                : gameApplicationRepository.findByGameNameContainingIgnoreCase(search.trim(), pageable);

        return games.stream()
                .map(GameMapper::mapFromGameToListOfGamesInfoDto)
                .toList();
    }

    public boolean existsById(Long id) {
        return gameApplicationRepository.existsById(id);
    }

    public GameDetailsResponseDto findGameById(Long id) {
        return gameApplicationRepository.findById(id)
                .map(GameMapper::mapFromGameToGameDetialsResponseDto)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " +id+" not found"));
    }

}
