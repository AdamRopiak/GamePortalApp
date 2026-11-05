package com.gameportalapp.infrastructure.crud;

import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.infrastructure.crud.dto.GetAllGamesResponseDto;

import java.util.List;

public class GameControllerMapper {

    static GetAllGamesResponseDto mapFromListOfGamesInfoDtoToGetAllGamesResponseDto(List<ListOfGamesInfoDto> allGames) {
        return new GetAllGamesResponseDto(allGames);
    }
}
