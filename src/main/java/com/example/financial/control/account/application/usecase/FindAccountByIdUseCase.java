package com.example.financial.control.account.application.usecase;

import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.domain.repository.AccountRepository;

import java.util.UUID;

public class FindAccountByIdUseCase {
    private final AccountRepository accountRepository;

    public FindAccountByIdUseCase(AccountRepository accountRepository){
        this.accountRepository=accountRepository;
    }

    public AccountEntity execute(UUID id){
        return accountRepository.findById(id);
    }
}
