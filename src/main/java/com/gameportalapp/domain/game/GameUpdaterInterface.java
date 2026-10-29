package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {SystemRequirementsMapper.class}
)
public interface GameUpdaterInterface {


    void updateGameFromDto(SaveGameRequestDto saveGameRequestDto, @MappingTarget Game game);
}
