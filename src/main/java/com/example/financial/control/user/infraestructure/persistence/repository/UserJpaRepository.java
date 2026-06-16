package com.example.financial.control.user.infraestructure.persistence.repository;

import com.example.financial.control.user.infraestructure.persistence.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserModel, UUID> {
    Optional<UserModel> findByEmail(String email);
}
