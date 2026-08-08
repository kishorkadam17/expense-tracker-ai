package com.kishor.expensetracker.dto;

import java.util.List;

import com.kishor.expensetracker.entity.Expense;

public class DashboardResponse {

    private Double totalExpense;
    private Long totalTransactions;
    private Double currentMonthExpense;
    private String highestCategory;
    private List<CategorySummaryDTO> categorySummary;
    private List<Expense> recentExpenses;

    public DashboardResponse() {
    }

    public Double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(Double totalExpense) {
        this.totalExpense = totalExpense;
    }

    public Long getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(Long totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public Double getCurrentMonthExpense() {
        return currentMonthExpense;
    }

    public void setCurrentMonthExpense(Double currentMonthExpense) {
        this.currentMonthExpense = currentMonthExpense;
    }

    public String getHighestCategory() {
        return highestCategory;
    }

    public void setHighestCategory(String highestCategory) {
        this.highestCategory = highestCategory;
    }

    public List<CategorySummaryDTO> getCategorySummary() {
        return categorySummary;
    }

    public void setCategorySummary(List<CategorySummaryDTO> categorySummary) {
        this.categorySummary = categorySummary;
    }

    public List<Expense> getRecentExpenses() {
        return recentExpenses;
    }

    public void setRecentExpenses(List<Expense> recentExpenses) {
        this.recentExpenses = recentExpenses;
    }
}