package org.jai.kanabar.tech.home.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jai.kanabar.tech.home.exception.ResourceNotFoundException;
import org.jai.kanabar.tech.home.mapper.BankAccountMapper;
import org.jai.kanabar.tech.home.model.dto.BankAccountResponse;
import org.jai.kanabar.tech.home.model.dto.CreateBankAccountRequest;
import org.jai.kanabar.tech.home.model.dto.ListBankAccountsResponse;
import org.jai.kanabar.tech.home.model.dto.UpdateBankAccountRequest;
import org.jai.kanabar.tech.home.model.entity.BankAccountEntity;
import org.jai.kanabar.tech.home.model.entity.UserEntity;
import org.jai.kanabar.tech.home.repository.BankAccountRepository;
import org.jai.kanabar.tech.home.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class BankAccountService {

    private final BankAccountRepository accountRepository;
    private final UserRepository userRepository;
    private final BankAccountMapper mapper;

    @Transactional
    public BankAccountResponse createAccount(String userId, CreateBankAccountRequest request) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found (Create User first!)"));

        BankAccountEntity entity = mapper.toEntity(request, user);
        BankAccountEntity saved = accountRepository.save(entity);

        return mapper.toResponse(saved);
    }

    public BankAccountResponse getAccountForUserId(String requesterId, String accountNumber) {
        BankAccountEntity entity = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));
        return mapper.toResponse(entity);
    }

    public ListBankAccountsResponse getAllAccountsForUserId(String requesterId) {
        List<BankAccountResponse> list = accountRepository.findByUser_Id(requesterId).stream()
                .map(mapper::toResponse)
                .toList();

        return ListBankAccountsResponse.builder().accounts(list).build();
    }

    @Transactional
    public BankAccountResponse updateAccount(String accountNumber, UpdateBankAccountRequest request) {
        BankAccountEntity entity = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));

        if (request.getName() != null) entity.setName(request.getName());
        if (request.getAccountType() != null) entity.setAccountType(request.getAccountType());

        BankAccountEntity updated = accountRepository.save(entity);
        return mapper.toResponse(updated);
    }
}