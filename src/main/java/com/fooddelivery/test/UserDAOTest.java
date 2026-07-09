package com.fooddelivery.test;

import com.fooddelivery.dao.UserDAO;
import com.fooddelivery.daoimpl.UserDAOImpl;
import com.fooddelivery.model.User;

public class UserDAOTest {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAOImpl();

        // Create User Object
        User user = new User();

        user.setFullName("Pundlik Kadapatti");
        user.setUsername("pundlik");
        user.setEmail("pundlik@gmail.com");
        user.setPassword("12345");
        user.setPhone("9876543210");
        user.setRole("CUSTOMER");

        // Insert User
        int result = userDAO.addUser(user);

        if(result > 0) {
            System.out.println("User Inserted Successfully");
        } else {
            System.out.println("User Insertion Failed");
        }

        // Fetch User By Email
        User fetchedUser =
                userDAO.getUserByEmail("pundlik@gmail.com");

        if(fetchedUser != null) {

            System.out.println("\nUser Found");

            System.out.println("ID : " +
                    fetchedUser.getUserId());

            System.out.println("Name : " +
                    fetchedUser.getFullName());

            System.out.println("Email : " +
                    fetchedUser.getEmail());

        } else {

            System.out.println("User Not Found");
        }

        // Login Validation
        User loginUser =
                userDAO.validateUser(
                        "pundlik@gmail.com",
                        "12345"
                );

        if(loginUser != null) {

            System.out.println("\nLogin Success");
            System.out.println("Welcome " +
                    loginUser.getFullName());

        } else {

            System.out.println("Invalid Credentials");
        }
    }
}