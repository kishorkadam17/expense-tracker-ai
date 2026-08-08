package com.kishor.expensetracker.service;

import com.kishor.expensetracker.dto.DashboardResponse;
import com.kishor.expensetracker.entity.User;

public interface DashboardService {

    DashboardResponse getDashboard(User user);

}