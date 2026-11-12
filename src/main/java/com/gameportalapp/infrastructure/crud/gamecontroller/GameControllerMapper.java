package com.gameportalapp.infrastructure.crud.gamecontroller;

import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.request.PatchGameRequestDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.request.PutGameRequestDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.GameDeleteResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.GetAllGamesResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.PostGameResponseDto;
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

    public static SaveGameRequestDto mapFromPatchGameRequestDtoToSaveGameRequestDto(PatchGameRequestDto patchGameRequestDto) {
        return SaveGameRequestDto.builder()
                .profileUrl(patchGameRequestDto.profileUrl())
                .gameName(patchGameRequestDto.gameName())
                .thumbnail(patchGameRequestDto.thumbnail())
                .shortDescription(patchGameRequestDto.shortDescription())
                .description(patchGameRequestDto.description())
                .gameUrl(patchGameRequestDto.gameUrl())
                .genre(patchGameRequestDto.genre())
                .platform(patchGameRequestDto.platform())
                .developer(patchGameRequestDto.developer())
                .releaseDate(patchGameRequestDto.releaseDate())
                .systemRequirements(patchGameRequestDto.systemRequirements())
                .screenShotsDtos(patchGameRequestDto.screenShotsDtos())
                .build();
    }

    public static PostGameResponseDto mapFromSaveGameResponseDtoToPostGameResponseDto(SaveGameResponseDto saveGameResponseDto) {
        return PostGameResponseDto.builder()
                .gameId(saveGameResponseDto.id())
                .title(saveGameResponseDto.title())
                .gameUrl(saveGameResponseDto.gameUrl())
                .build();
    }
}
