package com.navneet.ecommerce.model;

import com.navneet.ecommerce.serivce.CustomerService;

public class Customer {

	private int customerId;
	private String name;
	private boolean adminStatus = false;
	private boolean logginStatus = false;

	private String email;
	private String mobile;
	private String address;
	private CustomerService customerService;

	public Customer(int customerId, String name, String email, String mobile, String address) {

		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
		this.customerService = new CustomerService(this);
	}

	@Override
	public String toString() {
		return "********customerId=" + customerId + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", address="
				+ address;
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public CustomerService getCustomerService() {
		return customerService;
	}

	public boolean isLogginStatus() {
		return logginStatus;
	}

	public void setLogginStatus(boolean logginStatus) {
		this.logginStatus = logginStatus;
	}

	public String getName() {
		return name;
	}
	 public void setName(String name) {
			this.name = name;
		}
	public boolean isAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(boolean adminStatus) {
		this.adminStatus = adminStatus;
	}
}
