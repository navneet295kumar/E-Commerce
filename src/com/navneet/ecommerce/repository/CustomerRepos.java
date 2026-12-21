package com.navneet.ecommerce.repository;

import java.util.HashMap;
import java.util.Map;

import com.navneet.ecommerce.model.Customer;

public class CustomerRepos {

	private Map<Integer, Customer> cusRepos = new HashMap<>();

	public void addCustomer(Customer c) {
		cusRepos.put(c.getCustomerId(), c);

	}

	public Map<Integer, Customer> viewAll() {
		return cusRepos;
	}          
	
	public Customer verifyUser(int id , String name) {
		Customer customer =   cusRepos.get(id);
		    
	
		if(customer.getName().equals(name))
			return customer;
		else 
			return null;
		
	}
	
	

}
