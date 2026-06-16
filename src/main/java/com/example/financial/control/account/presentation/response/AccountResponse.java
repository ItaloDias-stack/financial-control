package com.example.financial.control.account.presentation.response;

import com.example.financial.control.account.domain.entity.AccountEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
public class AccountResponse {

    private String id;
    private String userId;
    private String name;
    private String type;
    private double balance;
    private Instant createdAt;
    private Instant updatedAt;

    public static AccountResponse fromDomain(AccountEntity account){
        return new AccountResponse(
                account.getId(),
                account.getUserId(),
                account.getName(),
                account.getType().getDescription(),
                account.getBalance(),
                account.getCreatedAt(),
                account.getUpdatedAt()
        );
    }
}
