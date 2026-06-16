package com.example.financial.control.user.application.usecase;

import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.domain.repository.UserRepository;

import java.util.UUID;

public class UpdateUserUseCase {
    private final UserRepository userRepository;

    public UpdateUserUseCase(UserRepository userRepository){
        this.userRepository = userRepository;
    }

   public UserEntity execute(UUID id, UserEntity newUserInformations){
        final UserEntity currentUser = userRepository.findById(id);

        if(!newUserInformations.getName().isBlank())currentUser.setName(newUserInformations.getName());

        if(!newUserInformations.getEmail().isBlank()) currentUser.setEmail(newUserInformations.getEmail());

        userRepository.save(currentUser);
        return currentUser;
   }
}
