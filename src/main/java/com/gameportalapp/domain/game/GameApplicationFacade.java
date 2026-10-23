package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class GameApplicationFacade {

    private final GameApplicationRepository gameApplicationRepository;

    SaveGameResponseDto saveGame(SaveGameRequestDto saveGameRequestDto) {
        if(saveGameRequestDto == null){
            return null;
        }
        Game gameToSave = GameMapper.mapFromSaveGameRequestDtoToGame(saveGameRequestDto);
        Game save = gameApplicationRepository.save(gameToSave);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }

    List<ListOfGamesInfoDto> findAllGames(){
        return gameApplicationRepository.findAll()
                .stream()
                .map(GameMapper::mapFromGameToListOfGamesInfoDto)
                .toList();

    }
    public boolean exitsById(Long id) {
        return gameApplicationRepository.existsById(id);
    }

    public GameDetailsResponseDto findGameById(Long id) {
        return gameApplicationRepository.findByid(id)
                .map(GameMapper::mapFromGameToGameDetialsResponseDto)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " +id+" not found"));

    }
}
