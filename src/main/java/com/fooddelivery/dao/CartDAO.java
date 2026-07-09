package com.fooddelivery.dao;

import com.fooddelivery.model.Cart;

public interface CartDAO {

    int addCart(Cart cart);

    Cart getCartByUserId(int userId);

    Cart getCartById(int cartId);

    int updateCart(Cart cart);

    int deleteCart(int cartId);
}
