package com.gameportalapp.infrastructure.config.init;

import com.gameportalapp.domain.userregisterandlogin.User;
import com.gameportalapp.domain.userregisterandlogin.UserRegisterAndLoginRepository;
import com.gameportalapp.domain.userregisterandlogin.UserRegisterFacade;
import com.gameportalapp.infrastructure.usersecurity.Role;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@AllArgsConstructor
@Log4j2
public class AdminInitService implements CommandLineRunner {

    private  final UserRegisterAndLoginRepository userRegisterAndLoginRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminProperties adminProperties;

    @Override
    public void run(String... args) throws Exception {
        if(!userRegisterAndLoginRepository.existsByEmail(adminProperties.adminEmail())){
            String password = passwordEncoder.encode(adminProperties.password());
            User adminUser = new User(
                    adminProperties.name(),
                    "",
                    password,
                    adminProperties.adminEmail(),
                    adminProperties.nickname(),
                    true,
                    Set.of(Role.USER,Role.ADMIN)
            );
            userRegisterAndLoginRepository.save(adminUser);
            log.info("Admin account created");
        }else{
            log.info("Admin account already exists in database");
        }
    }
}
