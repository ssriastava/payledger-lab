package com.example.banking.dto;

import java.time.Instant;
import java.util.UUID;

public record TransferResponse(
    UUID transactionId,
    UUID debitEntryId,
    UUID creditEntryId,
    Instant timestamp
) {}
