package com.gameportalapp.domain.game;

import com.gameportalapp.domain.game.dto.SystemRequirmentsDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
interface GameSystemRequirementsMapper {

        GameSystemRequirementsEntity map(SystemRequirmentsDto dto);

}
