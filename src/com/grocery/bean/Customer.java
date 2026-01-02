package com.grocery.bean;

public class Customer {

	private String customerID;
	private String fullName;
	private String mobile;
	private String address;
	private String preferredSlot;

	public Customer() {
		super();
	}

	public Customer(String customerID, String fullName, String mobile, String address, String preferredSlot) {
		super();
		this.customerID = customerID;
		this.fullName = fullName;
		this.mobile = mobile;
		this.address = address;
		this.preferredSlot = preferredSlot;
	}

	public String getCustomerID() {
		return customerID;
	}

	public void setCustomerID(String customerID) {
		this.customerID = customerID;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPreferredSlot() {
		return preferredSlot;
	}

	public void setPreferredSlot(String preferredSlot) {
		this.preferredSlot = preferredSlot;
	}

	@Override
	public String toString() {
		return "Customer [customerID=" + customerID + ", fullName=" + fullName + ", mobile=" + mobile + ", address="
				+ address + ", preferredSlot=" + preferredSlot + "]";
	}

}
