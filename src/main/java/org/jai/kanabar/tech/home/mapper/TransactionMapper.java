package org.jai.kanabar.tech.home.mapper;

import org.jai.kanabar.tech.home.model.dto.CreateTransactionRequest;
import org.jai.kanabar.tech.home.model.dto.TransactionResponse;
import org.jai.kanabar.tech.home.model.entity.BankAccountEntity;
import org.jai.kanabar.tech.home.model.entity.TransactionEntity;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionResponse toResponse(TransactionEntity entity) {
        if (entity == null) return null;

        return TransactionResponse.builder()
                .id(entity.getId())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .type(entity.getType())
                .reference(entity.getReference())
                .userId(entity.getAccount().getUser().getId()) // Traverse up to get User ID
                .createdTimestamp(entity.getCreatedTimestamp())
                .build();
    }

    public TransactionEntity toEntity(CreateTransactionRequest request, BankAccountEntity account, String transactionId) {
        return TransactionEntity.builder()
                .id(transactionId)
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type(request.getType())
                .reference(request.getReference())
                .account(account)
                .build();
    }
}