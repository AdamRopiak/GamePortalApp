package com.gameportalapp.domain.userregister;

import org.springframework.security.crypto.password.PasswordEncoder;

public class UserRegisterFacadeConfiguration {

    public static UserRegisterFacade createUserLoginAndRegisterFacade(UserRegisterRepository userLoginAndRegisterRepository, PasswordEncoder passwordEncoder){
        return new UserRegisterFacade(userLoginAndRegisterRepository, passwordEncoder);
    }
}
