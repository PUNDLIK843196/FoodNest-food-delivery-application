package com.fooddelivery.controller;

import java.io.IOException;

import com.fooddelivery.dao.UserDAO;
import com.fooddelivery.daoimpl.UserDAOImpl;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/user")
public class UserServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // ================= REGISTER =================

        if ("register".equals(action)) {

            User user = new User();

            user.setFullName(request.getParameter("fullName"));
            user.setUsername(request.getParameter("username"));
            user.setEmail(request.getParameter("email"));
            user.setPassword(request.getParameter("password"));
            user.setPhone(request.getParameter("phone"));
            user.setRole("CUSTOMER");

            int result = userDAO.addUser(user);

            if (result > 0) {

                response.sendRedirect(
                        request.getContextPath() + "/login");

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/register");
            }

        }

        // ================= LOGIN =================

        else if ("login".equals(action)) {

            String email = request.getParameter("email");
            String password = request.getParameter("password");

            User user = userDAO.validateUser(email, password);

            if (user != null) {

                HttpSession session = request.getSession(true);

                session.setAttribute("loggedUser", user);

                response.sendRedirect(
                        request.getContextPath() + "/home");

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/login");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("logout".equals(action)) {

            HttpSession session = request.getSession(false);

            if (session != null) {
                session.invalidate();
            }

            response.sendRedirect(
                    request.getContextPath() + "/home");
        }
    }
}