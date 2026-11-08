package com.gameportalapp.infrastructure.crud.commentscontroller;

import com.gameportalapp.domain.comments.GameCommentsFacade;
import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.infrastructure.crud.commentscontroller.dto.GameCommentsDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/comments")
@AllArgsConstructor
public class GameCommentsController {

    private final GameCommentsFacade gameCommentsFacade;

    @GetMapping("/{gameId}")
    public ResponseEntity<GameCommentsDto> displayCommentForGame(@PathVariable Long gameId){
        List<GameCommentDisplayDto> commentsByGameId = gameCommentsFacade.findCommentsByGameId(gameId);
        GameCommentsDto gameCommentsDto = GameCommentsMapper.mapFromGameCommentDisplayDtoToGameCommentsDto(commentsByGameId);
        return ResponseEntity.ok(gameCommentsDto);
    }
}
