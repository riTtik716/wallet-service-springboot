package com.boot.wallet.controller;

//import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boot.wallet.dto.WalletRequest;
import com.boot.wallet.dto.WalletResponse;
import com.boot.wallet.service.WalletService;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    // ✅ CREATE WALLET (FIRST CALL THIS)
    @PostMapping
    public ResponseEntity<WalletResponse> createWallet() {
        return ResponseEntity.ok(walletService.createWallet());
    }

    // ✅ DEPOSIT
    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestBody WalletRequest request) {
        walletService.deposit(request.getWalletId(), request.getAmount());
        return ResponseEntity.ok("Deposit successful");
    }

    // ✅ WITHDRAW
    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(@RequestBody WalletRequest request) {
        walletService.withdraw(request.getWalletId(), request.getAmount());
        return ResponseEntity.ok("Withdraw successful");
    }

    // ✅ GET BALANCE
    @GetMapping("/{walletId}")
    public ResponseEntity<WalletResponse> getBalance(@PathVariable Long walletId) {
        return ResponseEntity.ok(walletService.getBalance(walletId));
    }
}