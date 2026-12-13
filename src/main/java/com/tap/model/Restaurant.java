
package com.tap.model;

public class Restaurant {

    private int r_id;
    private String name;
    private String cuisineType;
    private String address;
    private int deliveryTime;
    private double rating;
    private boolean isActive;
    private String imagePath;

    public Restaurant() {
    }

    public Restaurant(int r_id, String name, String cuisineType,
                      String address, int deliveryTime, double rating,
                      boolean isActive, String imagePath) {
        this.r_id = r_id;
        this.name = name;
        this.cuisineType = cuisineType;
        this.address = address;
        this.deliveryTime = deliveryTime;
        this.rating = rating;
        this.isActive = isActive;
        this.imagePath = imagePath;
    }

    public Restaurant(String name, String cuisineType, String address,
                      int deliveryTime, double rating,
                      boolean isActive, String imagePath) {
        this.name = name;
        this.cuisineType = cuisineType;
        this.address = address;
        this.deliveryTime = deliveryTime;
        this.rating = rating;
        this.isActive = isActive;
        this.imagePath = imagePath;
    }

    public int getR_id() {
        return r_id;
    }

    public void setR_id(int r_id) {
        this.r_id = r_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(int deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return "Restaurant [r_id=" + r_id
                + ", name=" + name
                + ", cuisineType=" + cuisineType
                + ", address=" + address
                + ", deliveryTime=" + deliveryTime
                + ", rating=" + rating
                + ", isActive=" + isActive
                + ", imagePath=" + imagePath + "]";
    }
}
