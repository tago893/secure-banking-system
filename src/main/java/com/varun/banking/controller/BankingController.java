package com.varun.banking.controller;

import com.varun.banking.dto.ApiResponse;
import com.varun.banking.dto.CreateAccountRequest;
import com.varun.banking.dto.TransactionRequest;
import com.varun.banking.dto.AccountSummaryDto;
import com.varun.banking.dto.DashboardStatsDto;
import com.varun.banking.model.Transaction;
import com.varun.banking.model.Account;
import com.varun.banking.service.BankingService;
import com.varun.banking.service.AccountService;
import com.varun.banking.service.DashboardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/banking")
@CrossOrigin(origins = "*")
public class BankingController {
    
    private final BankingService bankingService;
    private final AccountService accountService;
    private final DashboardService dashboardService;
    
    @Autowired
    public BankingController(BankingService bankingService, 
                           AccountService accountService,
                           DashboardService dashboardService) {
        this.bankingService = bankingService;
        this.accountService = accountService;
        this.dashboardService = dashboardService;
    }
    
    @PostMapping("/accounts")
    public ResponseEntity<ApiResponse<String>> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        String accountId = bankingService.createAccount(request.getTimestamp(), request.getInitialDeposit());
        
        if (accountId != null) {
            return ResponseEntity.ok(ApiResponse.success("Account created successfully", accountId));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to create account"));
        }
    }
    
    @PostMapping("/accounts/{accountId}/deposit")
    public ResponseEntity<ApiResponse<Boolean>> deposit(@PathVariable String accountId, 
                                                       @Valid @RequestBody TransactionRequest request) {
        boolean success = bankingService.deposit(request.getTimestamp(), accountId, request.getAmount());
        
        if (success) {
            return ResponseEntity.ok(ApiResponse.success("Deposit successful", true));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Deposit failed"));
        }
    }
    
    @PostMapping("/accounts/{accountId}/withdraw")
    public ResponseEntity<ApiResponse<Boolean>> withdraw(@PathVariable String accountId,
                                                        @Valid @RequestBody TransactionRequest request) {
        boolean success = bankingService.withdraw(request.getTimestamp(), accountId, request.getAmount());
        
        if (success) {
            return ResponseEntity.ok(ApiResponse.success("Withdrawal successful", true));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Withdrawal failed"));
        }
    }
    
    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<Boolean>> transfer(@Valid @RequestBody TransactionRequest request) {
        boolean success = bankingService.transfer(
            request.getTimestamp(), 
            request.getAccountId(), 
            request.getToAccountId(), 
            request.getAmount()
        );
        
        if (success) {
            return ResponseEntity.ok(ApiResponse.success("Transfer successful", true));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Transfer failed"));
        }
    }
    
    @GetMapping("/accounts/{accountId}/balance")
    public ResponseEntity<ApiResponse<Long>> getBalance(@PathVariable String accountId,
                                                       @RequestParam Integer timestamp) {
        Long balance = bankingService.getBalance(timestamp, accountId);
        return ResponseEntity.ok(ApiResponse.success("Balance retrieved", balance));
    }
    
    @GetMapping("/analytics/top-spenders")
    public ResponseEntity<ApiResponse<List<String>>> getTopSpenders(@RequestParam Integer timestamp,
                                                                   @RequestParam Integer n) {
        List<String> topSpenders = bankingService.getTopNSpenders(timestamp, n);
        return ResponseEntity.ok(ApiResponse.success("Top spenders retrieved", topSpenders));
    }
    
    @GetMapping("/transactions")
    public ResponseEntity<ApiResponse<List<Transaction>>> getTransactions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromTimestamp,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toTimestamp,
            @RequestParam(required = false) String sourceAccountId,
            @RequestParam(required = false) String targetAccountId,
            @RequestParam(required = false) Long minAmount,
            @RequestParam(required = false) Long maxAmount) {
        
        List<Transaction> transactions = bankingService.getTransactions(
            fromTimestamp, toTimestamp, sourceAccountId, targetAccountId, minAmount, maxAmount
        );
        
        return ResponseEntity.ok(ApiResponse.success("Transactions retrieved", transactions));
    }
}    
  
  // Dashboard endpoints
    @GetMapping("/dashboard/stats")
    public ResponseEntity<ApiResponse<DashboardStatsDto>> getDashboardStats() {
        DashboardStatsDto stats = dashboardService.getDashboardStats();
        return ResponseEntity.ok(ApiResponse.success("Dashboard stats retrieved", stats));
    }
    
    // Enhanced account management
    @GetMapping("/accounts")
    public ResponseEntity<ApiResponse<List<AccountSummaryDto>>> getAllAccounts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        
        if (page >= 0 && size > 0) {
            Page<AccountSummaryDto> accountPage = accountService.getAccountSummariesPaginated(page, size);
            return ResponseEntity.ok(ApiResponse.success("Accounts retrieved", accountPage.getContent()));
        } else {
            List<AccountSummaryDto> accounts = accountService.getAllAccountSummaries();
            return ResponseEntity.ok(ApiResponse.success("Accounts retrieved", accounts));
        }
    }
    
    @GetMapping("/accounts/{accountId}")
    public ResponseEntity<ApiResponse<AccountSummaryDto>> getAccountDetails(@PathVariable String accountId) {
        Optional<AccountSummaryDto> account = accountService.getAccountSummary(accountId);
        
        if (account.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Account details retrieved", account.get()));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/accounts/{accountId}/deactivate")
    public ResponseEntity<ApiResponse<Boolean>> deactivateAccount(@PathVariable String accountId) {
        boolean success = accountService.deactivateAccount(accountId);
        
        if (success) {
            return ResponseEntity.ok(ApiResponse.success("Account deactivated", true));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to deactivate account"));
        }
    }
    
    @PutMapping("/accounts/{accountId}/reactivate")
    public ResponseEntity<ApiResponse<Boolean>> reactivateAccount(@PathVariable String accountId) {
        boolean success = accountService.reactivateAccount(accountId);
        
        if (success) {
            return ResponseEntity.ok(ApiResponse.success("Account reactivated", true));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to reactivate account"));
        }
    }
    
    @GetMapping("/accounts/search")
    public ResponseEntity<ApiResponse<List<Account>>> searchAccounts(@RequestParam String query) {
        List<Account> accounts = accountService.searchAccounts(query);
        return ResponseEntity.ok(ApiResponse.success("Search results", accounts));
    }
    
    // Enhanced transaction endpoints
    @PostMapping("/transactions/batch")
    public ResponseEntity<ApiResponse<List<Boolean>>> processBatchTransactions(
            @Valid @RequestBody List<TransactionRequest> requests) {
        
        List<Boolean> results = new ArrayList<>();
        
        for (TransactionRequest request : requests) {
            // Process each transaction based on type
            boolean success = false;
            if (request.getToAccountId() != null) {
                // Transfer
                success = bankingService.transfer(
                    request.getTimestamp(), 
                    request.getAccountId(), 
                    request.getToAccountId(), 
                    request.getAmount()
                );
            } else {
                // Assume deposit if no specific type mentioned
                success = bankingService.deposit(request.getTimestamp(), request.getAccountId(), request.getAmount());
            }
            results.add(success);
        }
        
        return ResponseEntity.ok(ApiResponse.success("Batch transactions processed", results));
    }
    
    @GetMapping("/transactions/export")
    public ResponseEntity<ApiResponse<String>> exportTransactions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromTimestamp,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toTimestamp,
            @RequestParam(required = false) String sourceAccountId,
            @RequestParam(required = false) String targetAccountId,
            @RequestParam(required = false) Long minAmount,
            @RequestParam(required = false) Long maxAmount) {
        
        List<Transaction> transactions = bankingService.getTransactions(
            fromTimestamp, toTimestamp, sourceAccountId, targetAccountId, minAmount, maxAmount
        );
        
        // Simple CSV export (in real app, you'd use a proper CSV library)
        StringBuilder csv = new StringBuilder();
        csv.append("ID,Type,From Account,To Account,Amount,Timestamp,Status\n");
        
        for (Transaction t : transactions) {
            csv.append(String.format("%d,%s,%s,%s,%d,%s,%s\n",
                t.getId(),
                t.getType(),
                t.getFromAccount() != null ? t.getFromAccount().getAccountId() : "",
                t.getToAccount() != null ? t.getToAccount().getAccountId() : "",
                t.getAmount(),
                t.getTimestamp(),
                t.getStatus()
            ));
        }
        
        return ResponseEntity.ok(ApiResponse.success("Transactions exported", csv.toString()));
    }
}