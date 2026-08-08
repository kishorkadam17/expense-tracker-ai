package com.kishor.expensetracker.service;

import com.kishor.expensetracker.entity.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);

    User findByEmail(String email);
}