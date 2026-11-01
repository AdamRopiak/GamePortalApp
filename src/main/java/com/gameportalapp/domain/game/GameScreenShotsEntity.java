package com.gameportalapp.domain.game;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="screen_shots")
class GameScreenShotsEntity {
    public GameScreenShotsEntity(){

    }

    public GameScreenShotsEntity(Game game, String screenShotUrl) {
        this.game = game;
        this.screenShotUrl = screenShotUrl;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "screens_id_seq")
    @SequenceGenerator(
            name = "screens_id_seq",
            sequenceName = "screens_id_seq",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="game_id")
    private Game game;

    @Column(name="screen_shot_url", columnDefinition = "TEXT")
    private String screenShotUrl;
}
