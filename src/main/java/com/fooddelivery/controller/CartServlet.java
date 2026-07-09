package com.fooddelivery.controller;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.CartDAO;
import com.fooddelivery.dao.CartItemDAO;
import com.fooddelivery.daoimpl.CartDAOImpl;
import com.fooddelivery.daoimpl.CartItemDAOImpl;
import com.fooddelivery.model.Cart;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;

    @Override
    public void init() throws ServletException {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession();

        User user =
                (User) session.getAttribute("loggedUser");
        
        System.out.println("Logged User = " + user);

        if (user == null) {

        	response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        if ("add".equals(action)) {

            int menuId =
                    Integer.parseInt(request.getParameter("menuId"));

            Cart cart =
                    cartDAO.getCartByUserId(user.getUserId());

            if (cart == null) {

                cart = new Cart();
                cart.setUserId(user.getUserId());

                cartDAO.addCart(cart);

                cart =
                        cartDAO.getCartByUserId(user.getUserId());
            }

            CartItem existingItem =
                    cartItemDAO.getCartItemByCartIdAndMenuId(
                            cart.getCartId(),
                            menuId);

            if (existingItem != null) {

                existingItem.setQuantity(
                        existingItem.getQuantity() + 1);

                cartItemDAO.updateCartItem(existingItem);

            } else {

                CartItem item = new CartItem();

                item.setCartId(cart.getCartId());
                item.setMenuId(menuId);
                item.setQuantity(1);

                cartItemDAO.addCartItem(item);
            }

            response.sendRedirect("cart?action=view");
        }

        else if ("view".equals(action)) {

            Cart cart =
                    cartDAO.getCartByUserId(user.getUserId());

            if (cart != null) {

                List<CartItem> cartItems =
                        cartItemDAO.getCartItemsByCartId(
                                cart.getCartId());

                request.setAttribute(
                        "cartItems", cartItems);
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/cart.jsp")
                    .forward(request, response);
        }
        
     // ================= INCREMENT =================

        else if ("increment".equals(action)) {

            int cartItemId =
                    Integer.parseInt(request.getParameter("cartItemId"));

            CartItem item =
                    cartItemDAO.getCartItemById(cartItemId);

            if(item != null){

                item.setQuantity(item.getQuantity() + 1);

                cartItemDAO.updateCartItem(item);
            }

            response.sendRedirect("cart?action=view");
        }


        // ================= DECREMENT =================

        else if ("decrement".equals(action)) {

            int cartItemId =
                    Integer.parseInt(request.getParameter("cartItemId"));

            CartItem item =
                    cartItemDAO.getCartItemById(cartItemId);

            if(item != null){

                if(item.getQuantity() > 1){

                    item.setQuantity(item.getQuantity() - 1);

                    cartItemDAO.updateCartItem(item);

                }else{

                    cartItemDAO.deleteCartItem(cartItemId);
                }
            }

            response.sendRedirect("cart?action=view");
        }

        else if ("remove".equals(action)) {

            int cartItemId =
                    Integer.parseInt(
                            request.getParameter("cartItemId"));

            cartItemDAO.deleteCartItem(cartItemId);

            response.sendRedirect("cart?action=view");
        }
    }
}