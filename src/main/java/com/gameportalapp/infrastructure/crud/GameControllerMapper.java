package com.gameportalapp.infrastructure.crud;

import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.infrastructure.crud.dto.GameDeleteResponseDto;
import com.gameportalapp.infrastructure.crud.dto.GetAllGamesResponseDto;
import com.gameportalapp.infrastructure.crud.dto.PutGameRequestDto;
import com.gameportalapp.infrastructure.crud.dto.PutGameResponseDto;
import org.springframework.http.HttpStatus;

import java.util.List;

public class GameControllerMapper {

    static GetAllGamesResponseDto mapFromListOfGamesInfoDtoToGetAllGamesResponseDto(List<ListOfGamesInfoDto> allGames) {
        return new GetAllGamesResponseDto(allGames);
    }

    static GameDeleteResponseDto mapFromGameToDeleteGameResponseDto(Long gameId){
        return new GameDeleteResponseDto("Game with id: " + gameId + " deleted.", HttpStatus.OK);
    }

    public static SaveGameRequestDto mapFromPutGameRequestDtoToSaveGameRequestDto(PutGameRequestDto putRequest) {
        return SaveGameRequestDto.builder()
                .profileUrl(putRequest.profileUrl())
                .gameName(putRequest.gameName())
                .thumbnail(putRequest.thumbnail())
                .shortDescription(putRequest.shortDescription())
                .description(putRequest.description())
                .gameUrl(putRequest.gameUrl())
                .genre(putRequest.genre())
                .platform(putRequest.platform())
                .developer(putRequest.developer())
                .releaseDate(putRequest.releaseDate())
                .systemRequirements(putRequest.systemRequirements())
                .screenShotsDtos(putRequest.screenShotsDtos())
                .build();
    }

}
