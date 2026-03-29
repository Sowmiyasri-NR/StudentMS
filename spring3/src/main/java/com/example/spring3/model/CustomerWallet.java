package com.example.spring3.model;

import jakarta.persistence.*;

@Entity
public class CustomerWallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private Double balance;
    private String currency;

    public CustomerWallet() {}

    public CustomerWallet(Long id, String customerName, Double balance, String currency) {
        this.id = id;
        this.customerName = customerName;
        this.balance = balance;
        this.currency = currency;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}