package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.dao.CartItemDAO;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.util.DBConnection;

public class CartItemDAOImpl implements CartItemDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO cart_items(cart_id,menu_id,quantity) VALUES(?,?,?)";

    private static final String GET_BY_CART_QUERY =
            "SELECT ci.*, m.item_name, m.price, m.restaurant_id, m.image_path " +
            "FROM cart_items ci " +
            "JOIN menu m ON ci.menu_id = m.menu_id " +
            "WHERE ci.cart_id=?";

    private static final String GET_BY_ID_QUERY =
            "SELECT * FROM cart_items WHERE cart_item_id=?";

    private static final String UPDATE_QUERY =
            "UPDATE cart_items SET quantity=? WHERE cart_item_id=?";

    private static final String DELETE_QUERY =
            "DELETE FROM cart_items WHERE cart_item_id=?";

    private static final String CLEAR_CART_QUERY =
            "DELETE FROM cart_items WHERE cart_id=?";

    @Override
    public int addCartItem(CartItem cartItem) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, cartItem.getCartId());
            pstmt.setInt(2, cartItem.getMenuId());
            pstmt.setInt(3, cartItem.getQuantity());

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public List<CartItem> getCartItemsByCartId(int cartId) {

        List<CartItem> items = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(GET_BY_CART_QUERY)) {

            pstmt.setInt(1, cartId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setCartItemId(rs.getInt("cart_item_id"));
                item.setCartId(rs.getInt("cart_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setItemName(rs.getString("item_name"));
                item.setPrice(rs.getDouble("price"));
                item.setRestaurantId(rs.getInt("restaurant_id"));
                item.setImagePath(rs.getString("image_path"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }

    @Override
    public CartItem getCartItemById(int cartItemId) {

        CartItem item = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(GET_BY_ID_QUERY)) {

            pstmt.setInt(1, cartItemId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                item = new CartItem();

                item.setCartItemId(rs.getInt("cart_item_id"));
                item.setCartId(rs.getInt("cart_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setQuantity(rs.getInt("quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return item;
    }

    @Override
    public int updateCartItem(CartItem cartItem) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(UPDATE_QUERY)) {

            pstmt.setInt(1, cartItem.getQuantity());
            pstmt.setInt(2, cartItem.getCartItemId());

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int deleteCartItem(int cartItemId) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, cartItemId);

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int clearCart(int cartId) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(CLEAR_CART_QUERY)) {

            pstmt.setInt(1, cartId);

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    
    @Override
    public CartItem getCartItemByCartIdAndMenuId(int cartId, int menuId) {

        CartItem item = null;

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "SELECT * FROM cart_items WHERE cart_id=? AND menu_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, cartId);
            ps.setInt(2, menuId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                item = new CartItem();

                item.setCartItemId(
                        rs.getInt("cart_item_id"));

                item.setCartId(
                        rs.getInt("cart_id"));

                item.setMenuId(
                        rs.getInt("menu_id"));

                item.setQuantity(
                        rs.getInt("quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return item;
    }
}