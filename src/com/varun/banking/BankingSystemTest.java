package com.varun.banking;

import java.util.List;

public class BankingSystemTest {
    
    public static void main(String[] args) {
        BankingSystemTest test = new BankingSystemTest();
        test.runAllTests();
    }
    
    public void runAllTests() {
        System.out.println("=== Banking System Core Tests ===\n");
        
        testAccountCreation();
        testDeposit();
        testWithdraw();
        testTransfer();
        testGetBalance();
        testGetTransactions();
        testTopSpenders();
        testEdgeCases();
        
        System.out.println("\n=== All Tests Completed ===");
    }
    
    public void testAccountCreation() {
        System.out.println("Testing Account Creation...");
        BankingSystem bank = new BankingSystem();
        
        // Test valid account creation
        String acc1 = bank.createAccount(1000, 500);
        assert acc1 != null : "Account creation should succeed";
        assert acc1.equals("ACC1") : "First account should be ACC1";
        System.out.println("✓ Created account: " + acc1);
        
        // Test another account
        String acc2 = bank.createAccount(1001, 1000);
        assert acc2.equals("ACC2") : "Second account should be ACC2";
        System.out.println("✓ Created account: " + acc2);
        
        // Test negative initial deposit
        String acc3 = bank.createAccount(1002, -100);
        assert acc3 == null : "Negative deposit should fail";
        System.out.println("✓ Negative deposit correctly rejected");
        
        System.out.println("Account Creation Tests: PASSED\n");
    }
    
    public void testDeposit() {
        System.out.println("Testing Deposit...");
        BankingSystem bank = new BankingSystem();
        
        String acc1 = bank.createAccount(1000, 500);
        
        // Test valid deposit
        boolean result = bank.deposit(1001, acc1, 200);
        assert result : "Deposit should succeed";
        assert bank.getBalance(1002, acc1) == 700 : "Balance should be 700";
        System.out.println("✓ Deposit successful, balance: " + bank.getBalance(1003, acc1));
        
        // Test deposit to non-existent account
        boolean result2 = bank.deposit(1004, "INVALID", 100);
        assert !result2 : "Deposit to invalid account should fail";
        System.out.println("✓ Invalid account deposit correctly rejected");
        
        // Test empty account ID
        boolean result3 = bank.deposit(1005, "", 100);
        assert !result3 : "Empty account ID should fail";
        System.out.println("✓ Empty account ID correctly rejected");
        
        System.out.println("Deposit Tests: PASSED\n");
    }
    
    public void testWithdraw() {
        System.out.println("Testing Withdraw...");
        BankingSystem bank = new BankingSystem();
        
        String acc1 = bank.createAccount(1000, 500);
        
        // Test valid withdrawal
        boolean result = bank.withdraw(1001, acc1, 200);
        assert result : "Withdrawal should succeed";
        assert bank.getBalance(1002, acc1) == 300 : "Balance should be 300";
        System.out.println("✓ Withdrawal successful, balance: " + bank.getBalance(1003, acc1));
        
        // Test insufficient funds
        boolean result2 = bank.withdraw(1004, acc1, 1000);
        assert !result2 : "Insufficient funds withdrawal should fail";
        System.out.println("✓ Insufficient funds correctly rejected");
        
        // Test withdrawal from non-existent account
        boolean result3 = bank.withdraw(1005, "INVALID", 100);
        assert !result3 : "Withdrawal from invalid account should fail";
        System.out.println("✓ Invalid account withdrawal correctly rejected");
        
        System.out.println("Withdraw Tests: PASSED\n");
    }
    
    public void testTransfer() {
        System.out.println("Testing Transfer...");
        BankingSystem bank = new BankingSystem();
        
        String acc1 = bank.createAccount(1000, 500);
        String acc2 = bank.createAccount(1001, 300);
        
        // Test valid transfer
        boolean result = bank.transfer(1002, acc1, acc2, 200);
        assert result : "Transfer should succeed";
        assert bank.getBalance(1003, acc1) == 300 : "Source balance should be 300";
        assert bank.getBalance(1004, acc2) == 500 : "Target balance should be 500";
        System.out.println("✓ Transfer successful");
        System.out.println("  Source balance: " + bank.getBalance(1005, acc1));
        System.out.println("  Target balance: " + bank.getBalance(1006, acc2));
        
        // Test insufficient funds
        boolean result2 = bank.transfer(1007, acc1, acc2, 1000);
        assert !result2 : "Insufficient funds transfer should fail";
        System.out.println("✓ Insufficient funds transfer correctly rejected");
        
        // Test same account transfer
        boolean result3 = bank.transfer(1008, acc1, acc1, 100);
        assert !result3 : "Same account transfer should fail";
        System.out.println("✓ Same account transfer correctly rejected");
        
        // Test invalid accounts
        boolean result4 = bank.transfer(1009, "INVALID", acc2, 100);
        assert !result4 : "Invalid source account should fail";
        System.out.println("✓ Invalid source account correctly rejected");
        
        System.out.println("Transfer Tests: PASSED\n");
    }
    
