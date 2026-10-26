package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SaveGameRequestDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface GameUpdaterInterface {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "screenShotsDtos", target = "screenShots")
    Game updateGameFromDto(SaveGameRequestDto saveGameRequestDto, @MappingTarget Game game);
}
