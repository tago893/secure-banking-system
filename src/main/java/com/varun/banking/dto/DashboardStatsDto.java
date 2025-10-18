package com.varun.banking.dto;

import java.time.LocalDateTime;
import java.util.List;

public class DashboardStatsDto {
    
    private Long totalAccounts;
    private Long activeAccounts;
    private Long totalTransactions;
    private Long totalVolume;
    private Long todayTransactions;
    private Long todayVolume;
    private List<String> topSpenders;
    private List<TransactionSummaryDto> recentTransactions;
    private LocalDateTime lastUpdated;
    
    // Constructors
    public DashboardStatsDto() {
        this.lastUpdated = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getTotalAccounts() { return totalAccounts; }
    public void setTotalAccounts(Long totalAccounts) { this.totalAccounts = totalAccounts; }
    
    public Long getActiveAccounts() { return activeAccounts; }
    public void setActiveAccounts(Long activeAccounts) { this.activeAccounts = activeAccounts; }
    
    public Long getTotalTransactions() { return totalTransactions; }
    public void setTotalTransactions(Long totalTransactions) { this.totalTransactions = totalTransactions; }
    
    public Long getTotalVolume() { return totalVolume; }
    public void setTotalVolume(Long totalVolume) { this.totalVolume = totalVolume; }
    
    public Long getTodayTransactions() { return todayTransactions; }
    public void setTodayTransactions(Long todayTransactions) { this.todayTransactions = todayTransactions; }
    
    public Long getTodayVolume() { return todayVolume; }
    public void setTodayVolume(Long todayVolume) { this.todayVolume = todayVolume; }
    
    public List<String> getTopSpenders() { return topSpenders; }
    public void setTopSpenders(List<String> topSpenders) { this.topSpenders = topSpenders; }
    
    public List<TransactionSummaryDto> getRecentTransactions() { return recentTransactions; }
    public void setRecentTransactions(List<TransactionSummaryDto> recentTransactions) { this.recentTransactions = recentTransactions; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
    
    // Inner class for transaction summary
    public static class TransactionSummaryDto {
        private String type;
        private String fromAccount;
        private String toAccount;
        private Long amount;
        private LocalDateTime timestamp;
        
        public TransactionSummaryDto() {}
        
        public TransactionSummaryDto(String type, String fromAccount, String toAccount, Long amount, LocalDateTime timestamp) {
            this.type = type;
            this.fromAccount = fromAccount;
            this.toAccount = toAccount;
            this.amount = amount;
            this.timestamp = timestamp;
        }
        
        // Getters and Setters
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        
        public String getFromAccount() { return fromAccount; }
        public void setFromAccount(String fromAccount) { this.fromAccount = fromAccount; }
        
        public String getToAccount() { return toAccount; }
        public void setToAccount(String toAccount) { this.toAccount = toAccount; }
        
        public Long getAmount() { return amount; }
        public void setAmount(Long amount) { this.amount = amount; }
        
        public LocalDateTime getTimestamp() { return timestamp; }
        public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    }
}