
package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.utility.DBconnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    @Override
    public void addRestaurant(Restaurant restaurant) {

        String sql = "INSERT INTO restaurant "
                + "(name, cuisineType, address, deliveryTime, rating, "
                + "isActive, imagePath) VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setString(3, restaurant.getAddress());
            pstmt.setInt(4, restaurant.getDeliveryTime());
            pstmt.setDouble(5, restaurant.getRating());
            pstmt.setBoolean(6, restaurant.isActive());
            pstmt.setString(7, restaurant.getImagePath());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }
    }

    @Override
    public Restaurant getRestaurant(int r_id) {

        String sql = "SELECT * FROM restaurant WHERE r_id=?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, r_id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return getRestaurantFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return null;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {

        String sql = "SELECT * FROM restaurant";

        List<Restaurant> restaurants = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                restaurants.add(getRestaurantFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return restaurants;
    }

    @Override
    public Restaurant updateRestaurant(Restaurant restaurant) {

        String sql = "UPDATE restaurant SET name=?, cuisineType=?, "
                + "address=?, deliveryTime=?, rating=?, isActive=?, "
                + "imagePath=? WHERE r_id=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setString(3, restaurant.getAddress());
            pstmt.setInt(4, restaurant.getDeliveryTime());
            pstmt.setDouble(5, restaurant.getRating());
            pstmt.setBoolean(6, restaurant.isActive());
            pstmt.setString(7, restaurant.getImagePath());
            pstmt.setInt(8, restaurant.getR_id());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                return restaurant;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return null;
    }

    @Override
    public void deleteRestaurant(int r_id) {

        String sql = "DELETE FROM restaurant WHERE r_id=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, r_id);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }
    }

    private Restaurant getRestaurantFromResultSet(ResultSet rs)
            throws SQLException {

        return new Restaurant(
                rs.getInt("r_id"),
                rs.getString("name"),
                rs.getString("cuisineType"),
                rs.getString("address"),
                rs.getInt("deliveryTime"),
                rs.getDouble("rating"),
                rs.getBoolean("isActive"),
                rs.getString("imagePath")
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
