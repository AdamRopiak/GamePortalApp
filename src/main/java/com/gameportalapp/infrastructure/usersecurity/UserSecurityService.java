package com.gameportalapp.infrastructure.usersecurity;

import com.gameportalapp.domain.userregisterandlogin.User;
import com.gameportalapp.domain.userregisterandlogin.UserRegisterAndLoginRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@AllArgsConstructor
public class UserSecurityService implements UserDetailsService {

    private final UserRegisterAndLoginRepository userRegisterAndLoginRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRegisterAndLoginRepository.findByEmail(username)
                .orElseThrow(()-> new UsernameNotFoundException("User with email: " + username + " not found."));
        return new SecurityUser(user);
    }

}
