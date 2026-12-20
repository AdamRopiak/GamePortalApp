package com.gameportalapp.domain.game;


import org.springframework.data.domain.Pageable;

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
    public List<Game> findAll(Pageable pageable) {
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
    public void deleteGameByGameId(Long id) {
        db.remove(id);
    }

    @Override
    public List<Game> findByGameNameContainingIgnoreCase(String gameName, Pageable pageable) {
        if (gameName == null || gameName.isBlank()) {
            return findAll(pageable);
        }

        String normalizedQuery = gameName.trim().toLowerCase();

        var stream = db.values()
                .stream()
                .filter(g -> g.getGameName() != null && g.getGameName().toLowerCase().contains(normalizedQuery));

        if (pageable != null && pageable.isPaged()) {
            stream = stream
                    .skip(pageable.getOffset())
                    .limit(pageable.getPageSize());
        }

        return stream.toList();
    }

}
