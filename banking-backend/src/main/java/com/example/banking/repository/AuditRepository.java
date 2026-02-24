package com.example.banking.repository;

import com.example.banking.entity.Audit;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AuditRepository extends JpaRepository<Audit, UUID> {
  List<Audit> findByAccount_IdOrderByTimestampDesc(UUID accountId, Pageable pageable);
}
