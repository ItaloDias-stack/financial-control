package com.example.financial.control.account.application.usecase;

import com.example.financial.control.account.application.dto.CreateAccountRequest;
import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.domain.enums.AccountType;
import com.example.financial.control.account.domain.repository.AccountRepository;

public class CreateAccountUseCase {
    private final AccountRepository accountRepository;

    public CreateAccountUseCase(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public AccountEntity execute(String userId, CreateAccountRequest dto){
        AccountEntity entity = new AccountEntity();
        entity.setUserId(userId);
        entity.setName(dto.name());
        entity.setType(AccountType.valueOf(dto.type()));
        entity.setBalance(dto.balance());
        return accountRepository.save(entity);
    }
}
