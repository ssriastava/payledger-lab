package com.example.banking.context;

import com.example.banking.filter.TransactionIdFilter;
import org.slf4j.MDC;

import java.util.Optional;
import java.util.UUID;

/**
 * Utility to access the current request's transaction ID, set by {@link TransactionIdFilter}.
 * Transaction ID is available for all REST calls and can be used to correlate ledger entries (e.g. in /transfer).
 */
public final class TransactionIdContext {

  private TransactionIdContext() {}

  /**
   * Returns the current transaction ID from MDC, or empty if not in a request context.
   */
  public static Optional<UUID> getTransactionId() {
    String id = MDC.get(TransactionIdFilter.MDC_KEY);
    if (id == null || id.isBlank()) {
      return Optional.empty();
    }
    try {
      return Optional.of(UUID.fromString(id));
    } catch (IllegalArgumentException e) {
      return Optional.empty();
    }
  }

  /**
   * Returns the current transaction ID or throws if not present. Use in /transfer flow where it must exist.
   */
  public static UUID getTransactionIdOrThrow() {
    return getTransactionId()
        .orElseThrow(() -> new IllegalStateException("Transaction ID not found in MDC - ensure request went through TransactionIdFilter"));
  }
}
