package com.gameportalapp.infrastructure.gamefetcher;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="screen_shots")
class ScreenShotsEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="game_id")
    private GameEntity game;

    @Column(name="external_image_id")
    private Long externalImageId;

    @Column(name="screen_shot_url", columnDefinition = "TEXT")
    private String screenShotUrl;
}
