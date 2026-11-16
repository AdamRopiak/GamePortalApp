package com.gameportalapp.domain.userregister;

import org.springframework.data.repository.Repository;

public interface UserRegisterRepository extends Repository<User, Long> {
    User save (User user);

    User findByEmail(String email);

    boolean existsByEmail(String email);
}
