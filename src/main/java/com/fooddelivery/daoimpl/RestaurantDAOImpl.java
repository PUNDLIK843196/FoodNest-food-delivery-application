package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.dao.RestaurantDAO;
import com.fooddelivery.model.Restaurant;
import com.fooddelivery.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO restaurants(owner_id,name,cuisine_type,description,address,rating,delivery_time,image_path,is_active) VALUES(?,?,?,?,?,?,?,?,?)";

    private static final String GET_BY_ID_QUERY =
            "SELECT * FROM restaurants WHERE restaurant_id=?";

    private static final String GET_ALL_QUERY =
            "SELECT * FROM restaurants";

    private static final String UPDATE_QUERY =
            "UPDATE restaurants SET owner_id=?, name=?, cuisine_type=?, description=?, address=?, rating=?, delivery_time=?, image_path=?, is_active=? WHERE restaurant_id=?";

    private static final String DELETE_QUERY =
            "DELETE FROM restaurants WHERE restaurant_id=?";
    
    private static final String SEARCH_QUERY =
    		"SELECT * FROM restaurants WHERE name LIKE ? OR cuisine_type LIKE ?";

    @Override
    public int addRestaurant(Restaurant restaurant) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, restaurant.getOwnerId());
            pstmt.setString(2, restaurant.getName());
            pstmt.setString(3, restaurant.getCuisineType());
            pstmt.setString(4, restaurant.getDescription());
            pstmt.setString(5, restaurant.getAddress());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setInt(7, restaurant.getDeliveryTime());
            pstmt.setString(8, restaurant.getImagePath());
            pstmt.setBoolean(9, restaurant.isActive());

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public Restaurant getRestaurantById(int restaurantId) {

        Restaurant restaurant = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(GET_BY_ID_QUERY)) {

            pstmt.setInt(1, restaurantId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setOwnerId(rs.getInt("owner_id"));
                restaurant.setName(rs.getString("name"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setDescription(rs.getString("description"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setDeliveryTime(rs.getInt("delivery_time"));
                restaurant.setImagePath(rs.getString("image_path"));
                restaurant.setActive(rs.getBoolean("is_active"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(GET_ALL_QUERY)) {

            while (rs.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setOwnerId(rs.getInt("owner_id"));
                restaurant.setName(rs.getString("name"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setDescription(rs.getString("description"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setDeliveryTime(rs.getInt("delivery_time"));
                restaurant.setImagePath(rs.getString("image_path"));
                restaurant.setActive(rs.getBoolean("is_active"));

                restaurants.add(restaurant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurants;
    }
    

    @Override
    public int updateRestaurant(Restaurant restaurant) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY)) {

            pstmt.setInt(1, restaurant.getOwnerId());
            pstmt.setString(2, restaurant.getName());
            pstmt.setString(3, restaurant.getCuisineType());
            pstmt.setString(4, restaurant.getDescription());
            pstmt.setString(5, restaurant.getAddress());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setInt(7, restaurant.getDeliveryTime());
            pstmt.setString(8, restaurant.getImagePath());
            pstmt.setBoolean(9, restaurant.isActive());
            pstmt.setInt(10, restaurant.getRestaurantId());

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int deleteRestaurant(int restaurantId) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, restaurantId);

            result = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    
    @Override
    public List<Restaurant> searchRestaurants(String keyword) {

        List<Restaurant> restaurants = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(SEARCH_QUERY)) {

            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setOwnerId(rs.getInt("owner_id"));
                restaurant.setName(rs.getString("name"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setDescription(rs.getString("description"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setDeliveryTime(rs.getInt("delivery_time"));
                restaurant.setImagePath(rs.getString("image_path"));
                restaurant.setActive(rs.getBoolean("is_active"));

                restaurants.add(restaurant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurants;
    }
}
