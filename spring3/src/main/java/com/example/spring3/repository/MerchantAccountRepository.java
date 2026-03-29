package com.example.spring3.repository;

import com.example.spring3.model.MerchantAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantAccountRepository extends JpaRepository<MerchantAccount, Long> {
}
