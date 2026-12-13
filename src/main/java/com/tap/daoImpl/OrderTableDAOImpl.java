
package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderTableDAO;
import com.tap.model.OrderTable;
import com.tap.utility.DBconnection;

public class OrderTableDAOImpl implements OrderTableDAO {

    @Override
    public int addOrder(OrderTable order) {

    	String sql = "INSERT INTO ordertable "
    	        + "(UserId, orderDate, totalAmount, status, paymentMethod, r_id, "
    	        + "customerName, phone, deliveryAddress, city, state, pincode) "
    	        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet keys = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, order.getUserId());

            Timestamp orderDate = order.getOrderDate();

            pstmt.setTimestamp(2, orderDate == null
                    ? new Timestamp(System.currentTimeMillis()) : orderDate);

            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setString(4, order.getStatus());
            pstmt.setString(5, order.getPaymentMethod());
            pstmt.setInt(6, order.getR_id());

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
public int addOrder(Connection con, OrderTable order) throws SQLException {

    String sql = "INSERT INTO ordertable "
            + "(UserId, orderDate, totalAmount, status, paymentMethod, r_id, "
            + "customerName, phone, deliveryAddress, city, pincode) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement pstmt = con.prepareStatement(
            sql, Statement.RETURN_GENERATED_KEYS)) {

        pstmt.setInt(1, order.getUserId());

        Timestamp orderDate = order.getOrderDate();

        pstmt.setTimestamp(2, orderDate == null
                ? new Timestamp(System.currentTimeMillis())
                : orderDate);

        pstmt.setDouble(3, order.getTotalAmount());
        pstmt.setString(4, order.getStatus());
        pstmt.setString(5, order.getPaymentMethod());
        pstmt.setInt(6, order.getR_id());

        pstmt.setString(7, order.getCustomerName());
        pstmt.setString(8, order.getPhone());
        pstmt.setString(9, order.getDeliveryAddress());
        pstmt.setString(10, order.getCity());
        pstmt.setString(11, order.getState());
        pstmt.setString(12, order.getPincode());
        
        int rows = pstmt.executeUpdate();

        if (rows > 0) {
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
    }

    throw new SQLException("Order insertion failed. Generated order ID not found.");
}


    @Override
    public OrderTable getOrder(int orderId) {

        String sql = "SELECT * FROM ordertable WHERE orderId=?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, orderId);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return getOrderFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return null;
    }

    @Override
    public List<OrderTable> getAllOrders() {

        String sql = "SELECT * FROM ordertable";

        List<OrderTable> orders = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                orders.add(getOrderFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return orders;
    }

    @Override
    public List<OrderTable> getOrdersByUser(int userId) {

        String sql = "SELECT * FROM ordertable WHERE UserId=?";

        List<OrderTable> orders = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, userId);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                orders.add(getOrderFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return orders;
    }

    @Override
    public boolean updateOrder(OrderTable order) {

        String sql = "UPDATE ordertable SET UserId=?, totalAmount=?, "
                + "status=?, paymentMethod=?, r_id=? WHERE orderId=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, order.getUserId());
            pstmt.setDouble(2, order.getTotalAmount());
            pstmt.setString(3, order.getStatus());
            pstmt.setString(4, order.getPaymentMethod());
            pstmt.setInt(5, order.getR_id());
            pstmt.setInt(6, order.getOrderId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }

    @Override
    public boolean deleteOrder(int orderId) {

        String sql = "DELETE FROM ordertable WHERE orderId=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, orderId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }


    private OrderTable getOrderFromResultSet(ResultSet rs)
            throws SQLException {

        OrderTable order = new OrderTable(
                rs.getInt("r_id"),
                rs.getInt("UserId"),
                rs.getInt("orderId"),
                rs.getTimestamp("orderDate"),
                rs.getDouble("totalAmount"),
                rs.getString("status"),
                rs.getString("paymentMethod")
        );

        order.setCustomerName(rs.getString("customerName"));
        order.setPhone(rs.getString("phone"));
        order.setDeliveryAddress(rs.getString("deliveryAddress"));
        order.setCity(rs.getString("city"));
        order.setState(rs.getString("state"));
        order.setPincode(rs.getString("pincode"));

        return order;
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
