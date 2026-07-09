package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.CartDAO;
import com.fooddelivery.dao.CartItemDAO;
import com.fooddelivery.dao.MenuDAO;
import com.fooddelivery.dao.OrderDAO;
import com.fooddelivery.dao.OrderItemDAO;
import com.fooddelivery.daoimpl.CartDAOImpl;
import com.fooddelivery.daoimpl.CartItemDAOImpl;
import com.fooddelivery.daoimpl.MenuDAOImpl;
import com.fooddelivery.daoimpl.OrderDAOImpl;
import com.fooddelivery.daoimpl.OrderItemDAOImpl;
import com.fooddelivery.model.Cart;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.model.Menu;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.OrderItem;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private OrderDAO orderDAO;
    private OrderItemDAO orderItemDAO;
    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;
    private MenuDAO menuDAO;

    @Override
    public void init() {

        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();

        menuDAO = new MenuDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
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

        String addressParam =
                request.getParameter("addressId");

        if (addressParam == null ||
                addressParam.isEmpty()) {

            response.sendRedirect(
                    request.getContextPath() + "/checkout");
            return;
        }

        int addressId =
                Integer.parseInt(addressParam);

        String paymentMethod =
                request.getParameter("paymentMethod");

        if (paymentMethod == null ||
                paymentMethod.isEmpty()) {

            paymentMethod = "COD";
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

        if (cartItems == null ||
                cartItems.isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/cart?action=view");
            return;
        }

        double totalAmount = 0;

        for (CartItem item : cartItems) {

            totalAmount +=
                    item.getPrice()
                    * item.getQuantity();
        }

        Menu firstMenu =
                menuDAO.getMenuById(
                        cartItems.get(0).getMenuId());

        Order order = new Order();

        order.setUserId(user.getUserId());

        order.setRestaurantId(
                firstMenu.getRestaurantId());

        order.setAddressId(addressId);

        order.setTotalAmount(totalAmount);

        order.setStatus("PLACED");

        order.setPaymentMethod(paymentMethod);

        int orderId =
                orderDAO.placeOrder(order);

        for (CartItem item : cartItems) {

            OrderItem orderItem =
                    new OrderItem();

            orderItem.setOrderId(orderId);

            orderItem.setMenuId(item.getMenuId());

            orderItem.setQuantity(
                    item.getQuantity());

            orderItem.setItemTotal(
                    item.getPrice()
                    * item.getQuantity());

            orderItemDAO.addOrderItem(orderItem);
        }

        // Clear Cart
        cartItemDAO.clearCart(cart.getCartId());

        // Redirect to My Orders
        request.setAttribute("orderId", orderId);

        request.setAttribute("totalAmount", totalAmount);

        request.getRequestDispatcher(
                "/WEB-INF/views/orderSuccess.jsp")
                .forward(request, response);
    }
}
