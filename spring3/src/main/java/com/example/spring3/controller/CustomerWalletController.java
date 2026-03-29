package com.example.spring3.controller;

import com.example.spring3.model.CustomerWallet;
import com.example.spring3.repository.CustomerWalletRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customerWallet")
@CrossOrigin(origins = "http://localhost:5173") // React frontend
public class CustomerWalletController {

    private final CustomerWalletRepository walletRepo;

    public CustomerWalletController(CustomerWalletRepository walletRepo) {
        this.walletRepo = walletRepo;
    }

    // 🔹 GET all wallets
    @GetMapping("/all")
    public ResponseEntity<List<CustomerWallet>> getAllWallets() {
        List<CustomerWallet> wallets = walletRepo.findAll();
        if (wallets.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(wallets, HttpStatus.OK);
    }

    // 🔹 GET wallet by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerWallet> getWalletById(@PathVariable Long id) {
        return walletRepo.findById(id)
                .map(wallet -> new ResponseEntity<>(wallet, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 🔹 POST new wallet
    @PostMapping
    public ResponseEntity<CustomerWallet> addWallet(@RequestBody CustomerWallet wallet) {
        try {
            CustomerWallet savedWallet = walletRepo.save(wallet);
            return new ResponseEntity<>(savedWallet, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 🔹 PUT update wallet
    @PutMapping("/{id}")
    public ResponseEntity<CustomerWallet> updateWallet(@PathVariable Long id,
                                                       @RequestBody CustomerWallet updatedWallet) {
        return walletRepo.findById(id)
                .map(wallet -> {
                    wallet.setCustomerName(updatedWallet.getCustomerName());
                    wallet.setBalance(updatedWallet.getBalance());
                    wallet.setCurrency(updatedWallet.getCurrency());
                    walletRepo.save(wallet);
                    return new ResponseEntity<>(wallet, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 🔹 DELETE wallet
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWallet(@PathVariable Long id) {
        if (!walletRepo.existsById(id)) {
            return new ResponseEntity<>("Wallet not found with id: " + id, HttpStatus.NOT_FOUND);
        }
        walletRepo.deleteById(id);
        return new ResponseEntity<>("Wallet deleted with id: " + id, HttpStatus.OK);
    }
}