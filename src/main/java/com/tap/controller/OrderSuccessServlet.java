
package com.tap.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.dao.OrderTableDAO;
import com.tap.dao.OrderItemIdDAO;
import com.tap.dao.RestaurantDAO;

import com.tap.daoImpl.MenuDAOImpl;
import com.tap.daoImpl.OrderTableDAOImpl;
import com.tap.daoImpl.OrderItemIdDAOImpl;
import com.tap.daoImpl.RestaurantDAOImpl;

import com.tap.model.Menu;
import com.tap.model.OrderTable;
import com.tap.model.OrderItem;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/order-success")
public class OrderSuccessServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final OrderTableDAO orderDAO = new OrderTableDAOImpl();
    private final OrderItemIdDAO orderItemDAO = new OrderItemIdDAOImpl();
    private final MenuDAO menuDAO = new MenuDAOImpl();
    private final RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        try {
            int userId = (Integer) session.getAttribute("userId");

            int orderId = Integer.parseInt(request.getParameter("orderId"));

            if (orderId <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            OrderTable order = orderDAO.getOrder(orderId);

            if (order == null || order.getUserId() != userId) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            List<OrderItem> orderItems =
                    orderItemDAO.getOrderItemsByOrder(orderId);

            if (orderItems == null || orderItems.isEmpty()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            List<Menu> menus = new ArrayList<>();

            for (OrderItem item : orderItems) {
                Menu menu = menuDAO.getMenu(item.getM_id());

                if (menu == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                menus.add(menu);
            }

            Restaurant restaurant =
                    restaurantDAO.getRestaurant(order.getR_id());

            if (restaurant == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            request.setAttribute("order", order);
            request.setAttribute("orderItems", orderItems);
            request.setAttribute("menus", menus);
            request.setAttribute("restaurant", restaurant);

            request.getRequestDispatcher("/order-success.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (Exception e) {
            throw new ServletException("Unable to load order confirmation.", e);
        }
    }
}
