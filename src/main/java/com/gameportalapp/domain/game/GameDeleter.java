package com.gameportalapp.domain.game;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Log4j2
@Service
@Transactional
class GameDeleter {
    private final GameApplicationRepository gameApplicationRepository;

    public void deleteGameById(Long id) {
        if(!gameApplicationRepository.existsById(id)) {
            throw new GameNotFoundException("Game with id: " +id+" not found");
        }
        log.info("Deleting Game with id: " +id);
        gameApplicationRepository.deleteGameByGameId(id);
    }
}
