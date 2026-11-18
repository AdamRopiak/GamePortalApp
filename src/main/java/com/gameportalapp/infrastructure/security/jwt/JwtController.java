package com.gameportalapp.infrastructure.security.jwt;

import com.gameportalapp.infrastructure.security.jwt.dto.LoginRequestDto;
import com.gameportalapp.infrastructure.security.jwt.dto.LoginResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class JwtController {

    private final JwtTokenGenerator jwtTokenGenerator;

     @PostMapping("/api/v1/login")
    public ResponseEntity<LoginResponseDto> authenticateAndGenerateToken(@RequestBody LoginRequestDto loginRequestDto){
         String token = jwtTokenGenerator.authenticateAndGenerateToken(loginRequestDto);
         LoginResponseDto responseDto = LoginResponseDto.builder()
                 .token(token)
                 .build();
         return ResponseEntity.ok(responseDto);
     }
}
