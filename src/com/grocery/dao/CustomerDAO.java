package com.grocery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.grocery.bean.Customer;
import com.grocery.util.DButil;

public class CustomerDAO {
	private static Connection con;
	private static PreparedStatement pst;

	public Customer findCustomer(String customerID) {
		Customer c1 = null;
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Select * from Customer_tbl where Customer_id=?");
			pst.setString(1, customerID);
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				c1 = new Customer();
				c1.setCustomerID(rs.getString("Customer_id"));
				c1.setFullName(rs.getString("Full_name"));
				c1.setMobile(rs.getString("Mobile"));
				c1.setAddress(rs.getString("Address"));
				c1.setPreferredSlot(rs.getString("Preferred_slot"));
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return c1;
	}

	public List<Customer> viewAllCustomers() {
		ArrayList<Customer> cust = new ArrayList<>();
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Select * from Customer_tbl");
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				Customer c1 = new Customer();
				c1.setCustomerID(rs.getString("Customer_id"));
				c1.setFullName(rs.getString("Full_name"));
				c1.setMobile(rs.getString("Mobile"));
				c1.setAddress(rs.getString("Address"));
				c1.setPreferredSlot(rs.getString("Preferred_slot"));
				cust.add(c1);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return cust;
	}

	public boolean insertCustomer(Customer customer) {
		boolean rowinserted = false;
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Insert into Customer_tbl values(?,?,?,?,?)");
			pst.setString(1, customer.getCustomerID());
			pst.setString(2, customer.getFullName());
			pst.setString(3, customer.getMobile());
			pst.setString(4, customer.getAddress());
			pst.setString(5, customer.getPreferredSlot());
			rowinserted = pst.executeUpdate() > 0;


		} catch (Exception e) {
			System.out.println(e);
		}
		return rowinserted;
	}

	public boolean deleteCustomer(String customerID) {
		boolean deleted = false;
		try {
			con = DButil.getConnection();
			pst = con.prepareStatement("Delete from Customer_tbl where Customer_id=?");
			pst.setString(1, customerID);

			deleted = pst.executeUpdate() > 0;


		} catch (Exception e) {
			System.out.println(e);
		}
		return deleted;
	}
}
