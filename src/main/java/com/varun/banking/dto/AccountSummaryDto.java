package com.varun.banking.dto;

import java.time.LocalDateTime;

public class AccountSummaryDto {
    
    private String accountId;
    private Long balance;
    private Long totalSpending;
    private Integer transactionCount;
    private LocalDateTime createdAt;
    private LocalDateTime lastActivity;
    private Boolean isActive;
    
    // Constructors
    public AccountSummaryDto() {}
    
    public AccountSummaryDto(String accountId, Long balance, Long totalSpending, 
                           Integer transactionCount, LocalDateTime createdAt, 
                           LocalDateTime lastActivity, Boolean isActive) {
        this.accountId = accountId;
        this.balance = balance;
        this.totalSpending = totalSpending;
        this.transactionCount = transactionCount;
        this.createdAt = createdAt;
        this.lastActivity = lastActivity;
        this.isActive = isActive;
    }
    
    // Getters and Setters
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    
    public Long getBalance() { return balance; }
    public void setBalance(Long balance) { this.balance = balance; }
    
    public Long getTotalSpending() { return totalSpending; }
    public void setTotalSpending(Long totalSpending) { this.totalSpending = totalSpending; }
    
    public Integer getTransactionCount() { return transactionCount; }
    public void setTransactionCount(Integer transactionCount) { this.transactionCount = transactionCount; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getLastActivity() { return lastActivity; }
    public void setLastActivity(LocalDateTime lastActivity) { this.lastActivity = lastActivity; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}