package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.AddressDAO;
import com.fooddelivery.dao.CartDAO;
import com.fooddelivery.dao.CartItemDAO;
import com.fooddelivery.daoimpl.AddressDAOImpl;
import com.fooddelivery.daoimpl.CartDAOImpl;
import com.fooddelivery.daoimpl.CartItemDAOImpl;
import com.fooddelivery.model.Address;
import com.fooddelivery.model.Cart;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private AddressDAO addressDAO;
    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;

    @Override
    public void init() {

        addressDAO = new AddressDAOImpl();
        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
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

        User user =
                (User) session.getAttribute("loggedUser");

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        Cart cart =
                cartDAO.getCartByUserId(
                        user.getUserId());

        if (cart == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/cart?action=view");
            return;
        }

        List<CartItem> cartItems =
                cartItemDAO.getCartItemsByCartId(
                        cart.getCartId());

        if (cartItems == null || cartItems.isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/cart?action=view");
            return;
        }

        // Load all addresses
        List<Address> addresses =
                addressDAO.getAddressesByUserId(
                        user.getUserId());

        // Load default address
        Address defaultAddress =
                addressDAO.getDefaultAddress(
                        user.getUserId());

        // If no default address, use first address
        if (defaultAddress == null &&
                addresses != null &&
                !addresses.isEmpty()) {

            defaultAddress = addresses.get(0);
        }

        double totalAmount = 0;

        for (CartItem item : cartItems) {

            totalAmount +=
                    item.getPrice()
                    * item.getQuantity();
        }

        request.setAttribute(
                "cartItems",
                cartItems);

        request.setAttribute(
                "addresses",
                addresses);

        request.setAttribute(
                "defaultAddress",
                defaultAddress);

        request.setAttribute(
                "totalAmount",
                totalAmount);

        request.getRequestDispatcher(
                "/WEB-INF/views/checkout.jsp")
                .forward(request, response);
    }
}