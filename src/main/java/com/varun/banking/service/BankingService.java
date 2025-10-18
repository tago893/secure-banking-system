package com.varun.banking.service;

import com.varun.banking.model.Account;
import com.varun.banking.model.Transaction;
import com.varun.banking.model.TransactionType;
import com.varun.banking.model.TransactionStatus;
import com.varun.banking.repository.AccountRepository;
import com.varun.banking.repository.TransactionRepository;
import com.varun.banking.aws.SqsService;
import com.varun.banking.aws.EncryptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@Transactional
public class BankingService {
    
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final SqsService sqsService;
    private final EncryptionService encryptionService;
    private final AtomicInteger accountCounter = new AtomicInteger(0);
    
    @Autowired
    public BankingService(AccountRepository accountRepository, 
                         TransactionRepository transactionRepository,
                         SqsService sqsService,
                         EncryptionService encryptionService) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.sqsService = sqsService;
        this.encryptionService = encryptionService;
    }
    
    public String createAccount(Integer timestamp, Long initialDeposit) {
        if (initialDeposit < 0) {
            return null;
        }
        
        String accountId = generateUniqueId();
        Account account = new Account(accountId, initialDeposit);
        accountRepository.save(account);
        
        // Create transaction record
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            null,
            account,
            TransactionType.CREATE,
            initialDeposit,
            "Account creation"
        );
        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);
        
        // Send to SQS for audit logging
        sqsService.sendTransactionMessage(transaction);
        
        return accountId;
    }
    
    public boolean deposit(Integer timestamp, String accountId, Long amount) {
        Optional<Account> accountOpt = accountRepository.findByAccountIdAndIsActiveTrue(accountId);
        if (accountOpt.isEmpty() || amount <= 0) {
            return false;
        }
        
        Account account = accountOpt.get();
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
        
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            null,
            account,
            TransactionType.DEPOSIT,
            amount,
            "Deposit transaction"
        );
        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);
        
        sqsService.sendTransactionMessage(transaction);
        return true;
    }
    
    public boolean withdraw(Integer timestamp, String accountId, Long amount) {
        Optional<Account> accountOpt = accountRepository.findByAccountIdAndIsActiveTrue(accountId);
        if (accountOpt.isEmpty() || amount <= 0) {
            return false;
        }
        
        Account account = accountOpt.get();
        if (account.getBalance() < amount) {
            return false;
        }
        
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
        
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            account,
            null,
            TransactionType.WITHDRAW,
            amount,
            "Withdrawal transaction"
        );
        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);
        
        sqsService.sendTransactionMessage(transaction);
        return true;
    }
    
    public boolean transfer(Integer timestamp, String fromAccountId, String toAccountId, Long amount) {
        if (fromAccountId.equals(toAccountId) || amount <= 0) {
            return false;
        }
        
        Optional<Account> fromAccountOpt = accountRepository.findByAccountIdAndIsActiveTrue(fromAccountId);
        Optional<Account> toAccountOpt = accountRepository.findByAccountIdAndIsActiveTrue(toAccountId);
        
        if (fromAccountOpt.isEmpty() || toAccountOpt.isEmpty()) {
            return false;
        }
        
        Account fromAccount = fromAccountOpt.get();
        Account toAccount = toAccountOpt.get();
        
        if (fromAccount.getBalance() < amount) {
            return false;
        }
        
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);
        
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
        
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            fromAccount,
            toAccount,
            TransactionType.TRANSFER,
            amount,
            "Transfer transaction"
        );
        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);
        
        sqsService.sendTransactionMessage(transaction);
        return true;
    }
    
    public Long getBalance(Integer timestamp, String accountId) {
        Optional<Account> accountOpt = accountRepository.findByAccountIdAndIsActiveTrue(accountId);
        if (accountOpt.isEmpty()) {
            return 0L;
        }
        
        Account account = accountOpt.get();
        
        Transaction transaction = new Transaction(
            LocalDateTime.now(),
            account,
            null,
            TransactionType.GET_BALANCE,
            account.getBalance(),
            "Balance inquiry"
        );
        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);
        
        return account.getBalance();
    }
    
    public List<String> getTopNSpenders(Integer timestamp, Integer n) {
        // Calculate spending for each account from transactions
        Map<String, Long> accountSpending = new HashMap<>();
        
        // Get all active accounts
        List<Account> activeAccounts = accountRepository.findByIsActiveTrueOrderByBalanceDesc();
        for (Account account : activeAccounts) {
            accountSpending.put(account.getAccountId(), 0L);
        }
        
        // Calculate total spending (withdrawals + transfers out)
        List<Transaction> allTransactions = transactionRepository.findAll();
        for (Transaction transaction : allTransactions) {
            if (transaction.getFromAccount() != null && 
                (transaction.getType() == TransactionType.WITHDRAW || 
                 transaction.getType() == TransactionType.TRANSFER)) {
                String accountId = transaction.getFromAccount().getAccountId();
                accountSpending.put(accountId, 
                    accountSpending.getOrDefault(accountId, 0L) + transaction.getAmount());
            }
        }
        
        // Sort by spending and return top N
        return accountSpending.entrySet().stream()
                .filter(entry -> entry.getValue() > 0)
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(n)
                .map(Map.Entry::getKey)
                .toList();
    }
    
    public List<Transaction> getTransactions(LocalDateTime fromTimestamp, LocalDateTime toTimestamp,
                                           String sourceAccountId, String targetAccountId,
                                           Long minAmount, Long maxAmount) {
        return transactionRepository.findTransactionsWithFilters(
            fromTimestamp, toTimestamp, sourceAccountId, targetAccountId, minAmount, maxAmount
        );
    }
    
    private String generateUniqueId() {
        return "ACC" + accountCounter.incrementAndGet();
    }
}