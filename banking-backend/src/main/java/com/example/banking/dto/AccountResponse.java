package com.example.banking.dto;

import java.util.UUID;

public record AccountResponse(
    UUID id,
    String name,
    String accountNumber,
    String email,
    String phone
) {}
