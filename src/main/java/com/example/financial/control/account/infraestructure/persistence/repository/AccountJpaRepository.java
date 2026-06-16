package com.example.financial.control.account.infraestructure.persistence.repository;

import com.example.financial.control.account.infraestructure.persistence.model.AccountModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AccountJpaRepository extends JpaRepository<AccountModel, UUID> {

    List<AccountModel> findByUserId(UUID userId);
}
