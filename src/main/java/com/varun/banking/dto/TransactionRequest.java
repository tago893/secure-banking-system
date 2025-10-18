package com.varun.banking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TransactionRequest {
    
    @NotNull
    private Integer timestamp;
    
    @NotNull
    private String accountId;
    
    @NotNull
    @Positive
    private Long amount;
    
    private String toAccountId; // For transfers
    
    // Constructors
    public TransactionRequest() {}
    
    public TransactionRequest(Integer timestamp, String accountId, Long amount) {
        this.timestamp = timestamp;
        this.accountId = accountId;
        this.amount = amount;
    }
    
    // Getters and Setters
    public Integer getTimestamp() { return timestamp; }
    public void setTimestamp(Integer timestamp) { this.timestamp = timestamp; }
    
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    
    public Long getAmount() { return amount; }
    public void setAmount(Long amount) { this.amount = amount; }
    
    public String getToAccountId() { return toAccountId; }
    public void setToAccountId(String toAccountId) { this.toAccountId = toAccountId; }
}