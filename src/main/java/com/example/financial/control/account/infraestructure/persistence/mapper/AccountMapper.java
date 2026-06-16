package com.example.financial.control.account.infraestructure.persistence.mapper;

import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.infraestructure.persistence.model.AccountModel;

import java.util.UUID;

public class AccountMapper {

    public static AccountEntity toDomain(AccountModel model) {
        final AccountEntity entity = new AccountEntity();
        entity.setId(model.getId().toString());
        entity.setName(model.getName());
        entity.setBalance(model.getBalance());
        entity.setType(model.getType());
        entity.setCreatedAt(model.getCreatedAt());
        entity.setUpdatedAt(model.getUpdatedAt());
        entity.setUserId(model.getUserId().toString());
        return entity;
    }

    public static AccountModel toModel(AccountEntity entity) {
        final AccountModel model = new AccountModel();
        if (entity.getId() != null) {
            model.setId(UUID.fromString(entity.getId()));
        }
        model.setName(entity.getName());
        model.setBalance(entity.getBalance());
        model.setType(entity.getType());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        model.setUserId(UUID.fromString(entity.getUserId()));
        return model;
    }
}
