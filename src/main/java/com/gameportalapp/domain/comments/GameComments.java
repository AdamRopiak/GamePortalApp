package com.gameportalapp.domain.comments;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "comments")
@Getter
@Setter
class GameComments {
    public GameComments() {
    }

    public GameComments(String comment, Long userId, Long gameId) {
        this.comment = comment;
        this.userId = userId;
        this.gameId = gameId;
    }
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comments_id_seq")
    @SequenceGenerator(
            name = "comments_id_seq",
            sequenceName = "comments_id_seq",
            allocationSize = 1
    )
    @Id
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String comment;

    @Column(nullable = false, name = "user_id")
    private Long userId;

    @Column(nullable = false, name = "game_id")
    private Long gameId;




}
