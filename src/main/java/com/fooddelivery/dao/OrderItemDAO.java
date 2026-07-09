package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.OrderItem;

public interface OrderItemDAO {

    int addOrderItem(OrderItem orderItem);

    List<OrderItem> getOrderItemsByOrderId(int orderId);

    int deleteOrderItemsByOrderId(int orderId);
}
