package com.gameportalapp.infrastructure.crud.userregistercontroller;

import com.gameportalapp.domain.userregisterandlogin.UserRegisterFacade;
import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserRequestDto;
import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/register")
@AllArgsConstructor
public class UserRegisterController {

    private final UserRegisterFacade userRegisterFacade;

    @PostMapping
    public ResponseEntity<RegisterUserResponseDto> registerNewUser(@RequestBody RegisterUserRequestDto registerUserRequestDto){
        RegisterUserResponseDto registerUserResponseDto = userRegisterFacade.registerNewUser(registerUserRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerUserResponseDto);
    }
}
