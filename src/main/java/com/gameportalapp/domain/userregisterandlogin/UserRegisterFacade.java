package com.gameportalapp.domain.userregisterandlogin;

import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserRequestDto;
import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserResponseDto;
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
