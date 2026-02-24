package com.example.banking.service;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class AccountNumberGenerator {

  private static final SecureRandom RANDOM = new SecureRandom();

  /**
   * Generates a 12-digit numeric account number (as a String).
   * Note: This does not check uniqueness; caller must verify.
   */
  public String generate12Digit() {
    // first digit: 1-9 to ensure 12-digit number without leading zeros
    int first = 1 + RANDOM.nextInt(9);
    StringBuilder sb = new StringBuilder(12);
    sb.append(first);
    for (int i = 1; i < 12; i++) {
      sb.append(RANDOM.nextInt(10));
    }
    return sb.toString();
  }
}
