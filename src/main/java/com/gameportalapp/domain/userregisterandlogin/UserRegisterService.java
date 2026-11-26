package com.gameportalapp.domain.userregisterandlogin;

import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserRequestDto;
import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserResponseDto;
import com.gameportalapp.infrastructure.usersecurity.Role;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@AllArgsConstructor
@Log4j2
@Service
class UserRegisterService {

    private final UserRegisterAndLoginRepository userLoginAndRegisterRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserResponseDto registerNewUser(RegisterUserRequestDto register) {
        if (userLoginAndRegisterRepository.existsByEmail(register.email())) {
            throw new UserAlreadyExistException("User: " + register.email() + " already exists.");
        }
        String encodedPassword = passwordEncoder.encode(register.password());
        User createUser = new User(
                register.name(),
                register.surname(),
                encodedPassword,
                register.email(),
                register.nickname(),
                true,
                Set.of(Role.USER)
        );

        User savedUser = userLoginAndRegisterRepository.save(createUser);
        log.info("User with email: {} created.", savedUser.getEmail());
        return RegisterUserResponseDto.builder()
                .message("User with email: " + savedUser.getEmail() + " created.")
                .build();
    }
}
