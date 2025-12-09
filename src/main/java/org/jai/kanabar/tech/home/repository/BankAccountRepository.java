package org.jai.kanabar.tech.home.repository;

import org.jai.kanabar.tech.home.model.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccountEntity, String> {

    List<BankAccountEntity> findByUser_Id(String userId);

    boolean existsByAccountNumber(String accountNumber);
}