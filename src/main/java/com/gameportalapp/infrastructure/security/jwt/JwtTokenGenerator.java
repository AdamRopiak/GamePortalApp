package com.gameportalapp.infrastructure.security.jwt;

import com.gameportalapp.infrastructure.security.jwt.dto.LoginRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtTokenGenerator {

    private final AuthenticationManager authenticationManager;

    public String authenticateAndGenerateToken(LoginRequestDto loginRequestDto) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequestDto.userName(), loginRequestDto.password());
        Authentication authenticate = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        return "231232";
    }
}
