package com.gameportalapp.infrastructure.crud.gamecontroller;

import com.gameportalapp.domain.game.GameApplicationFacade;
import com.gameportalapp.domain.game.dto.GameDetailsResponseDto;
import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import com.gameportalapp.infrastructure.crud.gamecontroller.dto.response.GetAllGamesResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/game")
@AllArgsConstructor
public class GameApplicationController {
    private final GameApplicationFacade gameApplicationFacade;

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
}
