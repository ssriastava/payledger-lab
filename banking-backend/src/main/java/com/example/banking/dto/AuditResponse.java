package com.example.banking.dto;

import java.time.Instant;
import java.util.UUID;

public record AuditResponse(
    UUID id,
    Instant timestamp,
    String log,
    UUID accountId
) {}
