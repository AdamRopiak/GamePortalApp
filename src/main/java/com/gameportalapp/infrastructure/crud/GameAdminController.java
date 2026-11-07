package com.gameportalapp.infrastructure.crud;

import com.gameportalapp.domain.game.GameApplicationFacade;
import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import com.gameportalapp.infrastructure.crud.dto.GameDeleteResponseDto;
import com.gameportalapp.infrastructure.crud.dto.GetAllGamesResponseDto;
import com.gameportalapp.infrastructure.crud.dto.PutGameRequestDto;
import com.gameportalapp.infrastructure.crud.dto.PutGameResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/admin")
@AllArgsConstructor
public class GameAdminController {
    private final GameApplicationFacade gameApplicationFacade;

    @GetMapping
    public ResponseEntity<GetAllGamesResponseDto> getAllGames() {
        List<ListOfGamesInfoDto> allGames = gameApplicationFacade.findAllGames();
        GetAllGamesResponseDto getAllGamesResponseDto = GameControllerMapper.mapFromListOfGamesInfoDtoToGetAllGamesResponseDto(allGames);
        return ResponseEntity.ok(getAllGamesResponseDto);
    }

    @GetMapping("/{gameId}")
    public ResponseEntity<GameDetailsResponseDto> getGameById(@PathVariable Long gameId){
        GameDetailsResponseDto gameById = gameApplicationFacade.findGameById(gameId);
        return ResponseEntity.ok(gameById);
    }

    @DeleteMapping("/{gameId}")
    public ResponseEntity<GameDeleteResponseDto> deleteGameById(@PathVariable Long gameId){
        gameApplicationFacade.deleteGameById(gameId);
        GameDeleteResponseDto gameDeleteResponseDto = GameControllerMapper.mapFromGameToDeleteGameResponseDto(gameId);
        return ResponseEntity.ok(gameDeleteResponseDto);
    }

    @PutMapping("/{gameId}")
    public ResponseEntity<PutGameResponseDto> updateGameEntity(@PathVariable Long gameId,
                                                               @RequestBody PutGameRequestDto putRequest){
        SaveGameRequestDto saveGameRequestDto = GameControllerMapper.mapFromPutGameRequestDtoToSaveGameRequestDto(putRequest);
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.completeUpdateGame(gameId, saveGameRequestDto);
        PutGameResponseDto responseDto = new PutGameResponseDto("Game with id: " + saveGameResponseDto.id() + " updated", HttpStatus.OK);
        return ResponseEntity.ok(responseDto);
    }
}
