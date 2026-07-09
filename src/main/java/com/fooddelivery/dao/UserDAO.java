package com.fooddelivery.dao;

import java.util.List;

import com.fooddelivery.model.User;

public interface UserDAO {

    // Insert User
    int addUser(User user);

    // Get User By ID
    User getUserById(int userId);

    // Get User By Email
    User getUserByEmail(String email);

    // Get User By Username
    User getUserByUsername(String username);

    // Get All Users
    List<User> getAllUsers();

    // Update User
    int updateUser(User user);

    // Delete User
    int deleteUser(int userId);

    // Login Validation
    User validateUser(String email, String password);
}
