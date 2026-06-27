package com.example.financial.control.account.infraestructure.persistence.adapter;

import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.domain.repository.AccountRepository;
import com.example.financial.control.account.infraestructure.persistence.mapper.AccountMapper;
import com.example.financial.control.account.infraestructure.persistence.model.AccountModel;
import com.example.financial.control.account.infraestructure.persistence.repository.AccountJpaRepository;

import com.example.financial.control.core.exception.CustomException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class AccountRepositoryImpl implements AccountRepository {
    private final AccountJpaRepository accountJpaRepository;

    public AccountRepositoryImpl(AccountJpaRepository accountRepository){
        this.accountJpaRepository = accountRepository;
    }


    @Override
    public List<AccountEntity> findByUserId(UUID userId) {
        List<AccountModel> accounts = accountJpaRepository.findByUserId(userId);
        return accounts.stream().map(AccountMapper::toDomain).toList();
    }

    @Override
    public AccountEntity findById(UUID id) {
        return AccountMapper.toDomain(accountJpaRepository.findById(id).orElseThrow(()->new CustomException("Conta não encontrada", HttpStatus.NOT_FOUND)));
    }

    @Override
    public AccountEntity save(AccountEntity accountEntity) {
        final AccountModel model = AccountMapper.toModel(accountEntity);
        accountJpaRepository.save(model);
        return AccountMapper.toDomain(model);
    }
}
