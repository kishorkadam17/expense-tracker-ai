package com.kishor.expensetracker.service;

import com.kishor.expensetracker.dto.BudgetStatusResponse;
import com.kishor.expensetracker.entity.Budget;
import com.kishor.expensetracker.entity.User;

public interface BudgetService {

    Budget saveBudget(User user, Budget budget);

    Budget getCurrentBudget(User user);

    BudgetStatusResponse getBudgetStatus(User user);
}