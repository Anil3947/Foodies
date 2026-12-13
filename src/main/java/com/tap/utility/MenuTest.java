package com.tap.utility;

import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.daoImpl.MenuDAOImpl;
import com.tap.model.Menu;

public class MenuTest {

    public static void main(String[] args) {

        MenuDAO menuDAO = new MenuDAOImpl();

        List<Menu> menus = menuDAO.getAllMenus();

        if (menus != null && !menus.isEmpty()) {

            for (Menu m : menus) {
                System.out.println("Menu ID: " + m.getM_id());
                System.out.println("Item: " + m.getItemName());
                System.out.println("Price: " + m.getPrice());
                System.out.println("--------------------");
            }

        } else {
            System.out.println("No menu items found!");
        }
    }
}