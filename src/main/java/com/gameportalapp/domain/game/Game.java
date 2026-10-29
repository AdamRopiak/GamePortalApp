package com.gameportalapp.domain.game;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "games")
@Getter
@Setter
class Game {
    public Game(){

    }

    public Game(String profileUrl, String gameName, String thumbnail, String shortDescription, String description,
                String gameUrl, String genre, String platform, String developer, LocalDate releaseDate,
                List<ScreenShotsEntity> screenShots, SystemRequirementsEntity systemRequirements) {
        this.profileUrl = profileUrl;
        this.gameName = gameName;
        this.thumbnail = thumbnail;
        this.shortDescription = shortDescription;
        this.description = description;
        this.gameUrl = gameUrl;
        this.genre = genre;
        this.platform = platform;
        this.developer = developer;
        this.releaseDate = releaseDate;
        this.screenShots = screenShots;
        this.systemRequirements = systemRequirements;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "game_id_seq")
    @SequenceGenerator(
            name = "game_id_seq",
            sequenceName = "game_id_seq",
            allocationSize = 1
    )
    @Column(name="game_id", unique=true, nullable=false)
    private Long gameId;

    @Column(name="profileUrl")
    private String profileUrl;

    @Column(name="game_name")
    private String gameName;

    @Column(name = "thumbnail")
    private String thumbnail;

    @Column(name="shortDescription", columnDefinition = "TEXT")
    private String shortDescription;

    @Column(name="description", columnDefinition = "TEXT")
    private String description;

    @Column(name="gameUrl")
    private String gameUrl;

    @Column(name="genre")
    private String genre;

    @Column(name="platform")
    private String platform;

    @Column(name="developer")
    private String developer;

    @Column(name="releaseDate")
    private LocalDate releaseDate;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ScreenShotsEntity> screenShots = new ArrayList<>();

    @Embedded
    private SystemRequirementsEntity systemRequirements;

    public void addScreenShot(ScreenShotsEntity screenShot) {
        screenShots.add(screenShot);
        screenShot.setGame(this);
    }

    public void removeScreenShot(ScreenShotsEntity screenShot) {
        screenShots.remove(screenShot);
        screenShot.setGame(null);
    }
}
