package com.gameportalapp.infrastructure.crud.gamecontroller.error;

import com.gameportalapp.domain.game.GameNotFoundException;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
@Log4j2
public class GameControllerErrorHandler {

    @ExceptionHandler(GameNotFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GameErrorResponseDto gameNotExistException(GameNotFoundException gameNotFoundException){
        String message = gameNotFoundException.getMessage();
        log.error(message);
        return new GameErrorResponseDto(message, HttpStatus.NOT_FOUND);


    }
}
