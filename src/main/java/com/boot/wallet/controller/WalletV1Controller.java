package com.boot.wallet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boot.wallet.dto.WalletOperationRequest;
import com.boot.wallet.service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class WalletV1Controller {

    private final WalletService walletService;

    public WalletV1Controller(WalletService walletService) {
        this.walletService = walletService;
    }

    // ✅ REQUIREMENT ENDPOINT (FINAL)
    @PostMapping("/wallet")
    public ResponseEntity<Void> operate(
            @Valid @RequestBody WalletOperationRequest request) {

        walletService.operate(
            request.getWalletId(),
            request.getOperationType(),
            request.getAmount()
        );

        return ResponseEntity.ok().build();
    }
}