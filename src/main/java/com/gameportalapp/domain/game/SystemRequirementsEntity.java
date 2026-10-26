package com.gameportalapp.domain.game;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Embeddable
class SystemRequirementsEntity {

    public SystemRequirementsEntity() {
        this.os = os;
        this.processor = processor;
        this.memory = memory;
        this.graphics = graphics;
        this.storage = storage;
    }

    public SystemRequirementsEntity(String os, String processor, String memory, String graphics, String storage) {
        this.os = os;
        this.processor = processor;
        this.memory = memory;
        this.graphics = graphics;
        this.storage = storage;
    }

    private String os;
    private String processor;
    private String memory;
    private String graphics;
    private String storage;
}
