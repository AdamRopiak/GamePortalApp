package com.gameportalapp.domain.game;


import org.springframework.data.repository.Repository;

public interface GameApplicationRepository extends Repository<Game, Long> {


    Game save(Game game);

    boolean existsById(Long id);
}
