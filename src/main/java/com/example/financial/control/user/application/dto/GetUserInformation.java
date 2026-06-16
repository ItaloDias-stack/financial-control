package com.example.financial.control.user.application.dto;

import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.domain.repository.UserRepository;

import java.util.UUID;

public class GetUserInformation {
    private final UserRepository userRepository;

    public GetUserInformation(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserEntity execute(UUID id){
        return userRepository.findById(id);
    }
}
