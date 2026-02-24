package com.example.banking.service;

import com.example.banking.dto.AccountResponse;
import com.example.banking.dto.CreateAccountRequest;
import com.example.banking.entity.Account;
import com.example.banking.entity.Audit;
import com.example.banking.exception.BadRequestException;
import com.example.banking.exception.NotFoundException;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.AuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

  private final AccountRepository accountRepository;
  private final AuditRepository auditRepository;
  private final AccountNumberGenerator accountNumberGenerator;

  @Transactional
  public AccountResponse createAccount(CreateAccountRequest req) {
    if (accountRepository.existsByEmail(req.email())) {
      throw new BadRequestException("Email already exists");
    }

    String accountNumber = generateUniqueAccountNumber();

    Account saved = accountRepository.save(Account.builder()
        .name(req.name())
        .email(req.email())
        .phone(req.phone())
        .accountNumber(accountNumber)
        .build());

    auditRepository.save(Audit.builder()
        .account(saved)
        .timestamp(Instant.now())
        .log("ACCOUNT_CREATED: accountNumber=" + saved.getAccountNumber())
        .build());

    return toResponse(saved);
  }

  public AccountResponse getByAccountNumber(String accountNumber) {
    return accountRepository.findByAccountNumber(accountNumber)
        .map(this::toResponse)
        .orElseThrow(() -> new NotFoundException("Account not found: " + accountNumber));
  }

  public Account getEntityByAccountNumberOrThrow(String accountNumber) {
    return accountRepository.findByAccountNumber(accountNumber)
        .orElseThrow(() -> new NotFoundException("Account not found: " + accountNumber));
  }

  public List<Audit> recentAudits(UUID accountId, int limit) {
    return auditRepository.findByAccount_IdOrderByTimestampDesc(accountId, PageRequest.of(0, Math.min(limit, 200)));
  }

  private String generateUniqueAccountNumber() {
    // very small project: retry loop is enough
    for (int i = 0; i < 20; i++) {
      String candidate = accountNumberGenerator.generate12Digit();
      if (!accountRepository.existsByAccountNumber(candidate)) {
        return candidate;
      }
    }
    throw new IllegalStateException("Unable to generate unique account number");
  }

  private AccountResponse toResponse(Account a) {
    return new AccountResponse(a.getId(), a.getName(), a.getAccountNumber(), a.getEmail(), a.getPhone());
  }
}
