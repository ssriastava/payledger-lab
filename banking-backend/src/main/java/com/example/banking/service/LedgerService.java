package com.example.banking.service;

import com.example.banking.entity.Ledger;
import com.example.banking.exception.NotFoundException;
import com.example.banking.repository.LedgerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LedgerService {

  private final LedgerRepository ledgerRepository;


  public List<Ledger> recentLedger(UUID accountId, int limit) {
    return ledgerRepository.findByAccount_IdOrderByTimestampDesc(accountId, PageRequest.of(0, Math.min(limit, 200)));
  }

  public List<Ledger> byTransactionId(UUID transactionId) {
    List<Ledger> entries = ledgerRepository.findByTransactionId(transactionId);
    if (entries == null || entries.isEmpty()) {
      throw new NotFoundException("No ledger entries found for transactionId: " + transactionId);
    }
    return entries;
  }

  private Ledger createSingleLedgerEntry(Ledger ledger) {
    return ledgerRepository.save(ledger);
  }
}
