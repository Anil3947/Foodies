
package com.tap.controller;

import java.io.IOException;
import java.util.Locale;

import com.tap.dao.UserDAO;
import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;
import com.tap.utility.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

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

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null
                || email.trim().isEmpty() || password.isEmpty()) {

            response.sendRedirect(
                request.getContextPath() + "/login.html?error=empty");
            return;
        }

        email = email.trim().toLowerCase(Locale.ROOT);

        // Find user using email
        User user = userDAO.getUser(email);

        // Verify password using BCrypt
        if (user == null ||
                !PasswordUtil.checkPassword(password, user.getPassword())) {

            response.sendRedirect(
                request.getContextPath() + "/login.html?error=invalid");
            return;
        }

        // Create authenticated session
        HttpSession session = request.getSession(true);

        request.changeSessionId();

        session.setAttribute("userId", user.getId());
        session.setAttribute("userName", user.getName());
        session.setAttribute("userEmail", user.getEmail());
        session.setAttribute("userPhone", user.getPhone());
        session.setAttribute("userRole", user.getRole());
        session.setAttribute("userAddress", user.getAddress());
        session.setAttribute("userCity", user.getCity());
        session.setAttribute("userState", user.getState());
        session.setAttribute("userPincode", user.getPincode());

        // Redirect after successful login
        response.sendRedirect(
            request.getContextPath() + "/index.html");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
            request.getContextPath() + "/login.html");
    }
}
