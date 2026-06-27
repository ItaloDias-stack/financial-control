package com.example.financial.control.account.application.usecase;

import com.example.financial.control.account.application.dto.UpdateAccountRequest;
import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.domain.enums.AccountType;
import com.example.financial.control.account.domain.repository.AccountRepository;

import java.util.UUID;

public class UpdateAccountUseCase {

    private final AccountRepository accountRepository;

    public UpdateAccountUseCase(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public AccountEntity execute(UUID uuid, UpdateAccountRequest updatedAccount){
        final AccountEntity account = accountRepository.findById(uuid);
       if(updatedAccount.balance() != null) {
           account.setBalance(updatedAccount.balance());
       }
        account.setType(AccountType.valueOf(updatedAccount.type()));
        account.setName(updatedAccount.name());
        accountRepository.save(account);
        return account;
    }
}
