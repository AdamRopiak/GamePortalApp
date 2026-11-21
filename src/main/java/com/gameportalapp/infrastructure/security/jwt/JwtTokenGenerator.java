package com.gameportalapp.infrastructure.security.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.RSAKeyProvider;
import com.gameportalapp.infrastructure.security.jwt.dto.LoginRequestDto;
import com.gameportalapp.infrastructure.usersecurity.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.time.*;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtTokenGenerator {

    public static final String USER_ID_CLAIM = "userId";
    public static final String ROLES_CLAIM = "roles";

    private final AuthenticationManager authenticationManager;
    private final Clock clock;
    private final JwtConfigurationProperties jwtConfigurationProperties;
    private final JwtKeyPairConfig jwtKeyPairConfig;


    public String authenticateAndGenerateToken(LoginRequestDto loginRequestDto) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequestDto.userName(), loginRequestDto.password());
        Authentication authenticate = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        SecurityUser securityUser = (SecurityUser) authenticate.getPrincipal();
        List<String> roleList = securityUser.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        Instant issuedAt = LocalDateTime.now(clock).toInstant(ZoneOffset.UTC);
        Instant expiredAt = issuedAt.plus(Duration.ofMinutes(jwtConfigurationProperties.expirationMinutes()));
        String issuer = jwtConfigurationProperties.issuer();
        Algorithm algorithm = null;
        try {
            algorithm = Algorithm.RSA256(null, (RSAPrivateKey) jwtKeyPairConfig.keyPair().getPrivate());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        return JWT.create()
                .withSubject(securityUser.getUsername())
                .withClaim(USER_ID_CLAIM, securityUser.getUserId())
                .withClaim(ROLES_CLAIM, roleList)
                .withIssuedAt(issuedAt)
                .withExpiresAt(expiredAt)
                .withIssuer(issuer)
                .sign(algorithm);
    }
}
