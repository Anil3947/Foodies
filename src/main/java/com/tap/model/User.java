
package com.tap.model;

import java.sql.Timestamp;

public class User {

    private int id;

    private String name;

    private String email;

    private String password;

    private String phone;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String role;

    private Timestamp createddate;

    private Timestamp lastLoginDate;


    public User() {

    }


    public User(int id, String name, String email, String password,
                String phone, String address, String role,
                Timestamp createddate, Timestamp lastLoginDate) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.role = role;
        this.createddate = createddate;
        this.lastLoginDate = lastLoginDate;
    }


    public User(String name, String email, String password,
                String phone, String address, String role,
                Timestamp createddate, Timestamp lastLoginDate) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.role = role;
        this.createddate = createddate;
        this.lastLoginDate = lastLoginDate;
    }


    public User(String name, String email, String password,
                String phone, String address, String role) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.role = role;
    }


    // ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    // Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    // Password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    // Phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    // Address Line
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    // City
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }


    // State
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }


    // PIN Code
    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }


    // Role
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }


    // Created Date
    public Timestamp getCreateddate() {
        return createddate;
    }

    public void setCreateddate(Timestamp createddate) {
        this.createddate = createddate;
    }


    // Last Login Date
    public Timestamp getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(Timestamp lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }


    @Override
    public String toString() {

        return "User [id=" + id
                + ", name=" + name
                + ", email=" + email
                + ", phone=" + phone
                + ", address=" + address
                + ", city=" + city
                + ", state=" + state
                + ", pincode=" + pincode
                + ", role=" + role + "]";
    }

}
