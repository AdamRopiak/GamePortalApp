package com.gameportalapp.gamefetcher;

import com.gameportalapp.gamefetcher.dto.ScreenShotsDto;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "games")
class GameEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="game_id", unique=true, nullable=false)
    private String gameId;

    @Column(unique=true, nullable=false)
    private String profileUrl;

    @Column(name="game_name")
    private String gameName;

    @Column(name = "thumbnail")
    private String thumbnail;

    @Column(name="short_description")
    private String shortDescription;

    @Column(name="description", columnDefinition = "TEXT")
    private String description;

    @Column(name="game_url")
    private String gameUrl;

    @Column(name="genre")
    private String genre;

    @Column(name="platform")
    private String platform;

    @Column(name="developer")
    private String developer;

    @Column(name="release_date")
    private LocalDate releaseDate;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    @Column(name="screen_shots")
    private List<ScreenShotsEntity> screenShots = new ArrayList<>();

    @Embedded
    private SystemRequirementsEntity systemRequirements;


}
