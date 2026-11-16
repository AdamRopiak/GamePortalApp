package com.gameportalapp.domain.userregister;

import org.springframework.security.crypto.password.PasswordEncoder;

public class UserRegisterFacadeConfiguration {

    public static UserRegisterFacade createUserLoginAndRegisterFacade(UserRegisterRepository userLoginAndRegisterRepository, PasswordEncoder passwordEncoder){
        UserRegisterService userRegisterService = new UserRegisterService(userLoginAndRegisterRepository, passwordEncoder);
        return new UserRegisterFacade(userRegisterService);
    }
}
