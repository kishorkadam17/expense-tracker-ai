package com.kishor.expensetracker.service;

import com.kishor.expensetracker.dto.AIInsightResponse;
import com.kishor.expensetracker.entity.User;

public interface AIInsightService {

    AIInsightResponse generateInsights(User user);

}