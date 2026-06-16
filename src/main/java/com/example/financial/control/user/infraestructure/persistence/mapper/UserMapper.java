package com.example.financial.control.user.infraestructure.persistence.mapper;

import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.infraestructure.persistence.model.UserModel;

import java.util.UUID;

public  class UserMapper {
    public static UserModel toModel(UserEntity user){
        UserModel userModel = new UserModel();
        userModel.setId(UUID.fromString(user.getId()));
        userModel.setEmail(user.getEmail());
        userModel.setPassword(user.getPassword());
        userModel.setName(user.getName());
        return userModel;
    }

    public static UserEntity toDomain(UserModel user){
        UserEntity domain = new UserEntity();
        domain.setEmail(user.getEmail());
        domain.setId(user.getId().toString());
        domain.setName(user.getName());
        domain.setPassword(user.getPassword());
        return domain;
    }
}
