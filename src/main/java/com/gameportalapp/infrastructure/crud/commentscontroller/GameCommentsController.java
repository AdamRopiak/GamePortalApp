package com.gameportalapp.infrastructure.crud.commentscontroller;

import com.gameportalapp.domain.comments.GameCommentsFacade;
import com.gameportalapp.domain.comments.dto.GameCommentDisplayDto;
import com.gameportalapp.domain.comments.dto.GameCommentRequestDto;
import com.gameportalapp.infrastructure.crud.commentscontroller.dto.GameCommentsDto;
import com.gameportalapp.infrastructure.crud.commentscontroller.dto.GameCommentResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/{gameId}")
    public ResponseEntity<GameCommentResponseDto> addCommentToTheGame(@PathVariable Long gameId,
                                                                      @RequestBody GameCommentRequestDto gameCommentRequestDto){
        gameCommentsFacade.addComment(gameId, gameCommentRequestDto);
        GameCommentResponseDto responseDto = new GameCommentResponseDto("Comment added.", HttpStatus.CREATED);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }
}
