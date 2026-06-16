package com.example.financial.control.account.domain.enums;

public enum AccountType {
    CHECKING("Conta corrente"),
    SAVINGS("Poupança"),
    CASH("Dinheiro"),
    CREDIT_CARD("Cartão de crédito");

    private final String description;

    AccountType(String description){
        this.description = description;
    }
    public String getDescription(){return description;};
}
