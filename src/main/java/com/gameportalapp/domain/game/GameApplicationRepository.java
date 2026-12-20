package com.gameportalapp.domain.game;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

interface GameApplicationRepository extends Repository<Game, Long> {


    Game save(Game game);

    boolean existsById(Long id);

    List<Game> findAll(Pageable pageable);

    Optional<Game> findById(Long id);

    void deleteGameByGameId(Long id);

    List<Game> findByGameNameContainingIgnoreCase(String gameName, Pageable pageable);
}
