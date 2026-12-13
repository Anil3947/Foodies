package com.tap.model;

public class OrderItem {
	
	private int orderId;
	private int orderItemId;
	private int quantity;
	private double itemTotal;
	private int m_id;
	
	public OrderItem() {
		// TODO Auto-generated constructor stub
	}

	public OrderItem(int orderId, int orderItemId, int quantity, double itemTotal, int m_id) {
		super();
		this.orderId = orderId;
		this.orderItemId = orderItemId;
		this.quantity = quantity;
		this.itemTotal = itemTotal;
		this.m_id = m_id;
	}

	public OrderItem(int orderId, int quantity, double itemTotal, int m_id) {
		super();
		this.orderId = orderId;
		this.quantity = quantity;
		this.itemTotal = itemTotal;
		this.m_id = m_id;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getItemTotal() {
		return itemTotal;
	}

	public void setItemTotal(double itemTotal) {
		this.itemTotal = itemTotal;
	}

	public int getM_id() {
		return m_id;
	}

	public void setM_id(int m_id) {
		this.m_id = m_id;
	}

	@Override
	public String toString() {
		return "OrderItem [orderId=" + orderId + ", orderItemId=" + orderItemId + ", quantity=" + quantity
				+ ", itemTotal=" + itemTotal + ", m_id=" + m_id + "]";
	}
	
	
}
