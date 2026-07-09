package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.CartItem;

public interface CartItemDAO {

    int addCartItem(CartItem cartItem);

    List<CartItem> getCartItemsByCartId(int cartId);

    CartItem getCartItemById(int cartItemId);

    int updateCartItem(CartItem cartItem);

    int deleteCartItem(int cartItemId);

    int clearCart(int cartId);
    
    CartItem getCartItemByCartIdAndMenuId(int cartId, int menuId);
}
