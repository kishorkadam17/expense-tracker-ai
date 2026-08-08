package com.kishor.expensetracker.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kishor.expensetracker.dto.CategorySummaryDTO;
import com.kishor.expensetracker.dto.DashboardResponse;
import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.repository.ExpenseRepository;
import com.kishor.expensetracker.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final ExpenseRepository expenseRepository;

    public DashboardServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public DashboardResponse getDashboard(User user) {

        DashboardResponse response = new DashboardResponse();

        // Total Expense
        response.setTotalExpense(
                expenseRepository.getTotalExpenseAmount(user));

        // Total Transactions
        response.setTotalTransactions(
                expenseRepository.countByUser(user));

        // Category Summary
        List<CategorySummaryDTO> summary =
                expenseRepository.getCategorySummary(user);

        response.setCategorySummary(summary);

        // Highest Category
        if (!summary.isEmpty()) {
            response.setHighestCategory(
                    summary.get(0).getCategory());
        } else {
            response.setHighestCategory("N/A");
        }

        // Current Month Expense
        LocalDate start = LocalDate.now().withDayOfMonth(1);
        LocalDate end = LocalDate.now();

        List<Expense> monthlyExpenses =
                expenseRepository.findByUserAndDateBetween(
                        user,
                        start,
                        end);

        double monthlyTotal = monthlyExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        response.setCurrentMonthExpense(monthlyTotal);

        // Recent Expenses
        response.setRecentExpenses(
                expenseRepository.findTop5ByUserOrderByDateDesc(user));

        return response;
    }
}