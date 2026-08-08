package com.kishor.expensetracker.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kishor.expensetracker.dto.AIInsightResponse;
import com.kishor.expensetracker.dto.CategorySummaryDTO;
import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.repository.ExpenseRepository;
import com.kishor.expensetracker.service.AIInsightService;
import com.kishor.expensetracker.service.GeminiService;

@Service
public class AIInsightServiceImpl implements AIInsightService {

    private final ExpenseRepository expenseRepository;
    private final GeminiService geminiService;

    public AIInsightServiceImpl(ExpenseRepository expenseRepository,
                                GeminiService geminiService) {
        this.expenseRepository = expenseRepository;
        this.geminiService = geminiService;
    }

    @Override
    public AIInsightResponse generateInsights(User user) {

        List<String> insights = new ArrayList<>();

        Double totalExpense = expenseRepository.getTotalExpenseAmount(user);

        if (totalExpense == null) {
            totalExpense = 0.0;
        }

        insights.add("Your total expense is ₹" + totalExpense);

        List<CategorySummaryDTO> categories =
                expenseRepository.getCategorySummary(user);

        if (categories.isEmpty()) {

            insights.add("No expenses found to generate AI insights.");

            return new AIInsightResponse(insights);
        }

        CategorySummaryDTO highest = categories.get(0);

        insights.add("Your highest spending category is "
                + highest.getCategory()
                + " (₹"
                + highest.getTotalAmount()
                + ").");

        LocalDate start = LocalDate.now().withDayOfMonth(1);

        List<Expense> monthlyExpenses =
                expenseRepository.findByUserAndDateBetween(
                        user,
                        start,
                        LocalDate.now());

        double monthExpense = monthlyExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        insights.add("This month's spending is ₹" + monthExpense);

        if (monthExpense > 10000) {
            insights.add("Your monthly spending is high. Consider reducing unnecessary expenses.");
        } else {
            insights.add("Great! Your spending is under control.");
        }

        StringBuilder prompt = new StringBuilder();

        prompt.append("""
                You are an expert personal financial advisor.

                Analyze the user's expense data and provide:

                1. Spending Summary
                2. Highest Spending Category
                3. Areas where money can be saved
                4. Personalized Budget Advice
                5. Smart Financial Tips

                Keep the response friendly, practical, and under 150 words.

                Expense Details:

                """);

        prompt.append("Total Expense: ₹")
                .append(totalExpense)
                .append("\n\n");

        for (CategorySummaryDTO category : categories) {

            prompt.append(category.getCategory())
                    .append(" : ₹")
                    .append(category.getTotalAmount())
                    .append("\n");
        }

        try {

            String aiResponse = geminiService.generateInsight(prompt.toString());

            insights.add("");
            insights.add("========== AI Financial Insight ==========");
            insights.add(aiResponse);

        } catch (Exception e) {

            insights.add("");
            insights.add("AI Insight could not be generated at the moment.");
        }

        return new AIInsightResponse(insights);
    }
}