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

    List<ListOfGamesInfoDto> findAllGames(Pageable pageable){
        return gameApplicationRepository.findAll(pageable)
                .stream()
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
