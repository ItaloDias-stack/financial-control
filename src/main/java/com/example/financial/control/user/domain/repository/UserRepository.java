package com.example.financial.control.user.domain.repository;
import com.example.financial.control.user.domain.entity.UserEntity;
import java.util.UUID;

public interface UserRepository {
    UserEntity save(UserEntity userEntity);
    UserEntity findByEmail(String email);
    UserEntity findById(UUID id);
}
