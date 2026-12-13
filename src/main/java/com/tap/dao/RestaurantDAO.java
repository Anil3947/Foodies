package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDAO {
	
	void addRestaurant(Restaurant res);
	
	Restaurant updateRestaurant(Restaurant res);
	
	void deleteRestaurant(int r_id);
	
	Restaurant getRestaurant(int r_id);
	
	List<Restaurant> getAllRestaurants();

}
