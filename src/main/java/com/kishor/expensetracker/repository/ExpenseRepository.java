package com.kishor.expensetracker.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kishor.expensetracker.dto.CategorySummaryDTO;
import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.entity.User;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Existing methods
    List<Expense> findByCategory(String category);

    List<Expense> findByDate(LocalDate date);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e")
    Double getTotalExpenseAmount();

    @Query("""
            SELECT new com.kishor.expensetracker.dto.CategorySummaryDTO(
                e.category,
                SUM(e.amount)
            )
            FROM Expense e
            GROUP BY e.category
            """)
    List<CategorySummaryDTO> getCategorySummary();

    // ============================
    // Multi User
    // ============================

    List<Expense> findByUser(User user);

    List<Expense> findByUserAndCategory(User user, String category);

    List<Expense> findByUserAndDate(User user, LocalDate date);

    Optional<Expense> findByIdAndUser(Long id, User user);

    @Query("""
            SELECT COALESCE(SUM(e.amount),0)
            FROM Expense e
            WHERE e.user=:user
            """)
    Double getTotalExpenseAmount(User user);

    @Query("""
            SELECT new com.kishor.expensetracker.dto.CategorySummaryDTO(
                e.category,
                SUM(e.amount)
            )
            FROM Expense e
            WHERE e.user=:user
            GROUP BY e.category
            """)
    List<CategorySummaryDTO> getCategorySummary(User user);

    // ============================
    // Dashboard
    // ============================

    Long countByUser(User user);

    List<Expense> findTop5ByUserOrderByDateDesc(User user);

    List<Expense> findByUserAndDateBetween(
            User user,
            LocalDate start,
            LocalDate end);
}