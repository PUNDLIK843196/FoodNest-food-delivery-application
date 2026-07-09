package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.Restaurant;

public interface RestaurantDAO {

    int addRestaurant(Restaurant restaurant);

    Restaurant getRestaurantById(int restaurantId);

    List<Restaurant> getAllRestaurants();

    int updateRestaurant(Restaurant restaurant);

    int deleteRestaurant(int restaurantId);
    
    List<Restaurant> searchRestaurants(String keyword);
}
