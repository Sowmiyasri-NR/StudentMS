package com.example.spring3.controller;

import com.example.spring3.model.MerchantAccount;
import com.example.spring3.repository.MerchantAccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/merchant")
@CrossOrigin(origins = "http://localhost:5173") // allow your React app
public class MerchantController {

    private final MerchantAccountRepository merchantRepo;

    public MerchantController(MerchantAccountRepository merchantRepo) {
        this.merchantRepo = merchantRepo;
    }

    // 🔹 Get all merchants
    @GetMapping("/all")
    public List<MerchantAccount> getAllMerchants() {
        return merchantRepo.findAll();
    }

    // 🔹 Get merchant by ID
    @GetMapping("/{id}")
    public MerchantAccount getMerchantById(@PathVariable Long id) {
        return merchantRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found"));
    }

    // 🔹 Add a new merchant
    @PostMapping("/add")
    public MerchantAccount addMerchant(@RequestBody MerchantAccount merchant) {
        return merchantRepo.save(merchant);
    }

    // 🔹 Update merchant balance or name
    @PutMapping("/{id}")
    public MerchantAccount updateMerchant(@PathVariable Long id, @RequestBody MerchantAccount updatedMerchant) {
        MerchantAccount merchant = merchantRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        merchant.setMerchantName(updatedMerchant.getMerchantName());
        merchant.setBalance(updatedMerchant.getBalance());

        return merchantRepo.save(merchant);
    }

    // 🔹 Delete merchant
    @DeleteMapping("/{id}")
    public String deleteMerchant(@PathVariable Long id) {
        merchantRepo.deleteById(id);
        return "Merchant deleted with id: " + id;
    }
}