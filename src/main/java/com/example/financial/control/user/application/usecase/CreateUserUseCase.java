package com.example.financial.control.user.application.usecase;

import com.example.financial.control.core.config.SecurityConfig;
import com.example.financial.control.core.exception.CustomException;
import com.example.financial.control.user.application.dto.CreateUserRequest;
import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.domain.repository.UserRepository;
import org.springframework.http.HttpStatus;

public class CreateUserUseCase {
    private final UserRepository userRepository;
    private final SecurityConfig securityConfig;
    public CreateUserUseCase(UserRepository userRepository,SecurityConfig securityConfig){
        this.userRepository=userRepository;
        this.securityConfig=securityConfig;
    }

    public UserEntity execute(CreateUserRequest dto){
        UserEntity user = new UserEntity();
        user.setEmail(dto.email());
        if(validatePassword(dto.password())){
            user.setPassword(securityConfig.passwordEncoder().encode(dto.password()));
        }
        user.setName(dto.name());
        return userRepository.save(user);
    }

    private Boolean validatePassword(String password){
        if(password.length()<8){
            throw new CustomException("A senha deve ter no mínimo 8 caracteres", HttpStatus.BAD_REQUEST);
        }
        return true;
    }
}
