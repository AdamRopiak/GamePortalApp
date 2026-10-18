package com.gameportalapp.infrastructure.gamefetcher;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryGameFetcherRepository implements GameFetcherRepository {

    Map<Long, GameEntity> db = new ConcurrentHashMap<>();
    AtomicInteger index = new AtomicInteger(0);

    @Override
    public Set<Long> findAllExternalIds() {
        return Set.of();
    }

    @Override
    public <S extends GameEntity> S save(S entity) {
        long id = index.getAndIncrement();
        db.put(entity.getGameId(), entity);
        return entity ;
    }
    @Override
    public <S extends GameEntity> Iterable<S> saveAll(Iterable<S> entities) {
        List<S> savedList = new ArrayList<>();
        for(S entity : entities) {
            long id = index.getAndIncrement();
            db.put(id, entity);
            savedList.add(entity);
        }
        return savedList;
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
