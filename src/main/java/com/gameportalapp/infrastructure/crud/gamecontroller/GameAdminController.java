package com.gameportalapp.infrastructure.crud.gamecontroller;

import com.gameportalapp.domain.game.GameApplicationFacade;
import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import com.gameportalapp.domain.game.dto.SaveGameResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.request.PatchGameRequestDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.request.PutGameRequestDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.GameDeleteResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.GetAllGamesResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.PostGameResponseDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.UpdateGameResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/admin")
@AllArgsConstructor
@Log4j2
public class GameAdminController {
    private final GameApplicationFacade gameApplicationFacade;

    @PostMapping
    public ResponseEntity<PostGameResponseDto> postGame(@RequestBody SaveGameRequestDto saveGameRequestDto){
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.saveGame(saveGameRequestDto);
        PostGameResponseDto postGameResponseDto = GameControllerMapper.mapFromSaveGameResponseDtoToPostGameResponseDto(saveGameResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(postGameResponseDto);


    }

    @GetMapping
    public ResponseEntity<GetAllGamesResponseDto> getAllGames(Pageable pageable) {
        List<ListOfGamesInfoDto> allGames = gameApplicationFacade.findAllGames(pageable);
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
    public ResponseEntity<UpdateGameResponseDto> completeUpdateGame(@PathVariable Long gameId,
                                                                    @RequestBody PutGameRequestDto putRequest){
        SaveGameRequestDto saveGameRequestDto = GameControllerMapper.mapFromPutGameRequestDtoToSaveGameRequestDto(putRequest);
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.completeUpdateGame(gameId, saveGameRequestDto);
        log.info("Received screenshots count: {}", saveGameRequestDto.screenShotsDtos().size());
        UpdateGameResponseDto responseDto = new UpdateGameResponseDto("Game with id: " + saveGameResponseDto.id() + " updated", HttpStatus.OK);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/{gameId}")
    public ResponseEntity<UpdateGameResponseDto> partiallyUpdateGame(@PathVariable Long gameId,
                                                                     @RequestBody PatchGameRequestDto patchGameRequestDto){
        SaveGameRequestDto saveGameRequestDto = GameControllerMapper.mapFromPatchGameRequestDtoToSaveGameRequestDto(patchGameRequestDto);
        SaveGameResponseDto saveGameResponseDto = gameApplicationFacade.partiallyUpdateGame(gameId, saveGameRequestDto);
        UpdateGameResponseDto responseDto = new UpdateGameResponseDto("Game with id: " + saveGameResponseDto.id() + " updated", HttpStatus.OK);
        return ResponseEntity.ok(responseDto);
    }
}
