package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;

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


    public boolean exitsById(Long id) {
        return gameApplicationRepository.existsById(id);
    }
}
