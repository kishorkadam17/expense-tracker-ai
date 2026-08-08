package com.kishor.expensetracker.service.impl;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.kishor.expensetracker.dto.BudgetStatusResponse;
import com.kishor.expensetracker.entity.Budget;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.repository.BudgetRepository;
import com.kishor.expensetracker.repository.ExpenseRepository;
import com.kishor.expensetracker.service.BudgetService;

@Service
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;
    private final ExpenseRepository expenseRepository;

    public BudgetServiceImpl(
            BudgetRepository budgetRepository,
            ExpenseRepository expenseRepository) {

        this.budgetRepository = budgetRepository;
        this.expenseRepository = expenseRepository;
    }

    @Override
    public Budget saveBudget(User user, Budget budget) {

        LocalDate now = LocalDate.now();

        budget.setUser(user);
        budget.setMonth(now.getMonthValue());
        budget.setYear(now.getYear());

        return budgetRepository.save(budget);
    }

    @Override
    public Budget getCurrentBudget(User user) {

        LocalDate now = LocalDate.now();

        return budgetRepository
                .findByUserAndMonthAndYear(
                        user,
                        now.getMonthValue(),
                        now.getYear())
                .orElse(null);
    }

    @Override
    public BudgetStatusResponse getBudgetStatus(User user) {

        Budget budget = getCurrentBudget(user);

        if (budget == null) {
            return null;
        }

        Double spent = expenseRepository.getTotalExpenseAmount(user);

        if (spent == null) {
            spent = 0.0;
        }

        Double remaining = budget.getMonthlyBudget() - spent;

        Double percentageUsed = (spent / budget.getMonthlyBudget()) * 100;

        // Round to 2 decimal places
        percentageUsed = Math.round(percentageUsed * 100.0) / 100.0;

        String status;

        if (percentageUsed >= 100) {
            status = "Budget Exceeded";
        } else if (percentageUsed >= 80) {
            status = "Budget Warning";
        } else {
            status = "Within Budget";
        }

        BudgetStatusResponse response = new BudgetStatusResponse();

        response.setBudget(budget.getMonthlyBudget());
        response.setSpent(spent);
        response.setRemaining(remaining);
        response.setPercentageUsed(percentageUsed);
        response.setStatus(status);

        return response;
    }
}