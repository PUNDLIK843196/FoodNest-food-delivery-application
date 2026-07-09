package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.RestaurantDAO;
import com.fooddelivery.daoimpl.RestaurantDAOImpl;
import com.fooddelivery.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO;

    @Override
    public void init() throws ServletException {
        restaurantDAO = new RestaurantDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        System.out.println("Restaurant User = " +
                (session != null ? session.getAttribute("loggedUser") : null));

        String keyword = request.getParameter("keyword");

        List<Restaurant> restaurants;

        if (keyword != null && !keyword.trim().isEmpty()) {

            restaurants = restaurantDAO.searchRestaurants(keyword);

        } else {

            restaurants = restaurantDAO.getAllRestaurants();
        }

        request.setAttribute("keyword", keyword);

        request.setAttribute("restaurants", restaurants);

        request.getRequestDispatcher("/WEB-INF/views/restaurants.jsp")
                .forward(request, response);
    }
}
