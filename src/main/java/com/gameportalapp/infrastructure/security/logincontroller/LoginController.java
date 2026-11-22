package com.gameportalapp.infrastructure.security.logincontroller;

import com.gameportalapp.infrastructure.security.jwt.JwtTokenGenerator;
import com.gameportalapp.infrastructure.security.logincontroller.dto.LoginRequestDto;
import com.gameportalapp.infrastructure.security.logincontroller.dto.LoginResponseDto;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class LoginController {

    private final JwtTokenGenerator jwtTokenGenerator;

     @PostMapping("/api/v1/login")
    public ResponseEntity<LoginResponseDto> authenticateAndGenerateToken(@RequestBody LoginRequestDto loginRequestDto, HttpServletResponse httpServletResponse){
         String token = jwtTokenGenerator.authenticateAndGenerateToken(loginRequestDto);
         LoginResponseDto responseDto = LoginResponseDto.builder()
                 .token(token)
                 .build();
         return ResponseEntity.ok(responseDto);
     }
}
