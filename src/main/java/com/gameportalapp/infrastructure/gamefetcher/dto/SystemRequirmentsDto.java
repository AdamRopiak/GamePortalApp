package com.gameportalapp.infrastructure.gamefetcher.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SystemRequirmentsDto(
        String os,
        String processor,
        String memory,
        String graphics,
        String storage
) {
}
