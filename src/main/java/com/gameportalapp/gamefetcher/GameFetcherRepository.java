package com.gameportalapp.gamefetcher;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameFetcherRepository extends CrudRepository<GameEntity, Long> {



}
