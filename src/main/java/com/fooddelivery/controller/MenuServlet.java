package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.MenuDAO;
import com.fooddelivery.daoimpl.MenuDAOImpl;
import com.fooddelivery.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

	private MenuDAO menuDAO;

	@Override
	public void init() throws ServletException {

		menuDAO = new MenuDAOImpl();
	}

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int restaurantId =
				Integer.parseInt(request.getParameter("restaurantId"));

		List<Menu> menuList =
				menuDAO.getMenuByRestaurantId(restaurantId);

		request.setAttribute("menuList", menuList);

		request.getRequestDispatcher("/WEB-INF/views/menu.jsp")
				.forward(request, response);
	}
}
