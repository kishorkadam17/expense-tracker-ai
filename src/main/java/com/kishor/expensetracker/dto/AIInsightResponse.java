package com.kishor.expensetracker.dto;

import java.util.List;

public class AIInsightResponse {

    private List<String> insights;

    public AIInsightResponse() {
    }

    public AIInsightResponse(List<String> insights) {
        this.insights = insights;
    }

    public List<String> getInsights() {
        return insights;
    }

    public void setInsights(List<String> insights) {
        this.insights = insights;
    }
}