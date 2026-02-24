package com.example.banking.controller;

import com.example.banking.dto.*;
import com.example.banking.entity.Audit;
import com.example.banking.entity.Ledger;
import com.example.banking.service.AccountService;
import com.example.banking.service.LedgerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

  private final AccountService accountService;
  private final LedgerService ledgerService;

  @PostMapping("/addAccount")
  public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest request) {
    return accountService.createAccount(request);
  }

  @GetMapping("/{accountNumber}")
  public AccountResponse getAccount(@PathVariable String accountNumber) {
    return accountService.getByAccountNumber(accountNumber);
  }

  @GetMapping("/{accountNumber}/audits")
  public List<AuditResponse> recentAudits(@PathVariable String accountNumber,
                                         @RequestParam(defaultValue = "50") int limit) {
    var account = accountService.getEntityByAccountNumberOrThrow(accountNumber);
    List<Audit> audits = accountService.recentAudits(account.getId(), limit);
    return audits.stream()
        .map(a -> new AuditResponse(a.getId(), a.getTimestamp(), a.getLog(), account.getId()))
        .toList();
  }

  @GetMapping("/{accountNumber}/ledger")
  public List<LedgerResponse> recentLedger(@PathVariable String accountNumber,
                                          @RequestParam(defaultValue = "50") int limit) {
    var account = accountService.getEntityByAccountNumberOrThrow(accountNumber);
    List<Ledger> entries = ledgerService.recentLedger(account.getId(), limit);
    return entries.stream()
        .map(e -> new LedgerResponse(
            e.getId(),
            e.getAmount(),
            e.getType(),
            e.getTimestamp(),
            e.getTransactionId(),
            e.getCounterpartyAccountNumber(),
            account.getId()))
        .toList();
  }
}
