package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.Order;

public interface OrderDAO {

    int placeOrder(Order order);

    Order getOrderById(int orderId);

    List<Order> getOrdersByUserId(int userId);

    int updateOrderStatus(int orderId, String status);

    int deleteOrder(int orderId);
}