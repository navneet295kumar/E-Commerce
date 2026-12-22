package com.navneet.ecommerce.repository;

import java.util.HashMap;
import java.util.Map;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.model.Customer;

public class CustomerRepos {

	private Map<Integer, Customer> cusRepos = new HashMap<>();

	public void addCustomer(Customer c) {
		cusRepos.put(c.getCustomerId(), c);

	}

	public Map<Integer, Customer> viewAll() {
		return cusRepos;
	}

	public Customer verifyUser(int id, String name) throws CustomerNotFoundException {

		Customer customer = cusRepos.get(id);
		if (cusRepos.get(id) != null && customer.getName().equals(name))
			return customer;

		else
			throw new CustomerNotFoundException("No user exist.. with that Id and name combination");

	}

}
