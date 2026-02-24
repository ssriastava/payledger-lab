package com.example.banking.service;

import com.example.banking.context.TransactionIdContext;
import com.example.banking.dto.TransferRequest;
import com.example.banking.dto.TransferResponse;
import com.example.banking.entity.*;
import com.example.banking.exception.BadRequestException;
import com.example.banking.repository.AuditRepository;
import com.example.banking.repository.LedgerRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferService {

  private static final Logger LOGGER = LoggerFactory.getLogger(TransferService.class);

  private final AccountService accountService;
  private final LedgerRepository ledgerRepository;
  private final AuditRepository auditRepository;
  private final AlwaysThrowException alwaysThrowException;

  @Transactional
  public TransferResponse transfer(TransferRequest req) {
    if (req.fromAccountNumber().equals(req.toAccountNumber())) {
      throw new BadRequestException("fromAccountNumber and toAccountNumber cannot be the same");
    }

    Account from = accountService.getEntityByAccountNumberOrThrow(req.fromAccountNumber());
    Account to = accountService.getEntityByAccountNumberOrThrow(req.toAccountNumber());

    UUID transactionId = TransactionIdContext.getTransactionIdOrThrow();
    Instant now = Instant.now();

    Ledger debit = ledgerRepository.save(Ledger.builder()
        .account(from)
        .amount(req.amount())
        .type(LedgerEntryType.DEBIT)
        .timestamp(now)
        .transactionId(transactionId)
        .counterpartyAccountNumber(to.getAccountNumber())
        .build());

    try {
      alwaysThrowException.throwException(0.05f);
    } catch (RuntimeException ex) {
      LOGGER.error("Exception during transfer after debit. transactionId={}, fromAccount={}, toAccount={}, amount={}",
          transactionId, from.getAccountNumber(), to.getAccountNumber(), req.amount(), ex);
      throw ex;
    }

    Ledger credit = ledgerRepository.save(Ledger.builder()
        .account(to)
        .amount(req.amount())
        .type(LedgerEntryType.CREDIT)
        .timestamp(now)
        .transactionId(transactionId)
        .counterpartyAccountNumber(from.getAccountNumber())
        .build());

    auditRepository.save(Audit.builder()
        .account(from)
        .timestamp(now)
        .log("TRANSFER_DEBIT: to=" + to.getAccountNumber() + ", amount=" + req.amount() + ", transactionId=" + transactionId)
        .build());

    auditRepository.save(Audit.builder()
        .account(to)
        .timestamp(now)
        .log("TRANSFER_CREDIT: from=" + from.getAccountNumber() + ", amount=" + req.amount() + ", transactionId=" + transactionId)
        .build());

    return new TransferResponse(transactionId, debit.getId(), credit.getId(), now);
  }
}
