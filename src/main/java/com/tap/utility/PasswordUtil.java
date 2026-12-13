
package com.tap.utility;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // Convert plain password into a BCrypt hash
    public static String hashPassword(String password) {

        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // Verify entered password against stored hash
    public static boolean checkPassword(String password, String hashedPassword) {

        return BCrypt.checkpw(password, hashedPassword);
    }
}
