package com.gameportalapp.domain.game;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
class GameSystemRequirementsEntity {
    private String os;
    private String processor;
    private String memory;
    private String graphics;
    private String storage;


    public GameSystemRequirementsEntity() {

    }

    public GameSystemRequirementsEntity(String os, String processor, String memory, String graphics, String storage) {
        this.os = os;
        this.processor = processor;
        this.memory = memory;
        this.graphics = graphics;
        this.storage = storage;
    }
}
