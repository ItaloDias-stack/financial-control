package com.example.financial.control.account.domain.repository;

import com.example.financial.control.account.domain.entity.AccountEntity;

import java.util.List;
import java.util.UUID;

public interface AccountRepository {
    List<AccountEntity> findByUserId(UUID userId);
    AccountEntity findById(UUID id);
    AccountEntity save(AccountEntity accountEntity);
}
