package com.varun.banking.repository;

import com.varun.banking.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, String> {
    
    Optional<Account> findByAccountIdAndIsActiveTrue(String accountId);
    
    List<Account> findByIsActiveTrueOrderByBalanceDesc();
    
    @Query("SELECT a FROM Account a WHERE a.isActive = true AND a.balance > 0 ORDER BY a.balance DESC")
    List<Account> findTopSpenders(@Param("limit") int limit);
    
    @Query("SELECT COUNT(a) FROM Account a WHERE a.isActive = true")
    long countActiveAccounts();
}