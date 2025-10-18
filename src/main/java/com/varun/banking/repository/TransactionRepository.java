package com.varun.banking.repository;

import com.varun.banking.model.Transaction;
import com.varun.banking.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByFromAccountAccountIdOrToAccountAccountId(String fromAccountId, String toAccountId);
    
    List<Transaction> findByTimestampBetween(LocalDateTime fromTimestamp, LocalDateTime toTimestamp);
    
    @Query("SELECT t FROM Transaction t WHERE " +
           "(:fromTimestamp IS NULL OR t.timestamp >= :fromTimestamp) AND " +
           "(:toTimestamp IS NULL OR t.timestamp <= :toTimestamp) AND " +
           "(:sourceAccountId IS NULL OR t.fromAccount.accountId = :sourceAccountId) AND " +
           "(:targetAccountId IS NULL OR t.toAccount.accountId = :targetAccountId) AND " +
           "(:minAmount IS NULL OR t.amount >= :minAmount) AND " +
           "(:maxAmount IS NULL OR t.amount <= :maxAmount)")
    List<Transaction> findTransactionsWithFilters(
            @Param("fromTimestamp") LocalDateTime fromTimestamp,
            @Param("toTimestamp") LocalDateTime toTimestamp,
            @Param("sourceAccountId") String sourceAccountId,
            @Param("targetAccountId") String targetAccountId,
            @Param("minAmount") Long minAmount,
            @Param("maxAmount") Long maxAmount
    );
    
    List<Transaction> findByTypeAndTimestampBetween(TransactionType type, LocalDateTime start, LocalDateTime end);
}