package com.tap.model;

public class Menu {
	
	private int m_id;
	private int r_id;
	private String itemName;
	private String description;
	private double price;
	private boolean isAvailable;
	private String imagePath;
	
	public Menu() {
		// TODO Auto-generated constructor stub
	}

	public Menu(int m_id, int r_id, String itemName, String description, double price, boolean isAvailable,
			String imagePath) {
		super();
		this.m_id = m_id;
		this.r_id = r_id;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.isAvailable = isAvailable;
		this.imagePath = imagePath;
	}

	public Menu(int r_id, String itemName, String description, double price, boolean isAvailable, String imagePath) {
		super();
		this.r_id = r_id;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.isAvailable = isAvailable;
		this.imagePath = imagePath;
	}

	public int getM_id() {
		return m_id;
	}

	public void setM_id(int m_id) {
		this.m_id = m_id;
	}

	public int getR_id() {
		return r_id;
	}

	public void setR_id(int r_id) {
		this.r_id = r_id;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	@Override
	public String toString() {
		return "Menu [m_id=" + m_id + ", r_id=" + r_id + ", itemName=" + itemName + ", description=" + description
				+ ", price=" + price + ", isAvailable=" + isAvailable + ", imagePath=" + imagePath + "]";
	}
	
	

}
