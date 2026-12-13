
package com.tap.controller;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import com.tap.dao.OrderTableDAO;
import com.tap.dao.OrderItemIdDAO;
import com.tap.dao.MenuDAO;
import com.tap.dao.RestaurantDAO;

import com.tap.daoImpl.OrderTableDAOImpl;
import com.tap.daoImpl.OrderItemIdDAOImpl;
import com.tap.daoImpl.MenuDAOImpl;
import com.tap.daoImpl.RestaurantDAOImpl;

import com.tap.model.OrderTable;
import com.tap.model.OrderItem;
import com.tap.model.Menu;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderTableDAO orderDAO;
    private OrderItemIdDAO orderItemDAO;
    private MenuDAO menuDAO;
    private RestaurantDAO restaurantDAO;

    @Override
    public void init() throws ServletException {

        orderDAO = new OrderTableDAOImpl();
        orderItemDAO = new OrderItemIdDAOImpl();
        menuDAO = new MenuDAOImpl();
        restaurantDAO = new RestaurantDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<OrderTable> orders = orderDAO.getOrdersByUser(userId);

        List<List<OrderItem>> allOrderItems = new ArrayList<>();
        List<List<Menu>> allMenus = new ArrayList<>();
        List<Restaurant> restaurants = new ArrayList<>();

        for (OrderTable order : orders) {

            List<OrderItem> items =
                    orderItemDAO.getOrderItemsByOrder(order.getOrderId());

            List<Menu> menus = new ArrayList<>();

            for (OrderItem item : items) {

                Menu menu = menuDAO.getMenu(item.getM_id());

                menus.add(menu);
            }

            Restaurant restaurant =
                    restaurantDAO.getRestaurant(order.getR_id());

            allOrderItems.add(items);
            allMenus.add(menus);
            restaurants.add(restaurant);
        }

        request.setAttribute("orders", orders);
        request.setAttribute("allOrderItems", allOrderItems);
        request.setAttribute("allMenus", allMenus);
        request.setAttribute("restaurants", restaurants);

        request.getRequestDispatcher("orders.jsp")
               .forward(request, response);
    }
}
