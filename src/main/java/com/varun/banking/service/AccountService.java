package com.varun.banking.service;

import com.varun.banking.dto.AccountSummaryDto;
import com.varun.banking.model.Account;
import com.varun.banking.model.Transaction;
import com.varun.banking.model.TransactionType;
import com.varun.banking.repository.AccountRepository;
import com.varun.banking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class AccountService {
    
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    
    @Autowired
    public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }
    
    public List<AccountSummaryDto> getAllAccountSummaries() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream()
                .map(this::convertToSummaryDto)
                .collect(Collectors.toList());
    }
    
    public Page<AccountSummaryDto> getAccountSummariesPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Account> accountPage = accountRepository.findAll(pageable);
        return accountPage.map(this::convertToSummaryDto);
    }
    
    public Optional<AccountSummaryDto> getAccountSummary(String accountId) {
        Optional<Account> accountOpt = accountRepository.findById(accountId);
        return accountOpt.map(this::convertToSummaryDto);
    }
    
    public boolean deactivateAccount(String accountId) {
        Optional<Account> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isPresent()) {
            Account account = accountOpt.get();
            account.setIsActive(false);
            accountRepository.save(account);
            return true;
        }
        return false;
    }
    
    public boolean reactivateAccount(String accountId) {
        Optional<Account> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isPresent()) {
            Account account = accountOpt.get();
            account.setIsActive(true);
            accountRepository.save(account);
            return true;
        }
        return false;
    }
    
    public List<Account> searchAccounts(String searchTerm) {
        // Simple search by account ID pattern
        return accountRepository.findAll().stream()
                .filter(account -> account.getAccountId().toLowerCase().contains(searchTerm.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    private AccountSummaryDto convertToSummaryDto(Account account) {
        // Calculate spending for this account
        Long totalSpending = transactionRepository.findAll().stream()
                .filter(t -> t.getFromAccount() != null && 
                           t.getFromAccount().getAccountId().equals(account.getAccountId()) &&
                           (t.getType() == TransactionType.WITHDRAW || t.getType() == TransactionType.TRANSFER))
                .mapToLong(Transaction::getAmount)
                .sum();
        
        // Count transactions for this account
        Integer transactionCount = (int) transactionRepository.findAll().stream()
                .filter(t -> (t.getFromAccount() != null && t.getFromAccount().getAccountId().equals(account.getAccountId())) ||
                           (t.getToAccount() != null && t.getToAccount().getAccountId().equals(account.getAccountId())))
                .count();
        
        // Find last activity
        LocalDateTime lastActivity = transactionRepository.findAll().stream()
                .filter(t -> (t.getFromAccount() != null && t.getFromAccount().getAccountId().equals(account.getAccountId())) ||
                           (t.getToAccount() != null && t.getToAccount().getAccountId().equals(account.getAccountId())))
                .map(Transaction::getTimestamp)
                .max(LocalDateTime::compareTo)
                .orElse(account.getCreatedAt());
        
        return new AccountSummaryDto(
            account.getAccountId(),
            account.getBalance(),
            totalSpending,
            transactionCount,
            account.getCreatedAt(),
            lastActivity,
            account.getIsActive()
        );
    }
}