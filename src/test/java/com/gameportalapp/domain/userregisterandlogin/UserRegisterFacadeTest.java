package com.gameportalapp.domain.userregisterandlogin;

import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserRequestDto;
import com.gameportalapp.domain.userregisterandlogin.dto.RegisterUserResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

class UserRegisterFacadeTest {

    private final UserRegisterAndLoginRepository userRepository = new InMemoryUserRegisterRepository();
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private final UserRegisterFacade facade = new UserRegisterFacade(new UserRegisterService(userRepository, passwordEncoder));

    @Test
    public void should_register_new_user_in_database(){
        //given
        String testPassword = passwordEncoder.encode("TestPassword");
        RegisterUserRequestDto requestDto = RegisterUserRequestDto.builder()
                .email("test@test.com")
                .name("Test")
                .surname("Test")
                .password(testPassword)
                .nickname("testUser")
                .build();
        //when
        RegisterUserResponseDto registerUserResponseDto = facade.registerNewUser(requestDto);
        //then
        assertThat(registerUserResponseDto.message()).isEqualTo("User with email: test@test.com created.");
    }

    @Test
    public void should_throw_user_already_exists_exception_when_user_already_in_database(){
        //given
        String testPassword = passwordEncoder.encode("TestPassword");
        RegisterUserRequestDto requestDtoOne = RegisterUserRequestDto.builder()
                .email("test@test.com")
                .name("Test")
                .surname("Test")
                .password(testPassword)
                .nickname("testUser")
                .build();
        facade.registerNewUser(requestDtoOne);
        RegisterUserRequestDto requestDtoTwo = RegisterUserRequestDto.builder()
                .email("test@test.com")
                .name("Test2")
                .surname("Test2")
                .password(testPassword)
                .nickname("testUser")
                .build();
        //when
        Throwable throwable = catchThrowable(() -> facade.registerNewUser(requestDtoTwo));
        //then
        assertThat(throwable).isInstanceOf(UserAlreadyExistException.class);
        assertThat(throwable.getMessage()).contains("User: test@test.com already exists.");
    }


}