package com.tap.utility;

import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.daoImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

public class RestaurantTest {

    public static void main(String[] args) {

        RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

        List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();

        if (restaurants != null && !restaurants.isEmpty()) {

            for (Restaurant r : restaurants) {
                System.out.println("ID: " + r.getR_id());
                System.out.println("Name: " + r.getName());
                System.out.println("Cuisine: " + r.getCuisineType());
                System.out.println("Delivery Time: " + r.getDeliveryTime());
                System.out.println("-------------------------");
            }

        } else {
            System.out.println("No restaurants found!");
        }
    }
}