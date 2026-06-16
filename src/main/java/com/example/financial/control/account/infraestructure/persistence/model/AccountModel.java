package com.example.financial.control.account.infraestructure.persistence.model;

import com.example.financial.control.account.domain.enums.AccountType;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name="account")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class AccountModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID,generator = "UUID_ACCOUNT")
    @EqualsAndHashCode.Include
    private UUID id;

    @Column(name = "user_id",nullable = false)
    private UUID userId;

    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType type;

    private double balance;

    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @PrePersist
    public void prePersist(){
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate(){
        this.updatedAt = Instant.now();
    }
}
