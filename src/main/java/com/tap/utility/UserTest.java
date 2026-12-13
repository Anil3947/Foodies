package com.tap.utility;

import com.tap.dao.UserDAO;
import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;
import java.util.List;

public class UserTest {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAOImpl();

//        User user = new User();

//        user.setName("Anil Test");
//        user.setEmail("aniltest@gmail.com");
//        user.setPassword("Test@123");
//        user.setPhone("9876543210");
//        user.setAddress("Hyderabad");
//        user.setRole("customer");
//
//        userDAO.addUser(user);
//
//        System.out.println("User registration test completed!");

//        User fetchedUser = userDAO.getUser("aniltest@gmail.com");
//
//        if (fetchedUser != null) {
//
//            int userId = fetchedUser.getId();
//
//            System.out.println("User ID: " + userId);
//
//            User userById = userDAO.getUser(userId);
//
//            if (userById != null) {
//                System.out.println("User retrieved by ID successfully!");
//                System.out.println("Name: " + userById.getName());
//                System.out.println("Email: " + userById.getEmail());
//            }
//        }
        System.out.println("\n----- ALL USERS -----");

        List<User> users = userDAO.getAllUsers();

        if (users != null && !users.isEmpty()) {

            for (User u : users) {
                System.out.println("ID: " + u.getId());
                System.out.println("Name: " + u.getName());
                System.out.println("Email: " + u.getEmail());
                System.out.println("--------------------");
            }

        } else {
            System.out.println("No users found!");
        }
    }
}