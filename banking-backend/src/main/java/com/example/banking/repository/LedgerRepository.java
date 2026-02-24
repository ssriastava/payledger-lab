package com.example.banking.repository;

import com.example.banking.entity.Ledger;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LedgerRepository extends JpaRepository<Ledger, UUID> {
  List<Ledger> findByAccount_IdOrderByTimestampDesc(UUID accountId, Pageable pageable);
  List<Ledger> findByTransactionId(UUID transactionId);


}
