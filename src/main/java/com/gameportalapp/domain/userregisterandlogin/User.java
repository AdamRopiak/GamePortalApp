package com.gameportalapp.domain.userregisterandlogin;

import com.gameportalapp.infrastructure.usersecurity.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "game_users")
@Getter
@Setter
public class User {
    public User() {
    }

    public User(String name, String surname, String password, String email, boolean isEnabled, Set<Role> roles) {
        this.name = name;
        this.surname = surname;
        this.password = password;
        this.email = email;
        this.isEnabled = isEnabled;
        this.roles = roles;
    }

    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_id_seq")
    @SequenceGenerator(
            name = "user_id_seq",
            sequenceName = "user_id_seq",
            allocationSize = 1
    )
    @Id
    @Column(name="user_id", unique=true, nullable=false)
    private Long userId;
    private String name;
    private String surname;
    private String password;
    @Column(unique = true, nullable = false)
    private String email;
    private boolean isEnabled;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Set<Role> roles = new HashSet<>();




}
