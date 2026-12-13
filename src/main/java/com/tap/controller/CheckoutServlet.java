
package com.tap.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.dao.MenuDAO;
import com.tap.dao.OrderTableDAO;
import com.tap.dao.OrderItemIdDAO;

import com.tap.daoImpl.MenuDAOImpl;
import com.tap.daoImpl.OrderTableDAOImpl;
import com.tap.daoImpl.OrderItemIdDAOImpl;

import com.tap.model.Menu;
import com.tap.model.OrderTable;
import com.tap.model.OrderItem;

import com.tap.utility.DBconnection;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MenuDAO menuDAO = new MenuDAOImpl();
    private OrderTableDAO orderDAO = new OrderTableDAOImpl();
    private OrderItemIdDAO orderItemDAO = new OrderItemIdDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        try {

            int userId = ((Number) session.getAttribute("userId")).intValue();

            // Get customer details
            String customerName = request.getParameter("customerName");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String city = request.getParameter("city");
            String state = request.getParameter("state");
            String pincode = request.getParameter("pincode");
            String paymentMethod = request.getParameter("payment");

            // Get cart details
            String[] menuIds = request.getParameterValues("menuId");
            String[] quantities = request.getParameterValues("quantity");

            // Validate customer details
            if (customerName == null || customerName.trim().isEmpty()
                    || customerName.trim().length() > 100
                    || phone == null || !phone.trim().matches("[0-9]{10}")
                    || address == null || address.trim().isEmpty()
                    || address.trim().length() > 255
                    || city == null || city.trim().isEmpty()
                    || city.trim().length() > 100
                    || state == null || state.trim().isEmpty()
                    || state.trim().length() > 100
                    || pincode == null || !pincode.trim().matches("[0-9]{6}")) {

                throw new IllegalArgumentException(
                        "Please enter valid delivery details.");
            }

            if (!"COD".equals(paymentMethod) && !"UPI".equals(paymentMethod)) {
                throw new IllegalArgumentException("Invalid payment method.");
            }

            // Validate cart
            if (menuIds == null || quantities == null
                    || menuIds.length == 0
                    || menuIds.length != quantities.length
                    || menuIds.length > 50) {

                throw new IllegalArgumentException(
                        "Your cart is empty or invalid.");
            }

            int[] menuIdArray = new int[menuIds.length];
            int[] quantityArray = new int[quantities.length];

            for (int i = 0; i < menuIds.length; i++) {

                menuIdArray[i] = Integer.parseInt(menuIds[i]);
                quantityArray[i] = Integer.parseInt(quantities[i]);

                if (menuIdArray[i] <= 0 || quantityArray[i] <= 0
                        || quantityArray[i] > 99) {

                    throw new IllegalArgumentException(
                            "Invalid cart quantity or menu item.");
                }

                // Prevent duplicate menu IDs
                for (int j = 0; j < i; j++) {
                    if (menuIdArray[i] == menuIdArray[j]) {
                        throw new IllegalArgumentException(
                                "Duplicate cart items found.");
                    }
                }
            }

            Connection con = null;
            boolean orderCommitted = false;

            try {

                con = DBconnection.getConnection();
                con.setAutoCommit(false);

                // Fetch actual menu details from database
                Menu[] menus = new Menu[menuIdArray.length];

                int restaurantId = -1;
                long subtotal = 0;

                for (int i = 0; i < menuIdArray.length; i++) {

                    menus[i] = menuDAO.getMenu(con, menuIdArray[i]);

                    if (menus[i] == null || !menus[i].isAvailable()) {
                        throw new SQLException(
                                "A selected menu item is unavailable.");
                    }

                    if (restaurantId == -1) {
                        restaurantId = menus[i].getR_id();
                    } else if (restaurantId != menus[i].getR_id()) {
                        throw new IllegalArgumentException(
                                "Please order items from one restaurant at a time.");
                    }

                    long itemTotal = Math.round(
                            menus[i].getPrice() * quantityArray[i]);

                    subtotal += itemTotal;
                }

                // Calculate bill on the server
                long deliveryFee = 30;
                long taxes = Math.round(subtotal * 0.05);
                long totalAmount = subtotal + deliveryFee + taxes;

                // Create order
                OrderTable order = new OrderTable();

                order.setUserId(userId);
                order.setR_id(restaurantId);
                order.setOrderDate(
                        new Timestamp(System.currentTimeMillis()));
                order.setTotalAmount(totalAmount);
                order.setStatus("preparing");
                order.setPaymentMethod(paymentMethod);

                // Save customer and delivery address snapshot
                order.setCustomerName(customerName.trim());
                order.setPhone(phone.trim());
                order.setDeliveryAddress(address.trim());
                order.setCity(city.trim());
                order.setState(state.trim());
                order.setPincode(pincode.trim());

                // Insert order and get generated order ID
                int orderId = orderDAO.addOrder(con, order);

                // Insert order items
                for (int i = 0; i < menus.length; i++) {

                    double itemTotal = menus[i].getPrice()
                            * quantityArray[i];

                    OrderItem orderItem = new OrderItem(
                            orderId,
                            quantityArray[i],
                            itemTotal,
                            menus[i].getM_id()
                    );

                    orderItemDAO.addOrderItem(con, orderItem);
                }

                // Commit only after all inserts succeed
                con.commit();
                orderCommitted = true;

                response.sendRedirect(
                        request.getContextPath()
                        + "/order-success?orderId=" + orderId
                );

            } catch (Exception e) {

                if (con != null && !orderCommitted) {
                    try {
                        con.rollback();
                    } catch (SQLException rollbackError) {
                        rollbackError.printStackTrace();
                    }
                }

                throw e;

            } finally {

                if (con != null) {
                    try {
                        con.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("checkoutError", e.getMessage());

            request.getRequestDispatcher("/checkout.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "checkoutError",
                    "Unable to place your order. Please try again."
            );

            request.getRequestDispatcher("/checkout.jsp")
                   .forward(request, response);
        }
    }
}
