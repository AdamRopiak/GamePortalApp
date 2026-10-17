package com.gameportalapp.infrastructure.gamefetcher;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryGameFetcherRepository implements GameFetcherRepository {

    Map<Long, GameEntity> db = new ConcurrentHashMap<>();

    @Override
    public Set<Long> findAllExternalIds() {
        return Set.of();
    }

    @Override
    public <S extends GameEntity> S save(S entity) {
        return null;
    }

    @Override
    public <S extends GameEntity> Iterable<S> saveAll(Iterable<S> entities) {
        return null;
    }

    @Override
    public Optional<GameEntity> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public Iterable<GameEntity> findAll() {
        return null;
    }

    @Override
    public Iterable<GameEntity> findAllById(Iterable<Long> longs) {
        return null;
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(GameEntity entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends GameEntity> entities) {

    }

    @Override
    public void deleteAll() {

    }
}
