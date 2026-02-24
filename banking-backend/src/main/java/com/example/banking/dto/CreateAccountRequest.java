package com.example.banking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateAccountRequest(
    @NotBlank(message = "name is required")
    String name,

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    String email,

    @NotBlank(message = "phone is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "phone must be 10-15 digits")
    String phone
) {}
