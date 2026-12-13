
package com.tap.controller;

import java.io.IOException;
import java.util.Locale;
import java.sql.SQLException;

import com.tap.dao.UserDAO;
import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;
import com.tap.utility.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");


        // Check required fields
        if (name == null || email == null || phone == null
                || password == null || confirmPassword == null
                || name.trim().isEmpty() || email.trim().isEmpty()
                || phone.trim().isEmpty() || password.isEmpty()
                || confirmPassword.isEmpty()) {

            response.sendError(400, "All fields are required.");
            return;
        }


        name = name.trim();
        email = email.trim().toLowerCase(Locale.ROOT);
        phone = phone.trim();


        // Validate email
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            response.sendError(400, "Please enter a valid email.");
            return;
        }


        // Validate phone
        if (!phone.matches("[0-9]{10}")) {

            response.sendError(400, "Enter a valid 10-digit phone number.");
            return;
        }


        // Validate password
        if (password.length() < 8) {

            response.sendError(400, "Password must contain at least 8 characters.");
            return;
        }


        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            response.sendError(400, "Passwords do not match.");
            return;
        }


        // Check whether email already exists
        try {

            if (userDAO.emailExists(email)) {

                response.sendError(409, "Email is already registered.");
                return;
            }

        } catch (SQLException e) {

            throw new ServletException("Unable to check registered email.", e);
        }


        // Hash password
        String hashedPassword = PasswordUtil.hashPassword(password);


        // Create User object
        // Address will be added later from My Account or Checkout.
        User user = new User(
                name,
                email,
                hashedPassword,
                phone,
                "",
                "customer"
        );


        // Insert user into database
        boolean inserted = userDAO.addUser(user);

        if (inserted) {

            response.sendRedirect(
                    request.getContextPath() + "/login.html?registered=true"
            );

        } else {

            response.sendError(
                    500, "Registration failed. Please try again."
            );
        }
    }


    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
                request.getContextPath() + "/register.html"
        );
    }
}
