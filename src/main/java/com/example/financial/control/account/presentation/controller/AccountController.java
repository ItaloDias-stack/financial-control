package com.example.financial.control.account.presentation.controller;

import com.example.financial.control.account.application.dto.CreateAccountRequest;
import com.example.financial.control.account.application.dto.UpdateAccountRequest;
import com.example.financial.control.account.application.dto.UpdateBalanceRequest;
import com.example.financial.control.account.application.usecase.*;
import com.example.financial.control.account.domain.entity.AccountEntity;
import com.example.financial.control.account.presentation.response.AccountResponse;
import com.example.financial.control.core.service.JwtFilter;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
public class AccountController {
    private static final Logger log = LoggerFactory.getLogger(JwtFilter.class);
    private final CreateAccountUseCase createAccountUseCase;
    private final FindAccountByIdUseCase findAccountByIdUseCase;
    private final FindAllUserAccountsUseCase findAllUserAccountsUseCase;
    private final UpdateAccountBalanceUseCase updateAccountBalanceUseCase;
    private final UpdateAccountUseCase updateAccountUseCase;

    @PostMapping("/create")
    public ResponseEntity<Void> createAccount(@RequestBody CreateAccountRequest createAccountRequest) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        assert auth != null;
        String userId = auth.getName();
        final AccountEntity  account = createAccountUseCase.execute(userId, createAccountRequest);
        log.warn("Account created {}", account);
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @GetMapping("/find/user-id/{id}")
    public ResponseEntity<List<AccountResponse>> getAccountsByUserId(@PathVariable UUID id) {
        List<AccountEntity> accounts = findAllUserAccountsUseCase.execute(id);
        List<AccountResponse> accountsResponse = accounts.stream().map(AccountResponse::fromDomain).toList();

        return ResponseEntity.ok().body(accountsResponse);
    }

    @PatchMapping("/{id}/update-balance")
    public ResponseEntity<Void> updateBalance(@PathVariable UUID id, @RequestBody UpdateBalanceRequest dto) {
        updateAccountBalanceUseCase.execute(id, dto.balance());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<Void> updateAccount(@PathVariable UUID id, @RequestBody UpdateAccountRequest dto) {
        updateAccountUseCase.execute(id, dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> findById(@PathVariable UUID id) {
        final AccountEntity account = findAccountByIdUseCase.execute(id);
        return ResponseEntity.ok().body(AccountResponse.fromDomain(account));
    }
}
