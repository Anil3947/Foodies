
package com.tap.dao;

import java.util.List;
import com.tap.model.User;
import java.sql.SQLException;

public interface UserDAO {

    boolean addUser(User user);

    boolean emailExists(String email) throws SQLException;

    User getUser(int id);

    User getUser(String email);

    boolean deleteUser(int id);

    User updateUser(User user);

    // Update only the user's delivery address
    boolean updateUserAddress(int userId, String address,
                              String city, String state, String pincode);

    List<User> getAllUsers();
}
