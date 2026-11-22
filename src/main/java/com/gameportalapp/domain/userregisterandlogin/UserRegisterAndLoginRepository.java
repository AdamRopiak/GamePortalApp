package com.gameportalapp.domain.userregisterandlogin;

import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface UserRegisterAndLoginRepository extends Repository<User, Long> {
    User save (User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
