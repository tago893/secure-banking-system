package com.varun.banking;

import com.varun.banking.dto.DashboardStatsDto;
import com.varun.banking.service.BankingService;
import com.varun.banking.service.DashboardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class BankingServiceIntegrationTest {

    @Autowired
    private BankingService bankingService;

    @Autowired
    private DashboardService dashboardService;

    @Test
    public void testCompleteWorkflow() {
        // Create accounts
        String acc1 = bankingService.createAccount(1000, 1000L);
        String acc2 = bankingService.createAccount(1001, 500L);
        
        assertNotNull(acc1);
        assertNotNull(acc2);
        
        // Perform transactions
        assertTrue(bankingService.deposit(1002, acc1, 200L));
        assertTrue(bankingService.withdraw(1003, acc1, 300L));
        assertTrue(bankingService.transfer(1004, acc1, acc2, 150L));
        
        // Check balances
        assertEquals(750L, bankingService.getBalance(1005, acc1)); // 1000 + 200 - 300 - 150
        assertEquals(650L, bankingService.getBalance(1006, acc2)); // 500 + 150
        
        // Test top spenders (acc1 should have spent 450: 300 withdraw + 150 transfer)
        var topSpenders = bankingService.getTopNSpenders(1007, 5);
        assertFalse(topSpenders.isEmpty());
        assertEquals(acc1, topSpenders.get(0));
        
        // Test dashboard stats
        DashboardStatsDto stats = dashboardService.getDashboardStats();
        assertNotNull(stats);
        assertTrue(stats.getTotalAccounts() >= 2);
        assertTrue(stats.getTotalTransactions() > 0);
    }
}