package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CompleteGameUpdateInterface {
    @Mapping(target = "screenShots", ignore = true)
    void completeUpdateGameFromDto(SaveGameRequestDto saveGameRequestDto, @MappingTarget Game game);
}
