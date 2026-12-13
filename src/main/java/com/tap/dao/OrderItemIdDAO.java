package com.tap.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemIdDAO {

    int addOrderItem(OrderItem item);

    int addOrderItem(Connection con, OrderItem item) throws SQLException;

    OrderItem getOrderItem(int orderItemId);

    List<OrderItem> getAllOrderItems();

    List<OrderItem> getOrderItemsByOrder(int orderId);

    boolean updateOrderItem(OrderItem item);

    boolean deleteOrderItem(int orderItemId);
}