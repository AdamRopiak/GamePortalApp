package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryGameApplicationRepository implements GameApplicationRepository {
    ConcurrentHashMap<Long, Game> db = new ConcurrentHashMap<>();
    AtomicInteger index = new AtomicInteger(1);

    @Override
    public Game save(Game game) {
        if (game.getGameId() == null) {
            long index = this.index.getAndIncrement();
            game.setGameId(index);
            db.put(index, game);
        }else {
            db.put(game.getGameId(), game);
        }
        return game;
    }

    @Override
    public boolean existsById(Long id) {
        return db.values().stream().anyMatch(g -> g.getGameId() == id);
    }

    @Override
    public List<Game> findAll() {
        return db.values()
                .stream()
                .toList();
    }

    @Override
    public Optional<Game> findById(Long id) {
        Game game = db.get(id);
        return Optional.ofNullable(game);
    }

    @Override
    public void deleteGameById(Long id) {
        db.remove(id);
    }

    @Override
    public Game updateGame(SaveGameRequestDto saveGameRequestDto) {

        return null;
    }
}
