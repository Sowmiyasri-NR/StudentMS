package com.example.spring3.service;

import com.example.spring3.model.CustomerWallet;
import com.example.spring3.model.MerchantAccount;
import com.example.spring3.model.TransactionLedger;
import com.example.spring3.repository.CustomerWalletRepository;
import com.example.spring3.repository.MerchantAccountRepository;
import com.example.spring3.repository.TransactionLedgerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private final CustomerWalletRepository walletRepo;
    private final MerchantAccountRepository merchantRepo;
    private final TransactionLedgerRepository ledgerRepo;

    private final double WALLET_FEE_PERCENT = 1.0; // 1% fee

    // Constructor injection (no Lombok)
    public PaymentService(CustomerWalletRepository walletRepo,
                          MerchantAccountRepository merchantRepo,
                          TransactionLedgerRepository ledgerRepo) {
        this.walletRepo = walletRepo;
        this.merchantRepo = merchantRepo;
        this.ledgerRepo = ledgerRepo;
    }

    @Transactional
    public TransactionLedger processPayment(Long walletId, Long merchantId, Double amount, String currency) {
        CustomerWallet wallet = walletRepo.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        MerchantAccount merchant = merchantRepo.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        TransactionLedger ledger = new TransactionLedger();
        ledger.setCustomerName(wallet.getCustomerName());
        ledger.setMerchantName(merchant.getMerchantName());
        ledger.setAmount(amount);
        ledger.setCurrency(currency);
        ledger.setTimestamp(LocalDateTime.now());

        // ✅ Validations
        if (!wallet.getCurrency().equals(currency)) {
            ledger.setStatus("FAILED");
            ledgerRepo.save(ledger);
            throw new RuntimeException("Invalid currency");
        }

        if (wallet.getBalance() < amount) {
            ledger.setStatus("FAILED");
            ledgerRepo.save(ledger);
            throw new RuntimeException("Insufficient balance");
        }

        // 🔥 Process payment
        double fee = (amount * WALLET_FEE_PERCENT) / 100;
        double netAmount = amount - fee;

        wallet.setBalance(wallet.getBalance() - amount);
        merchant.setBalance(merchant.getBalance() + netAmount);

        walletRepo.save(wallet);
        merchantRepo.save(merchant);

        ledger.setFee(fee);
        ledger.setStatus("SUCCESS");
        ledgerRepo.save(ledger);

        System.out.println("Payment successful. Notification sent to merchant: " + merchant.getMerchantName());

        return ledger;
    }
}