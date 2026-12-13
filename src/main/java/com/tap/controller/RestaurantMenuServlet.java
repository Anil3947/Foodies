
package com.tap.controller;

import java.io.IOException;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.dao.RestaurantDAO;
import com.tap.daoImpl.MenuDAOImpl;
import com.tap.daoImpl.RestaurantDAOImpl;
import com.tap.model.Menu;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant-menu")
public class RestaurantMenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RestaurantDAO restaurantDAO;
    private MenuDAO menuDAO;

    @Override
    public void init() {
        restaurantDAO = new RestaurantDAOImpl();
        menuDAO = new MenuDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int r_id = Integer.parseInt(
                request.getParameter("restaurant")
            );

            if (r_id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            Restaurant restaurant = restaurantDAO.getRestaurant(r_id);

            if (restaurant == null || !restaurant.isActive()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Restaurant not found.");
                return;
            }

            List<Menu> menus = menuDAO.getMenusByRestaurant(r_id);

            request.setAttribute("restaurant", restaurant);
            request.setAttribute("menus", menus);

            request.getRequestDispatcher("/WEB-INF/menu.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid restaurant ID.");
        }
    }
}
