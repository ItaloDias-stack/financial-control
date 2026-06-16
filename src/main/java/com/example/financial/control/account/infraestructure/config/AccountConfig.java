package com.example.financial.control.account.infraestructure.config;

import com.example.financial.control.account.application.usecase.*;
import com.example.financial.control.account.domain.repository.AccountRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfig {

    @Bean
    CreateAccountUseCase createAccountUseCase(AccountRepository accountRepository){
        return new CreateAccountUseCase(accountRepository);
    }

    @Bean
    FindAllUserAccountsUseCase findAllUserAccountsUseCase(AccountRepository accountRepository){
        return new FindAllUserAccountsUseCase(accountRepository);
    }

    @Bean
    FindAccountByIdUseCase findAccountByIdUseCase(AccountRepository accountRepository){
        return new FindAccountByIdUseCase(accountRepository);
    }

    @Bean
    UpdateAccountBalanceUseCase updateAccountBalanceUseCase(AccountRepository accountRepository){
        return new UpdateAccountBalanceUseCase(accountRepository);
    }

    @Bean
    UpdateAccountUseCase updateAccountUseCase(AccountRepository accountRepository){
        return new UpdateAccountUseCase(accountRepository);
    }
}
