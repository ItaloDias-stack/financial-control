package com.example.financial.control.account.application.usecase;

import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.domain.repository.AccountRepository;

import java.util.List;
import java.util.UUID;

public class FindAllUserAccountsUseCase {

    private final AccountRepository accountRepository;

    public FindAllUserAccountsUseCase(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public List<AccountEntity> execute(UUID userId){
        return accountRepository.findByUserId(userId);
    }
}
