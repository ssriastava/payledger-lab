package com.example.banking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ledger", indexes = {
    @Index(name = "idx_ledger_account_id", columnList = "account_id"),
    @Index(name = "idx_ledger_timestamp", columnList = "timestamp"),
    @Index(name = "idx_ledger_transaction_id", columnList = "transaction_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ledger {

  @Id
  @GeneratedValue
  private UUID id;

  @Column(nullable = false, precision = 19, scale = 2)
  private BigDecimal amount;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 10)
  private LedgerEntryType type;

  @Column(nullable = false)
  private Instant timestamp;

  /**
   * Transaction ID from the request (set by TransactionIdFilter). Groups debit & credit entries for a single transfer.
   */
  @Column(name = "transaction_id", nullable = false)
  private UUID transactionId;

  /**
   * Convenience field for audit/debug; not a foreign key.
   */
  @Column(name = "counterparty_account_number", length = 12)
  private String counterpartyAccountNumber;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "account_id", nullable = false)
  private Account account;
}
