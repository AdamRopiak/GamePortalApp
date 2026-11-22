package com.gameportalapp.infrastructure.security.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.gameportalapp.infrastructure.security.jwt.dto.JwtAuthenticatedUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.util.List;

@Component
@AllArgsConstructor
public class JwtAuthTokenFilter extends OncePerRequestFilter {

    private final JwtKeyPairConfig jwtKeyPairConfig;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorizationHeader = request.getHeader("Authorization");
        if(authorizationHeader == null){
            filterChain.doFilter(request, response);
            return;
        }

        try {
            JWTVerifier jwtVerifier = JWT.require(Algorithm.RSA256((RSAPublicKey) jwtKeyPairConfig.keyPair().getPublic(), null)).build();
            String token = authorizationHeader.substring(7);
            DecodedJWT decodedJWT = jwtVerifier.verify(token);
            String decodedLogin = decodedJWT.getSubject();
            Long decodedUserId = decodedJWT.getClaim("userId").asLong();
            JwtAuthenticatedUser userDetail = JwtAuthenticatedUser.builder()
                    .email(decodedLogin)
                    .userId(decodedUserId)
                    .build();
            List<SimpleGrantedAuthority> roles = decodedJWT.getClaim("roles")
                    .asList(String.class)
                    .stream()
                    .map(SimpleGrantedAuthority::new)
                    .toList();

            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetail, null, roles);
            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            filterChain.doFilter(request, response);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
