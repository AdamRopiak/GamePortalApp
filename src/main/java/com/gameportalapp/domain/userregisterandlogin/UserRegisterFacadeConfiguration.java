package com.gameportalapp.domain.userregisterandlogin;

import org.springframework.security.crypto.password.PasswordEncoder;

public class UserRegisterFacadeConfiguration {

    public static UserRegisterFacade createUserLoginAndRegisterFacade(UserRegisterAndLoginRepository userLoginAndRegisterRepository, PasswordEncoder passwordEncoder){
        UserRegisterService userRegisterService = new UserRegisterService(userLoginAndRegisterRepository, passwordEncoder);
        return new UserRegisterFacade(userRegisterService);
    }
}
