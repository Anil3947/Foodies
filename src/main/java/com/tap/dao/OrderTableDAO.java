package com.tap.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.tap.model.OrderTable;

public interface OrderTableDAO {

    int addOrder(OrderTable order);

    int addOrder(Connection con, OrderTable order) throws SQLException;

    OrderTable getOrder(int orderId);

    List<OrderTable> getAllOrders();

    List<OrderTable> getOrdersByUser(int userId);

    boolean updateOrder(OrderTable order);

    boolean deleteOrder(int orderId);
}