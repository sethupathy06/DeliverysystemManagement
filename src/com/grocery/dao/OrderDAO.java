package com.grocery.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.grocery.bean.GroceryOrder;
import com.grocery.util.DButil;

public class OrderDAO {
	private static Connection con;
	private static PreparedStatement pst;

	public int generateOrderID() {
		return (int) (Math.random() * 900000) + 100000;
	}

	public boolean recordOrder(GroceryOrder order) {
		boolean inserted = false;
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Insert into Order_tbl values(?,?,?,?,?,?,?)");
			pst.setInt(1, order.getOrderID());
			pst.setString(2, order.getCustomerID());
			pst.setDate(3, order.getOrderDate());
			pst.setDate(4, order.getDeliveryDate());
			pst.setString(5, order.getDeliverySlot());
			pst.setDouble(6, order.getOrderAmount());
			pst.setString(7, order.getStatus());
			inserted = pst.executeUpdate() > 0;

		} catch (Exception e) {
			System.out.println(e);
		}
		return inserted;
	}

	public boolean updateOrderStatus(int orderID, String status) {
		boolean updated = false;
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Update Order_tbl Set Status=? Where Order_id=?");
			pst.setString(1, status);
			pst.setInt(2, orderID);
			updated = pst.executeUpdate() > 0;


		} catch (Exception e) {
			System.out.println(e);
		}
		return updated;
	}
	
	public boolean updateOrderDelivery(int orderID,Date newDeliveryDate,String newDeliverySlot) {
		boolean updated=false;
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Update Order_tbl Set Delivery_date=?,Delivery_slot=? Where Order_id=?");
			pst.setDate(1, newDeliveryDate);
			pst.setString(2, newDeliverySlot);
			pst.setInt(3, orderID);
			updated=pst.executeUpdate()>0;

		}
		catch(Exception e) {
			System.out.println(e);
		}
		return updated;
	}
	public List<GroceryOrder> findOrdersByCustomer(String customerID){
		ArrayList<GroceryOrder>ord=new ArrayList<>();
		try {
			 con = DButil.getConnection();
	         pst =con.prepareStatement("Select * from Order_tbl where Customer_id=?");
	         pst.setString(1, customerID);
	         ResultSet rs = pst.executeQuery();
	         while(rs.next()) {
	        	 GroceryOrder o=new GroceryOrder();
	        	 o.setOrderID(rs.getInt("Order_id"));
	        	 o.setCustomerID(rs.getString("Customer_id"));
	             o.setOrderDate(rs.getDate("Order_date"));
	             o.setDeliveryDate(rs.getDate("Delivery_date"));
	             o.setDeliverySlot(rs.getString("Delivery_slot"));
	             o.setOrderAmount(rs.getDouble("Order_amount"));
	             o.setStatus(rs.getString("Status"));
	             ord.add(o);
	         }

		}
		catch(Exception e) {
			System.out.println(e);
		}
		return ord;
	}
	public List<GroceryOrder> findOrdersByDeliverySlot(Date deliveryDate,String deliverySlot){
		ArrayList<GroceryOrder>ord=new ArrayList<>();
		try {
			 con = DButil.getConnection();
	         pst =con.prepareStatement("Select * from Order_tbl where Delivery_date=? AND Delivery_slot=?");
	         pst.setDate(1, deliveryDate);
	         pst.setString(2, deliverySlot);
	         ResultSet rs = pst.executeQuery();
	         while(rs.next()) {
	        	 GroceryOrder o=new GroceryOrder();
	        	 o.setOrderID(rs.getInt("Order_id"));
	        	 o.setCustomerID(rs.getString("Customer_id"));
	             o.setOrderDate(rs.getDate("Order_date"));
	             o.setDeliveryDate(rs.getDate("Delivery_date"));
	             o.setDeliverySlot(rs.getString("Delivery_slot"));
	             o.setOrderAmount(rs.getDouble("Order_amount"));
	             o.setStatus(rs.getString("Status"));
	             ord.add(o);
	         }

		}
		catch(Exception e) {
			System.out.println(e);
		}
		return ord;
	}
	
}
