package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.OrderDAO;
import com.fooddelivery.daoimpl.OrderDAOImpl;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myOrders")
public class MyOrdersServlet extends HttpServlet {

    private OrderDAO orderDAO;

    @Override
    public void init() {
        orderDAO = new OrderDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        System.out.println("==================================");
        System.out.println("Logged User ID : " + user.getUserId());

        List<Order> orders =
                orderDAO.getOrdersByUserId(user.getUserId());

        System.out.println("Orders Retrieved : " + orders.size());

        for (Order order : orders) {
            System.out.println(order);
        }

        System.out.println("==================================");

        request.setAttribute("orders", orders);

        request.getRequestDispatcher(
                "/WEB-INF/views/myOrders.jsp")
                .forward(request, response);
    }
}