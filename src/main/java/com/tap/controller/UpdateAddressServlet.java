
package com.tap.controller;

import java.io.IOException;

import com.tap.dao.UserDAO;
import com.tap.daoImpl.UserDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/updateAddress")
public class UpdateAddressServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        HttpSession session = request.getSession(false);

        // Check whether the user is logged in
        if (session == null || session.getAttribute("userId") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Please login first.");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");

        // Validate address fields
        if (address == null || address.trim().isEmpty()
                || city == null || city.trim().isEmpty()
                || state == null || state.trim().isEmpty()
                || pincode == null || !pincode.trim().matches("\\d{6}")) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Please enter all address details correctly.");
            return;
        }

        address = address.trim();
        city = city.trim();
        state = state.trim();
        pincode = pincode.trim();

        boolean updated = userDAO.updateUserAddress(
                userId, address, city, state, pincode);

        if (updated) {

            // Keep the session values updated
            session.setAttribute("userAddress", address);
            session.setAttribute("userCity", city);
            session.setAttribute("userState", state);
            session.setAttribute("userPincode", pincode);

            response.getWriter().write("Address updated successfully.");

        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Unable to update address. Please try again.");
        }
    }
}
