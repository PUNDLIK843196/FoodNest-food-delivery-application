package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fooddelivery.dao.CartDAO;
import com.fooddelivery.model.Cart;
import com.fooddelivery.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO cart(user_id) VALUES(?)";

    private static final String GET_BY_USERID_QUERY =
            "SELECT * FROM cart WHERE user_id=?";

    private static final String GET_BY_ID_QUERY =
            "SELECT * FROM cart WHERE cart_id=?";

    private static final String UPDATE_QUERY =
            "UPDATE cart SET user_id=? WHERE cart_id=?";

    private static final String DELETE_QUERY =
            "DELETE FROM cart WHERE cart_id=?";

    @Override
    public int addCart(Cart cart) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, cart.getUserId());

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public Cart getCartByUserId(int userId) {

        Cart cart = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(GET_BY_USERID_QUERY)) {

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                cart = new Cart();

                cart.setCartId(rs.getInt("cart_id"));
                cart.setUserId(rs.getInt("user_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cart;
    }

    @Override
    public Cart getCartById(int cartId) {

        Cart cart = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(GET_BY_ID_QUERY)) {

            pstmt.setInt(1, cartId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                cart = new Cart();

                cart.setCartId(rs.getInt("cart_id"));
                cart.setUserId(rs.getInt("user_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cart;
    }

    @Override
    public int updateCart(Cart cart) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(UPDATE_QUERY)) {

            pstmt.setInt(1, cart.getUserId());
            pstmt.setInt(2, cart.getCartId());

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int deleteCart(int cartId) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt =
                     con.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, cartId);

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}
