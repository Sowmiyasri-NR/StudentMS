package com.example.spring3.controller;

import com.example.spring3.model.TransactionLedger;
import com.example.spring3.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
@CrossOrigin(origins = "http://localhost:5173") // Allow requests from React frontend
public class PaymentController {

    private final PaymentService paymentService;

    // Constructor-based dependency injection
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // 🔹 POST endpoint to process payment
    @PostMapping("/pay")
    public TransactionLedger pay(@RequestBody PaymentRequest request) {
        return paymentService.processPayment(
                request.getWalletId(),
                request.getMerchantId(),
                request.getAmount(),
                request.getCurrency()
        );
    }

    // 🔹 Request body class
    public static class PaymentRequest {
        private Long walletId;
        private Long merchantId;
        private Double amount;
        private String currency;

        public PaymentRequest() {}

        public Long getWalletId() {
            return walletId;
        }

        public void setWalletId(Long walletId) {
            this.walletId = walletId;
        }

        public Long getMerchantId() {
            return merchantId;
        }

        public void setMerchantId(Long merchantId) {
            this.merchantId = merchantId;
        }

        public Double getAmount() {
            return amount;
        }

        public void setAmount(Double amount) {
            this.amount = amount;
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }
    }
}