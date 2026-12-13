
package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBconnection;

public class MenuDAOImpl implements MenuDAO {

    @Override
    public int addMenu(Menu menu) {

        String sql = "INSERT INTO menu "
                + "(r_id, itemName, description, price, isAvailable, imagePath) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet keys = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, menu.getR_id());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());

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
    public Menu getMenu(int m_id) {

        String sql = "SELECT * FROM menu WHERE m_id=?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, m_id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return getMenuFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return null;
    }
    
    @Override
    public Menu getMenu(Connection con, int m_id) throws SQLException {

        String sql = "SELECT * FROM menu WHERE m_id = ?";

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, m_id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    return getMenuFromResultSet(rs);
                }
            }
        }

        return null;
    }

    @Override
    public List<Menu> getAllMenus() {

        String sql = "SELECT * FROM menu";

        List<Menu> menus = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                menus.add(getMenuFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return menus;
    }

    @Override
    public List<Menu> getMenusByRestaurant(int r_id) {

        String sql = "SELECT * FROM menu WHERE r_id=?";

        List<Menu> menus = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, r_id);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                menus.add(getMenuFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, pstmt, con);
        }

        return menus;
    }

    @Override
    public boolean updateMenu(Menu menu) {

        String sql = "UPDATE menu SET r_id=?, itemName=?, description=?, "
                + "price=?, isAvailable=?, imagePath=? WHERE m_id=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, menu.getR_id());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());
            pstmt.setInt(7, menu.getM_id());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }

    @Override
    public boolean deleteMenu(int m_id) {

        String sql = "DELETE FROM menu WHERE m_id=?";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnection.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, m_id);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(null, pstmt, con);
        }

        return false;
    }

    private Menu getMenuFromResultSet(ResultSet rs)
            throws SQLException {

        return new Menu(
                rs.getInt("m_id"),
                rs.getInt("r_id"),
                rs.getString("itemName"),
                rs.getString("description"),
                rs.getDouble("price"),
                rs.getBoolean("isAvailable"),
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
