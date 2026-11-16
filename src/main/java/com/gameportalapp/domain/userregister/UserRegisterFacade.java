package com.gameportalapp.domain.userregister;

import com.gameportalapp.domain.userregister.dto.RegisterUserRequestDto;
import com.gameportalapp.domain.userregister.dto.RegisterUserResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@AllArgsConstructor
@Service
public class UserRegisterFacade {

    private final UserRegisterService userRegisterService;

    public RegisterUserResponseDto registerNewUser(RegisterUserRequestDto register) {
        return userRegisterService.registerNewUser(register);
    }

}
