package com.gameportalapp.gamefetcher;

import jakarta.persistence.*;

@Entity
@Table(name="screen_shots")
public class ScreenShotsEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="game_id")
    private GameEntity game;

    @Column(name="external_image_url")
    private Long exteralImageId;

    @Column(name="screen_shot_url")
    private String screenShotUrl;
}
