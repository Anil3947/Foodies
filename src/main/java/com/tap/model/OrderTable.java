
package com.tap.model;

import java.sql.Timestamp;

public class OrderTable {

    private int r_id;
    private int userId;
    private int orderId;
    private Timestamp orderDate;
    private double totalAmount;
    private String status;
    private String paymentMethod;

    // Customer and delivery details
    private String customerName;
    private String phone;
    private String deliveryAddress;
    private String city;
    private String state;
    private String pincode;

    public OrderTable() {

    }

    public OrderTable(int r_id, int userId, int orderId,
                      Timestamp orderDate, double totalAmount,
                      String status, String paymentMethod) {

        this.r_id = r_id;
        this.userId = userId;
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

    public OrderTable(int r_id, int userId, int orderId,
                      double totalAmount, String status,
                      String paymentMethod) {

        this.r_id = r_id;
        this.userId = userId;
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

    public int getR_id() {
        return r_id;
    }

    public void setR_id(int r_id) {
        this.r_id = r_id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {

        return "OrderTable [r_id=" + r_id
                + ", userId=" + userId
                + ", orderId=" + orderId
                + ", orderDate=" + orderDate
                + ", totalAmount=" + totalAmount
                + ", status=" + status
                + ", paymentMethod=" + paymentMethod
                + ", customerName=" + customerName
                + ", phone=" + phone
                + ", deliveryAddress=" + deliveryAddress
                + ", city=" + city
                + ", state=" + state
                + ", pincode=" + pincode + "]";
    }
}
