package com.example.financial.control.user.application.usecase;

import com.example.financial.control.core.exception.CustomException;
import com.example.financial.control.core.service.JwtService;
import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.domain.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;

@AllArgsConstructor
public class LoginUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String execute (String email,String password){
        UserEntity user = userRepository.findByEmail(email);
        boolean validPassword = passwordEncoder.matches(password,user.getPassword());
        if (!validPassword) {
            throw new CustomException("Senha inválida", HttpStatus.FORBIDDEN);
        }
        return jwtService.generateToken(user.getId());
    }
}
