package com.gameportalapp.infrastructure.gamefetcher;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
class SystemRequirementsEntity {

    private String os;
    private String processor;
    private String memory;
    private String graphics;
    private String storage;
}
