package com.varun.banking.service;

import com.varun.banking.dto.DashboardStatsDto;
import com.varun.banking.model.Transaction;
import com.varun.banking.repository.AccountRepository;
import com.varun.banking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final BankingService bankingService;
    
    @Autowired
    public DashboardService(AccountRepository accountRepository, 
                          TransactionRepository transactionRepository,
                          BankingService bankingService) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.bankingService = bankingService;
    }
    
    public DashboardStatsDto getDashboardStats() {
        DashboardStatsDto stats = new DashboardStatsDto();
        
        // Account statistics
        stats.setTotalAccounts(accountRepository.count());
        stats.setActiveAccounts(accountRepository.countActiveAccounts());
        
        // Transaction statistics
        List<Transaction> allTransactions = transactionRepository.findAll();
        stats.setTotalTransactions((long) allTransactions.size());
        
        // Calculate total volume (sum of all transaction amounts)
        Long totalVolume = allTransactions.stream()
                .mapToLong(Transaction::getAmount)
                .sum();
        stats.setTotalVolume(totalVolume);
        
        // Today's statistics
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        
        List<Transaction> todayTransactions = transactionRepository.findByTimestampBetween(startOfDay, endOfDay);
        stats.setTodayTransactions((long) todayTransactions.size());
        
        Long todayVolume = todayTransactions.stream()
                .mapToLong(Transaction::getAmount)
                .sum();
        stats.setTodayVolume(todayVolume);
        
        // Top spenders
        List<String> topSpenders = bankingService.getTopNSpenders(null, 5);
        stats.setTopSpenders(topSpenders);
        
        // Recent transactions (last 10)
        List<DashboardStatsDto.TransactionSummaryDto> recentTransactions = allTransactions.stream()
                .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
                .limit(10)
                .map(this::convertToSummaryDto)
                .collect(Collectors.toList());
        stats.setRecentTransactions(recentTransactions);
        
        return stats;
    }
    
    private DashboardStatsDto.TransactionSummaryDto convertToSummaryDto(Transaction transaction) {
        return new DashboardStatsDto.TransactionSummaryDto(
            transaction.getType().name(),
            transaction.getFromAccount() != null ? transaction.getFromAccount().getAccountId() : null,
            transaction.getToAccount() != null ? transaction.getToAccount().getAccountId() : null,
            transaction.getAmount(),
            transaction.getTimestamp()
        );
    }
}