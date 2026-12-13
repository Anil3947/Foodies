
package com.tap.utility;

public class PasswordTest {

    public static void main(String[] args) {

        String password = "Foodies@123";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        System.out.println("Original Password: " + password);
        System.out.println("Hashed Password: " + hashedPassword);

        boolean result =
                PasswordUtil.checkPassword(password, hashedPassword);

        System.out.println("Password Match: " + result);

        boolean wrongPassword =
                PasswordUtil.checkPassword("WrongPassword", hashedPassword);

        System.out.println("Wrong Password Match: " + wrongPassword);
    }
}
