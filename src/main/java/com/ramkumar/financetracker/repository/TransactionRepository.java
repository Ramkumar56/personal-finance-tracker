package com.ramkumar.financetracker.repository;

import com.ramkumar.financetracker.model.Transaction;
import com.ramkumar.financetracker.model.Transaction.TransactionType;
import com.ramkumar.financetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserOrderByDateDesc(User user);

    List<Transaction> findByUserAndTypeOrderByDateDesc(User user, TransactionType type);

    List<Transaction> findByUserAndCategoryIgnoreCaseOrderByDateDesc(User user, String category);

    List<Transaction> findByUserAndDateBetweenOrderByDateDesc(User user, LocalDate startDate, LocalDate endDate);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user = :user AND t.type = :type AND YEAR(t.date) = :year AND MONTH(t.date) = :month")
    BigDecimal sumByUserAndTypeAndYearAndMonth(
        @Param("user") User user,
        @Param("type") TransactionType type,
        @Param("year") int year,
        @Param("month") int month
    );

    @Query("SELECT t FROM Transaction t WHERE t.user = :user AND YEAR(t.date) = :year AND MONTH(t.date) = :month ORDER BY t.date DESC")
    List<Transaction> findByUserAndYearAndMonth(
        @Param("user") User user,
        @Param("year") int year,
        @Param("month") int month
    );
}
