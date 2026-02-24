package com.example.banking.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TransferRequest(
    @NotBlank(message = "fromAccountNumber is required")
    @Pattern(regexp = "^[0-9]{12}$", message = "fromAccountNumber must be 12 digits")
    String fromAccountNumber,

    @NotBlank(message = "toAccountNumber is required")
    @Pattern(regexp = "^[0-9]{12}$", message = "toAccountNumber must be 12 digits")
    String toAccountNumber,

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.01", message = "amount must be >= 0.01")
    @Digits(integer = 17, fraction = 2, message = "amount must have up to 2 decimal places")
    BigDecimal amount
) {}
