package com.boot.wallet.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boot.wallet.entity.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, UUID>  {

}
