package com.gameportalapp.domain.game;


import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface GameApplicationRepository extends Repository<Game, Long> {


    Game save(Game game);

    boolean existsById(Long id);

    List<Game> findAll();

    Optional<Game> findById(Long id);

    void deleteGameById(Long id);

    Game updateGame(SaveGameRequestDto saveGameRequestDto);
}
