package com.example.financial.control.user.infraestructure.persistence.adapter;

import com.example.financial.control.core.exception.CustomException;
import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.domain.repository.UserRepository;
import com.example.financial.control.user.infraestructure.persistence.mapper.UserMapper;
import com.example.financial.control.user.infraestructure.persistence.model.UserModel;
import com.example.financial.control.user.infraestructure.persistence.repository.UserJpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository jpaRepository;

    public UserRepositoryImpl(UserJpaRepository jpaRepository){
        this.jpaRepository =jpaRepository;
    }

    @Override
    public UserEntity save(UserEntity userEntity) {
        UserModel model = UserMapper.toModel(userEntity);
        jpaRepository.save(model);
        return UserMapper.toDomain(model);
    }

    @Override
    public UserEntity findByEmail(String email) {
       return UserMapper.toDomain(jpaRepository.findByEmail(email).orElseThrow(() -> new CustomException("Usuário não encontrado", HttpStatus.NOT_FOUND)));
    }

    @Override
    public UserEntity findById(UUID id) {
        return UserMapper.toDomain(jpaRepository.findById(id).orElseThrow(() -> new CustomException("Usuário não encontrado", HttpStatus.NOT_FOUND)));
    }
}
