package com.gameportalapp.infrastructure.crud.gamecontroller.dto.response;

import com.gameportalapp.domain.game.dto.ListOfGamesInfoDto;
import lombok.Builder;

import java.util.List;

@Builder
public record GetAllGamesResponseDto(List<ListOfGamesInfoDto> allGames) {
}
