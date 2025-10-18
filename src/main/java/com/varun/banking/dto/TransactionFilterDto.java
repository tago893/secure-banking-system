package com.varun.banking.dto;

import com.varun.banking.model.TransactionType;
import java.time.LocalDateTime;

public class TransactionFilterDto {
    
    private LocalDateTime fromTimestamp;
    private LocalDateTime toTimestamp;
    private String sourceAccountId;
    private String targetAccountId;
    private Long minAmount;
    private Long maxAmount;
    private TransactionType transactionType;
    private Integer page = 0;
    private Integer size = 20;
    
    // Constructors
    public TransactionFilterDto() {}
    
    // Getters and Setters
    public LocalDateTime getFromTimestamp() { return fromTimestamp; }
    public void setFromTimestamp(LocalDateTime fromTimestamp) { this.fromTimestamp = fromTimestamp; }
    
    public LocalDateTime getToTimestamp() { return toTimestamp; }
    public void setToTimestamp(LocalDateTime toTimestamp) { this.toTimestamp = toTimestamp; }
    
    public String getSourceAccountId() { return sourceAccountId; }
    public void setSourceAccountId(String sourceAccountId) { this.sourceAccountId = sourceAccountId; }
    
    public String getTargetAccountId() { return targetAccountId; }
    public void setTargetAccountId(String targetAccountId) { this.targetAccountId = targetAccountId; }
    
    public Long getMinAmount() { return minAmount; }
    public void setMinAmount(Long minAmount) { this.minAmount = minAmount; }
    
    public Long getMaxAmount() { return maxAmount; }
    public void setMaxAmount(Long maxAmount) { this.maxAmount = maxAmount; }
    
    public TransactionType getTransactionType() { return transactionType; }
    public void setTransactionType(TransactionType transactionType) { this.transactionType = transactionType; }
    
    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    
    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }
}