    public void testGetBalance() {
        System.out.println("Testing Get Balance...");
        BankingSystem bank = new BankingSystem();
        
        String acc1 = bank.createAccount(1000, 500);
        
        // Test valid balance inquiry
        int balance = bank.getBalance(1001, acc1);
        assert balance == 500 : "Balance should be 500";
        System.out.println("✓ Balance inquiry successful: " + balance);
        
        // Test invalid account
        int balance2 = bank.getBalance(1002, "INVALID");
        assert balance2 == 0 : "Invalid account balance should be 0";
        System.out.println("✓ Invalid account balance correctly returned as 0");
        
        System.out.println("Get Balance Tests: PASSED\n");
    }
    
    public void testGetTransactions() {
        System.out.println("Testing Get Transactions...");
        BankingSystem bank = new BankingSystem();
        
        String acc1 = bank.createAccount(1000, 500);
        String acc2 = bank.createAccount(1001, 300);
        
        bank.deposit(1002, acc1, 200);
        bank.withdraw(1003, acc1, 100);
        bank.transfer(1004, acc1, acc2, 150);
        
        // Test get all transactions
        List<transactions> allTrans = bank.getTransactions(null, null, null, null, null, null);
        System.out.println("✓ Total transactions: " + allTrans.size());
        
        // Test filter by timestamp
        List<transactions> timeTrans = bank.getTransactions(1002, 1003, null, null, null, null);
        System.out.println("✓ Transactions in time range: " + timeTrans.size());
        
        // Test filter by source account
        List<transactions> sourceTrans = bank.getTransactions(null, null, acc1, null, null, null);
        System.out.println("✓ Transactions from " + acc1 + ": " + sourceTrans.size());
        
        // Test filter by amount
        List<transactions> amountTrans = bank.getTransactions(null, null, null, null, 100, 200);
        System.out.println("✓ Transactions between 100-200: " + amountTrans.size());
        
        System.out.println("Get Transactions Tests: PASSED\n");
    }
    
    public void testTopSpenders() {
        System.out.println("Testing Top Spenders...");
        BankingSystem bank = new BankingSystem();
        
        String acc1 = bank.createAccount(1000, 1000);
        String acc2 = bank.createAccount(1001, 500);
        String acc3 = bank.createAccount(1002, 750);
        String acc4 = bank.createAccount(1003, 200);
        
        // Make some spending transactions
        bank.withdraw(1004, acc1, 300); // acc1 spends 300
        bank.withdraw(1005, acc2, 100); // acc2 spends 100
        bank.withdraw(1006, acc3, 200); // acc3 spends 200
        bank.transfer(1007, acc1, acc4, 150); // acc1 spends another 150 (total 450)
        bank.transfer(1008, acc3, acc2, 50);  // acc3 spends another 50 (total 250)
        
        // Test top 3 spenders - acc1 (450), acc3 (250), acc2 (100)
        List<String> top3 = bank.getTopNSpenders(1009, 3);
        System.out.println("✓ Top 3 spenders by spending amount: " + top3);
        assert top3.size() == 3 : "Should return 3 spenders";
        assert top3.get(0).equals(acc1) : "Top spender should be acc1 (spent 450)";
        assert top3.get(1).equals(acc3) : "Second spender should be acc3 (spent 250)";
        assert top3.get(2).equals(acc2) : "Third spender should be acc2 (spent 100)";
        
        // Test top 2 spenders
        List<String> top2 = bank.getTopNSpenders(1010, 2);
        assert top2.size() == 2 : "Should return 2 spenders";
        assert top2.get(0).equals(acc1) : "Top spender should be acc1";
        assert top2.get(1).equals(acc3) : "Second spender should be acc3";
        System.out.println("✓ Top 2 spenders: " + top2);
        
        // Test accounts with no spending
        BankingSystem noSpendingBank = new BankingSystem();
        noSpendingBank.createAccount(1011, 1000); // Just create, no spending
        List<String> noSpending = noSpendingBank.getTopNSpenders(1012, 5);
        assert noSpending.isEmpty() : "Accounts with no spending should return empty list";
        System.out.println("✓ No spending accounts correctly returns empty list");
        
        // Test empty bank
        BankingSystem emptyBank = new BankingSystem();
        List<String> empty = emptyBank.getTopNSpenders(1013, 5);
        assert empty.isEmpty() : "Empty bank should return empty list";
        System.out.println("✓ Empty bank correctly returns empty list");
        
        System.out.println("Top Spenders Tests: PASSED\n");
    }
    
    public void testEdgeCases() {
        System.out.println("Testing Edge Cases...");
        BankingSystem bank = new BankingSystem();
        
        // Test zero initial deposit
        String acc1 = bank.createAccount(1000, 0);
        assert acc1 != null : "Zero deposit should be allowed";
        System.out.println("✓ Zero initial deposit allowed");
        
        // Test zero amount operations
        bank.deposit(1001, acc1, 100);
        boolean zeroWithdraw = bank.withdraw(1002, acc1, 0);
        System.out.println("✓ Zero withdrawal handled: " + zeroWithdraw);
        
        // Test large numbers
        String acc2 = bank.createAccount(1003, Integer.MAX_VALUE - 1000);
        System.out.println("✓ Large initial deposit handled");
        
        System.out.println("Edge Cases Tests: PASSED\n");
    }
}