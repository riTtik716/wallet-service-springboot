package com.boot.wallet.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class WalletRequest {

	private UUID walletId;
//    private String operationType; 
    private BigDecimal amount;
   
    public WalletRequest() {
    }

    public UUID getWalletId() {
        return walletId;
    }

    public void setWalletId(UUID walletId) {
        this.walletId = walletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
	
}
