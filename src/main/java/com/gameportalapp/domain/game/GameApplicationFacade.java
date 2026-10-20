package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class GameApplicationFacade {

    private final GameApplicationRepository gameApplicationRepository;

    SaveGameResponseDto saveGame(SaveGameRequestDto saveGameRequestDto) {
        Game gameToSave = GameMapper.mapFromSaveGameRequestDtoToGame(saveGameRequestDto);
        Game save = gameApplicationRepository.save(gameToSave);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }


}
