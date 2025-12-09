package org.jai.kanabar.tech.home.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jai.kanabar.tech.home.exception.ResourceNotFoundException;
import org.jai.kanabar.tech.home.mapper.TransactionMapper;
import org.jai.kanabar.tech.home.model.dto.CreateTransactionRequest;
import org.jai.kanabar.tech.home.model.dto.ListTransactionsResponse;
import org.jai.kanabar.tech.home.model.dto.TransactionResponse;
import org.jai.kanabar.tech.home.model.entity.BankAccountEntity;
import org.jai.kanabar.tech.home.model.entity.TransactionEntity;
import org.jai.kanabar.tech.home.model.enums.TransactionType;
import org.jai.kanabar.tech.home.repository.BankAccountRepository;
import org.jai.kanabar.tech.home.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final BankAccountRepository accountRepository;
    private final TransactionMapper mapper;

    @Transactional
    public TransactionResponse createTransaction(CreateTransactionRequest request) {
        // 1. Fetch the account. Note: Using a hardcoded account finder for now or passed via controller?
        // Since your DTO doesn't have accountNumber, we assume it's passed in via URL path in Controller
        throw new UnsupportedOperationException("Controller must pass accountNumber to service!");
    }

    // Overloaded method to be called by Controller
    @Transactional
    public TransactionResponse createTransaction(String accountNumber, CreateTransactionRequest request) {
        BankAccountEntity account = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));

        // 2. Business Logic: Update Balance
        if (request.getType() == TransactionType.DEPOSIT) {
            account.setBalance(account.getBalance().add(request.getAmount()));
        } else if (request.getType() == TransactionType.WITHDRAWAL) {
            if (account.getBalance().compareTo(request.getAmount()) < 0) {
                throw new IllegalArgumentException("Insufficient funds");
            }
            account.setBalance(account.getBalance().subtract(request.getAmount()));
        }

        // 3. Save Transaction
        String txnId = "tan-" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        TransactionEntity txnEntity = mapper.toEntity(request, account, txnId);

        transactionRepository.save(txnEntity);
        accountRepository.save(account); // Save the new balance!

        return mapper.toResponse(txnEntity);
    }

    public ListTransactionsResponse getAllTransactions() {
        // Warning: This fetches ALL transactions in DB. Usually you want by Account.
        List<TransactionResponse> list = transactionRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
        return ListTransactionsResponse.builder().transactions(list).build();
    }

    public ListTransactionsResponse getTransactionsByAccount(String accountNumber) {
        if (!accountRepository.existsByAccountNumber(accountNumber)) {
            throw new ResourceNotFoundException("Account not found");
        }

        List<TransactionResponse> list = transactionRepository.findByAccount_AccountNumber(accountNumber).stream()
                .map(mapper::toResponse)
                .toList();
        return ListTransactionsResponse.builder().transactions(list).build();
    }

    public TransactionResponse getTransaction(String id) {
        TransactionEntity entity = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found: " + id));
        return mapper.toResponse(entity);
    }
}