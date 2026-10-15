package com.gameportalapp.infrastructure.gamefetcher;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface GameFetcherRepository extends CrudRepository<GameEntity, Long> {

    @Query("SELECT g.externalGameId FROM GameEntity g")
    Set<Long> findAllExternalIds();


}
