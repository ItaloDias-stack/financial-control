package com.example.financial.control.user.infraestructure.config;

import com.example.financial.control.core.config.SecurityConfig;
import com.example.financial.control.core.service.JwtService;
import com.example.financial.control.user.application.dto.GetUserInformation;
import com.example.financial.control.user.application.usecase.CreateUserUseCase;
import com.example.financial.control.user.application.usecase.LoginUseCase;
import com.example.financial.control.user.application.usecase.UpdateUserUseCase;
import com.example.financial.control.user.domain.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserConfig {

    @Bean
    public CreateUserUseCase createUserUseCase(UserRepository userRepository, SecurityConfig securityConfig){
        return new CreateUserUseCase(userRepository,securityConfig);
    }

    @Bean
    public LoginUseCase loginUseCase(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        return new LoginUseCase(userRepository,passwordEncoder,jwtService);

    }

    @Bean
    public UpdateUserUseCase updateUserUseCase(UserRepository userRepository){
        return new UpdateUserUseCase(userRepository);
    }

    @Bean
    public GetUserInformation getUserInformation(UserRepository userRepository){
        return new GetUserInformation(userRepository);
    }
}
