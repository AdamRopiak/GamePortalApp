package com.gameportalapp.infrastructure.crud.gamecontroller.dto.request;

import com.gameportalapp.domain.game.dto.ScreenShotRequestDto;
import com.gameportalapp.domain.game.dto.SystemRequirmentsDto;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record PatchGameRequestDto(
        String profileUrl,
        String gameName,
        String thumbnail,
        String shortDescription,
        String description,
        String gameUrl,
        String genre,
        String platform,
        String developer,
        LocalDate releaseDate,
        SystemRequirmentsDto systemRequirements,
        List<ScreenShotRequestDto> screenShotsDtos
) {
}
