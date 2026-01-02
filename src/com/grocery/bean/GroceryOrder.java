package com.grocery.bean;

import java.sql.Date;

public class GroceryOrder {

	private int orderID;
	private String customerID;
	private Date orderDate;
	private Date deliveryDate;
	private String deliverySlot;
	private double orderAmount;
	private String status;

	public GroceryOrder() {
		super();
	}

	public GroceryOrder(int orderID, String customerID, Date orderDate, Date deliveryDate, String deliverySlot,
			double orderAmount, String status) {
		super();
		this.orderID = orderID;
		this.customerID = customerID;
		this.orderDate = orderDate;
		this.deliveryDate = deliveryDate;
		this.deliverySlot = deliverySlot;
		this.orderAmount = orderAmount;
		this.status = status;
	}

	public int getOrderID() {
		return orderID;
	}

	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}

	public String getCustomerID() {
		return customerID;
	}

	public void setCustomerID(String customerID) {
		this.customerID = customerID;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = (Date)orderDate;
	}

	public Date getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = (Date)deliveryDate;
	}

	public String getDeliverySlot() {
		return deliverySlot;
	}

	public void setDeliverySlot(String deliverySlot) {
		this.deliverySlot = deliverySlot;
	}

	public double getOrderAmount() {
		return orderAmount;
	}

	public void setOrderAmount(double orderAmount) {
		this.orderAmount = orderAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "GroceryOrder [orderID=" + orderID + ", customerID=" + customerID + ", orderDate=" + orderDate
				+ ", deliveryDate=" + deliveryDate + ", deliverySlot=" + deliverySlot + ", orderAmount=" + orderAmount
				+ ", status=" + status + "]";
	}

}
