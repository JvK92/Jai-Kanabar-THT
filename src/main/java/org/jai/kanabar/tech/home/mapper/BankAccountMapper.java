package org.jai.kanabar.tech.home.mapper;

import org.jai.kanabar.tech.home.model.dto.BankAccountResponse;
import org.jai.kanabar.tech.home.model.dto.CreateBankAccountRequest;
import org.jai.kanabar.tech.home.model.entity.BankAccountEntity;
import org.jai.kanabar.tech.home.model.entity.UserEntity;
import org.jai.kanabar.tech.home.model.enums.Currency;
import org.jai.kanabar.tech.home.model.enums.SortCode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class BankAccountMapper {

    public BankAccountResponse toResponse(BankAccountEntity entity) {
        if (entity == null) return null;

        return BankAccountResponse.builder()
                .accountNumber(entity.getAccountNumber())
                .sortCode(entity.getSortCode())
                .name(entity.getName())
                .accountType(entity.getAccountType())
                .balance(entity.getBalance())
                .currency(entity.getCurrency())
                .createdTimestamp(entity.getCreatedTimestamp())
                .updatedTimestamp(entity.getUpdatedTimestamp())
                .build();
    }

    public BankAccountEntity toEntity(CreateBankAccountRequest request, UserEntity user) {
        // Generate a random 8 digit account number (simplified logic)
        String accountNumber = "01" + UUID.randomUUID().toString().replaceAll("\\D", "").substring(0, 6);

        return BankAccountEntity.builder()
                .accountNumber(accountNumber)
                .name(request.getName())
                .accountType(request.getAccountType())
                .sortCode(SortCode._10_10_10) // Default Sort Code, assuming Enum exists
                .currency(Currency.GBP) // Default currency
                .balance(BigDecimal.ZERO) // Start with 0
                .user(user) // Link to the user
                .build();
    }
}