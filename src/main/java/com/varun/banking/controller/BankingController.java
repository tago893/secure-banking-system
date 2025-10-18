package com.varun.banking.controller;

import com.varun.banking.dto.ApiResponse;
import com.varun.banking.dto.CreateAccountRequest;
import com.varun.banking.dto.TransactionRequest;
import com.varun.banking.model.Transaction;
import com.varun.banking.service.BankingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/banking")
@CrossOrigin(origins = "*")
public class BankingController {
    
    private final BankingService bankingService;
    
    @Autowired
    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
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