package com.gameportalapp.infrastructure.gamefetcher;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "games")
class GameEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "game_id_seq")
    @SequenceGenerator(
            name = "game_id_seq",
            sequenceName = "game_id_seq",
            allocationSize = 1
    )
    @Column(name="game_id", unique=true, nullable=false)
    private Long gameId;

    @Column(unique=true, nullable=false)
    private Long externalGameId;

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


}
