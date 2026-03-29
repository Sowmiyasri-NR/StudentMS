package com.example.spring3.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TransactionLedger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String merchantName;
    private Double amount;
    private Double fee;
    private String currency;
    private String status; // SUCCESS / FAILED
    private LocalDateTime timestamp;

    // ✅ No-arg constructor (required by JPA)
    public TransactionLedger() {}

    // Optional: All-arg constructor
    public TransactionLedger(String customerName, String merchantName, Double amount,
                             Double fee, String currency, String status, LocalDateTime timestamp) {
        this.customerName = customerName;
        this.merchantName = merchantName;
        this.amount = amount;
        this.fee = fee;
        this.currency = currency;
        this.status = status;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Double getFee() { return fee; }
    public void setFee(Double fee) { this.fee = fee; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}