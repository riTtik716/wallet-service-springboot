package com.boot.wallet.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boot.wallet.dto.WalletResponse;
import com.boot.wallet.entity.Wallet;
import com.boot.wallet.repository.WalletRepository;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    // ✅ CREATE WALLET
    @Transactional
    public WalletResponse createWallet() {
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.ZERO);

        Wallet savedWallet = walletRepository.save(wallet);
        return new WalletResponse(savedWallet.getId(), savedWallet.getBalance());
    }

    // ✅ DEPOSIT
    @Transactional
    public WalletResponse deposit(Long walletId, BigDecimal amount) {

        if (walletId == null) {
            throw new IllegalArgumentException("WalletId cannot be null");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found with id: " + walletId));

        wallet.setBalance(wallet.getBalance().add(amount));

        Wallet updatedWallet = walletRepository.save(wallet);
        return new WalletResponse(updatedWallet.getId(), updatedWallet.getBalance());
    }

    // ✅ WITHDRAW
    @Transactional
    public WalletResponse withdraw(Long walletId, BigDecimal amount) {

        if (walletId == null) {
            throw new IllegalArgumentException("WalletId cannot be null");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be greater than zero");
        }

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found with id: " + walletId));

        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));

        Wallet updatedWallet = walletRepository.save(wallet);
        return new WalletResponse(updatedWallet.getId(), updatedWallet.getBalance());
    }

    // ✅ GET BALANCE
    @Transactional(readOnly = true)
    public WalletResponse getBalance(Long walletId) {

        if (walletId == null) {
            throw new IllegalArgumentException("WalletId cannot be null");
        }

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found with id: " + walletId));

        return new WalletResponse(wallet.getId(), wallet.getBalance());
    }
}