package com.boot.wallet.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class WalletRequest {

	private Long walletId;
//    private String operationType; 
    private BigDecimal amount;
   
    public WalletRequest() {
    }

    public Long getWalletId() {
        return walletId;
    }

    public void setWalletId(Long walletId) {
        this.walletId = walletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
	
}
