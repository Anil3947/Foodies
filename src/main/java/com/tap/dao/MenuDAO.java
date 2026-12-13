package com.tap.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.tap.model.Menu;

public interface MenuDAO {

    int addMenu(Menu menu);

    Menu getMenu(int m_id);

    Menu getMenu(Connection con, int m_id) throws SQLException;

    List<Menu> getAllMenus();

    List<Menu> getMenusByRestaurant(int r_id);

    boolean updateMenu(Menu menu);

    boolean deleteMenu(int m_id);
}