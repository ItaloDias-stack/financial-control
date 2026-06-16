package com.example.financial.control.account.application.usecase;

import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.domain.repository.AccountRepository;

import java.util.UUID;

public class UpdateAccountBalanceUseCase {

    private final AccountRepository accountRepository;

    public UpdateAccountBalanceUseCase(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }
    public AccountEntity execute(UUID accountId, double balance){
        final AccountEntity entity = accountRepository.findById(accountId);
        entity.setBalance(balance);
        accountRepository.save(entity);
        return entity;
    }
}
