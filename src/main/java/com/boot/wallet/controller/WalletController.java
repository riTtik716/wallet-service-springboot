package com.boot.wallet.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boot.wallet.dto.OperationType;
import com.boot.wallet.dto.WalletOperationRequest;
import com.boot.wallet.dto.WalletRequest;
import com.boot.wallet.dto.WalletResponse;
import com.boot.wallet.service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    // ✅ CREATE WALLET
    @PostMapping
    public ResponseEntity<WalletResponse> createWallet() {
        return ResponseEntity.ok(walletService.createWallet());
    }

    // ✅ DEPOSIT
    @PostMapping("/deposit")
    public ResponseEntity<WalletResponse> deposit(@RequestBody WalletRequest request) {
        return ResponseEntity.ok(
                walletService.deposit(request.getWalletId(), request.getAmount())
        );
    }

    // ✅ WITHDRAW
    @PostMapping("/withdraw")
    public ResponseEntity<WalletResponse> withdraw(@RequestBody WalletRequest request) {
        return ResponseEntity.ok(
                walletService.withdraw(request.getWalletId(), request.getAmount())
        );
    }

    // ✅ GET BALANCE
    @GetMapping("/{walletId}")
    public ResponseEntity<WalletResponse> getBalance(@PathVariable String walletId) {
        UUID id = UUID.fromString(walletId);
        return ResponseEntity.ok(walletService.getBalance(id));
    }
    
    @PostMapping("/api/v1/wallet")
    public ResponseEntity<Void> operate(
            @Valid @RequestBody WalletOperationRequest request) {

        if (request.getOperationType() == OperationType.DEPOSIT) {
            walletService.deposit(
                request.getWalletId(),
                request.getAmount()
            );
        } else if (request.getOperationType() == OperationType.WITHDRAW) {
            walletService.withdraw(
                request.getWalletId(),
                request.getAmount()
            );
        }

        return ResponseEntity.ok().build();
    }
    
}