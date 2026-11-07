package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
class GameAdder {
    private final GameApplicationRepository gameApplicationRepository;

    SaveGameResponseDto saveGame(SaveGameRequestDto saveGameRequestDto) {
        if(saveGameRequestDto == null){
            return null;
        }
        Game gameToSave = GameMapper.mapFromSaveGameRequestDtoToGame(saveGameRequestDto);
        Game save = gameApplicationRepository.save(gameToSave);
        return GameMapper.mapFromGameToSaveGameResponseDto(save);
    }
}
