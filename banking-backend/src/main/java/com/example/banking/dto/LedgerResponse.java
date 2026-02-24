package com.example.banking.dto;

import com.example.banking.entity.LedgerEntryType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record LedgerResponse(
    UUID id,
    BigDecimal amount,
    LedgerEntryType type,
    Instant timestamp,
    UUID transactionId,
    String counterpartyAccountNumber,
    UUID accountId
) {}
