package com.example.spring3.repository;

import com.example.spring3.model.TransactionLedger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionLedgerRepository extends JpaRepository<TransactionLedger, Long> {
}
