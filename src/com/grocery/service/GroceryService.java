package com.grocery.service;

import java.sql.Connection;
import java.sql.Date;
import java.util.List;

import com.grocery.bean.Customer;
import com.grocery.bean.GroceryOrder;
import com.grocery.dao.CustomerDAO;
import com.grocery.dao.OrderDAO;
import com.grocery.util.ActiveOrderException;
import com.grocery.util.DButil;
import com.grocery.util.DeliverySlotFullException;
import com.grocery.util.ValidationException;

public class GroceryService {
	CustomerDAO cdao = new CustomerDAO();
	OrderDAO odao = new OrderDAO();

	public Customer viewCustomerDetails(String customerID) throws ValidationException {

		if (customerID == null || customerID.isEmpty()) {
			throw new ValidationException();
		}

		return cdao.findCustomer(customerID);
	}

	public List<Customer> viewAllCustomers() {
		return cdao.viewAllCustomers();
	}

	public boolean addNewCustomer(Customer customer) throws ValidationException {
		if (customer.getFullName().isEmpty() || customer.getMobile().isEmpty() || customer.getAddress().isEmpty()) {
			throw new ValidationException();
		}
		if (!customer.getPreferredSlot().equals("MORNING") && !customer.getPreferredSlot().equals("AFTERNOON")
				&& !customer.getPreferredSlot().equals("NIGHT")) {
			throw new ValidationException();
		}
		return cdao.insertCustomer(customer);

	}

	public boolean removeCustomer(String customerID) throws ValidationException, ActiveOrderException {
		if (customerID.isEmpty())
			throw new ValidationException();

		List<GroceryOrder> orders = odao.findOrdersByCustomer(customerID);

		for (GroceryOrder o : orders) {
			if (o.getStatus().equals("PENDING") || o.getStatus().equals("SCHEDULED")) {
				throw new ActiveOrderException();
			}
		}

		return cdao.deleteCustomer(customerID);
	}

	public boolean placeNewOrder(String customerID, Date orderDate, Date deliveryDate, String deliverySlot,
			double amount) throws ValidationException, DeliverySlotFullException, Exception {
		if (customerID == null || customerID.isEmpty())
			throw new ValidationException();

		if (orderDate == null || deliveryDate == null)
			throw new ValidationException();

		if (deliveryDate.before(orderDate))
			throw new ValidationException();

		if (!deliverySlot.equals("MORNING") && !deliverySlot.equals("AFTERNOON") && !deliverySlot.equals("EVENING"))
			throw new ValidationException();

		if (amount <= 0)
			throw new ValidationException();

		Customer customer = cdao.findCustomer(customerID);
		if (customer == null)
			return false;

		List<GroceryOrder> slotOrders = odao.findOrdersByDeliverySlot(deliveryDate, deliverySlot);

		if (slotOrders.size() >= 20)
			throw new DeliverySlotFullException();
		Connection con = null;
		try {
			con = DButil.getConnection();
			 con.setAutoCommit(false); 

			int orderID = odao.generateOrderID();

			GroceryOrder order = new GroceryOrder();
			order.setOrderID(orderID);
			order.setCustomerID(customerID);
			order.setOrderDate(orderDate);
			order.setDeliveryDate(deliveryDate);
			order.setDeliverySlot(deliverySlot);
			order.setOrderAmount(amount);
			order.setStatus("SCHEDULED");

			boolean result = odao.recordOrder(order);

			con.commit();
			return result;
		} catch (Exception e) {
			if (con != null) {
				con.rollback();
			}
			throw e;
		}

	}

	public boolean rescheduleDeliverySlot(int orderID, Date newDeliveryDate, String newDeliverySlot)
			throws ValidationException, DeliverySlotFullException, Exception {

		if (orderID <= 0)
			throw new ValidationException();

		if (newDeliveryDate == null)
			throw new ValidationException();

		if (!newDeliverySlot.equals("MORNING") && !newDeliverySlot.equals("AFTERNOON")
				&& !newDeliverySlot.equals("EVENING"))
			throw new ValidationException();

		List<GroceryOrder> orders = odao.findOrdersByDeliverySlot(newDeliveryDate, newDeliverySlot);

		if (orders.size() >= 20)
			throw new DeliverySlotFullException();

		Connection con = null;

		try {
			con = DButil.getConnection();
			 con.setAutoCommit(false); 

			boolean result = odao.updateOrderDelivery(orderID, newDeliveryDate, newDeliverySlot);

			con.commit();
			return result;

		} catch (Exception e) {
			if (con != null)
				con.rollback();
			throw e;
		}
	}

	public boolean cancelOrder(int orderID) throws ValidationException, Exception {

		if (orderID <= 0)
			throw new ValidationException();

		Connection con = null;

		try {
			con = DButil.getConnection();
			 con.setAutoCommit(false); 

			boolean result = odao.updateOrderStatus(orderID, "CANCELLED");

			con.commit();
			return result;

		} catch (Exception e) {
			if (con != null)
				con.rollback();
			throw e;
		}
	}

}
