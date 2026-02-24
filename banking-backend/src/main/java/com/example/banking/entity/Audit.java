package com.example.banking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "audits", indexes = {
    @Index(name = "idx_audits_account_id", columnList = "account_id"),
    @Index(name = "idx_audits_timestamp", columnList = "timestamp")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Audit {

  @Id
  @GeneratedValue
  private UUID id;

  @Column(nullable = false)
  private Instant timestamp;

  @Column(nullable = false, length = 2000)
  private String log;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "account_id", nullable = false)
  private Account account;
}
