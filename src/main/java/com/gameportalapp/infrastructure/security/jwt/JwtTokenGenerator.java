package com.gameportalapp.infrastructure.security.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.gameportalapp.infrastructure.security.jwt.dto.LoginRequestDto;
import com.gameportalapp.infrastructure.usersecurity.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.time.*;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JwtTokenGenerator {

    private final AuthenticationManager authenticationManager;
    private final Clock clock;
    private final JwtConfigurationProperties jwtConfigurationProperties;

    public String authenticateAndGenerateToken(LoginRequestDto loginRequestDto) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequestDto.userName(), loginRequestDto.password());
        Authentication authenticate = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        SecurityUser securityUser = (SecurityUser) authenticate.getPrincipal();
        List<String> roleList = securityUser.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        Instant issuedAt = LocalDateTime.now(clock).toInstant(ZoneOffset.UTC);
        Instant expiredAt = issuedAt.plus(Duration.ofMinutes(jwtConfigurationProperties.expirationMinutes()));
        return JWT.create()
                .withSubject(securityUser.getUsername())
                .withClaim("userId", securityUser.getUserId())
                .withClaim("roles", roleList)
                .withIssuedAt(issuedAt)
                .withExpiresAt(expiredAt)
                .withIssuer(jwtConfigurationProperties.issuer())
                .sign(Algorithm.HMAC256(jwtConfigurationProperties.secret()));
    }
}
