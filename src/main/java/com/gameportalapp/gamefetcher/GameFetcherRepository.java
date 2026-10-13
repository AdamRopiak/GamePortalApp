package com.gameportalapp.gamefetcher;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface GameFetcherRepository extends CrudRepository<GameEntity, Long> {

    @Query("SELECT g.profileUrl FROM GameEntity g")
    Set<String> findAllProfileUrls();


}
