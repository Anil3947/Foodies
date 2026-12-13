
package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.utility.DBconnection;

public class UserDAOImpl implements UserDAO {


    @Override
    public boolean addUser(User user) {

        String sql = "INSERT INTO `user` "
                + "(name, email, password, phone, address, city, state, pincode, role, "
                + "createdDate, lastLoginDate) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getPhone());

            pstmt.setString(5, user.getAddress());
            pstmt.setString(6, user.getCity());
            pstmt.setString(7, user.getState());
            pstmt.setString(8, user.getPincode());

            pstmt.setString(9, user.getRole());

            Timestamp created = user.getCreateddate();

            pstmt.setTimestamp(10, created == null
                    ? new Timestamp(System.currentTimeMillis()) : created);

            pstmt.setTimestamp(11, user.getLastLoginDate());

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public boolean emailExists(String email) throws SQLException {

        String sql = "SELECT 1 FROM `user` WHERE email = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        }
    }


    @Override
    public User getUser(int id) {

        String sql = "SELECT * FROM `user` WHERE id=?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return getUserFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return null;
    }


    @Override
    public User getUser(String email) {

        String sql = "SELECT * FROM `user` WHERE email=?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, email);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return getUserFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return null;
    }


    @Override
    public List<User> getAllUsers() {

        String sql = "SELECT * FROM `user`";

        List<User> users = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                users.add(getUserFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return users;
    }


    @Override
    public User updateUser(User user) {

        String sql = "UPDATE `user` SET name=?, email=?, password=?, "
                + "phone=?, address=?, city=?, state=?, pincode=?, role=? "
                + "WHERE id=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getPhone());

            pstmt.setString(5, user.getAddress());
            pstmt.setString(6, user.getCity());
            pstmt.setString(7, user.getState());
            pstmt.setString(8, user.getPincode());

            pstmt.setString(9, user.getRole());
            pstmt.setInt(10, user.getId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return null;
    }


    @Override
    public boolean deleteUser(int id) {

        String sql = "DELETE FROM `user` WHERE id=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }


    private User getUserFromResultSet(ResultSet rs)
            throws SQLException {

        User user = new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("role"),
                rs.getTimestamp("createdDate"),
                rs.getTimestamp("lastLoginDate")
        );

        user.setCity(rs.getString("city"));
        user.setState(rs.getString("state"));
        user.setPincode(rs.getString("pincode"));

        return user;
    }
    
    @Override
    public boolean updateUserAddress(int userId, String address,
                                     String city, String state, String pincode) {

        String query = "UPDATE `user` SET address = ?, city = ?, "
                     + "state = ?, pincode = ? WHERE id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, address);
            ps.setString(2, city);
            ps.setString(3, state);
            ps.setString(4, pincode);
            ps.setInt(5, userId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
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
