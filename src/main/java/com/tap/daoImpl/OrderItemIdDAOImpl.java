
package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemIdDAO;
import com.tap.model.OrderItem;
import com.tap.utility.DBconnection;

public class OrderItemIdDAOImpl implements OrderItemIdDAO {

    @Override
    public int addOrderItem(OrderItem item) {

        String sql = "INSERT INTO orderitem "
                + "(orderId, Quantity, ItemTotal, MenuId) "
                + "VALUES (?, ?, ?, ?)";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet keys = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getQuantity());
            pstmt.setDouble(3, item.getItemTotal());
            pstmt.setInt(4, item.getM_id());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                keys = pstmt.getGeneratedKeys();

                if (keys.next()) {
                    return keys.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(keys, pstmt, con);
        }

        return 0;
    }
    

@Override
public int addOrderItem(Connection con, OrderItem item) throws SQLException {

    String sql = "INSERT INTO orderitem "
            + "(orderId, Quantity, ItemTotal, MenuId) "
            + "VALUES (?, ?, ?, ?)";

    try (PreparedStatement pstmt = con.prepareStatement(
            sql, Statement.RETURN_GENERATED_KEYS)) {

        pstmt.setInt(1, item.getOrderId());
        pstmt.setInt(2, item.getQuantity());
        pstmt.setDouble(3, item.getItemTotal());
        pstmt.setInt(4, item.getM_id());

        int rows = pstmt.executeUpdate();

        if (rows > 0) {
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
    }

    throw new SQLException(
            "Order item insertion failed. Generated ID not found.");
}


    @Override
    public OrderItem getOrderItem(int orderItemId) {

        String sql = "SELECT * FROM orderitem WHERE orderItemId=?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, orderItemId);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return getOrderItemFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return null;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        String sql = "SELECT * FROM orderitem";

        List<OrderItem> items = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                items.add(getOrderItemFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return items;
    }

    @Override
    public List<OrderItem> getOrderItemsByOrder(int orderId) {

        String sql = "SELECT * FROM orderitem WHERE orderId=?";

        List<OrderItem> items = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, orderId);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                items.add(getOrderItemFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return items;
    }

    @Override
    public boolean updateOrderItem(OrderItem item) {

        String sql = "UPDATE orderitem SET orderId=?, Quantity=?, "
                + "ItemTotal=?, MenuId=? WHERE orderItemId=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, item.getOrderId());
            pstmt.setInt(2, item.getQuantity());
            pstmt.setDouble(3, item.getItemTotal());
            pstmt.setInt(4, item.getM_id());
            pstmt.setInt(5, item.getOrderItemId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }

    @Override
    public boolean deleteOrderItem(int orderItemId) {

        String sql = "DELETE FROM orderitem WHERE orderItemId=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, orderItemId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }

    private OrderItem getOrderItemFromResultSet(ResultSet rs)
            throws SQLException {

        return new OrderItem(
                rs.getInt("orderId"),
                rs.getInt("orderItemId"),
                rs.getInt("Quantity"),
                rs.getDouble("ItemTotal"),
                rs.getInt("MenuId")
        );
    }

    private void closeResources(ResultSet rs,
                                PreparedStatement pstmt,
                                Connection con) {

        try {
            if (rs != null) rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (pstmt != null) pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
