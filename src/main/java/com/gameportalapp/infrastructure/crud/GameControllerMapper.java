package com.gameportalapp.infrastructure.crud;

import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.infrastructure.crud.dto.GameDeleteResponseDto;
import com.gameportalapp.infrastructure.crud.dto.GetAllGamesResponseDto;
import org.springframework.http.HttpStatus;

import java.util.List;

public class GameControllerMapper {

    static GetAllGamesResponseDto mapFromListOfGamesInfoDtoToGetAllGamesResponseDto(List<ListOfGamesInfoDto> allGames) {
        return new GetAllGamesResponseDto(allGames);
    }

    static GameDeleteResponseDto mapFromGameToDeleteGameResponseDto(Long gameId){
        return new GameDeleteResponseDto("Game with id: " + gameId + " deleted.", HttpStatus.OK);
    }
}
