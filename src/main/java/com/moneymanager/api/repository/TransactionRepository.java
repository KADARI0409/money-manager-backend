package com.moneymanager.api.repository;

import com.moneymanager.api.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Find all transactions ordered by creation date (newest first)
    List<Transaction> findAllByOrderByCreatedAtDesc();

    // Find transactions by type (income or expense)
    List<Transaction> findByTypeOrderByCreatedAtDesc(String type);

    // Custom query to get total income
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = 'income'")
    Double getTotalIncome();

    // Custom query to get total expenses
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = 'expense'")
    Double getTotalExpenses();
}