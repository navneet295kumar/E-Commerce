package com.navneet.ecommerce.dataBase;

import java.util.HashMap;
import java.util.Map;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.model.Customer;

public class MangoDBdataBase implements IDataBase{
	private static Map<Integer, Customer> cusRepos = new HashMap<>();

	@Override
	public void addCustomer(Customer c) {
		System.out.println("Adding Data to MangoDBDataBase.....");
		cusRepos.put(c.getCustomerId(), c);
	}

	@Override
	public Map<Integer, Customer> viewAll() {
		System.out.println("Reading data from MangoDBDataBase....");
		return cusRepos;
	}

	@Override
	public Customer verifyUser(int id, String name) throws CustomerNotFoundException {
		System.out.println("Verifying customer data From MangoDB.....");
		Customer customer = cusRepos.get(id);
		if (cusRepos.get(id) != null && customer.getName().equals(name))
			return customer;

		else
			throw new CustomerNotFoundException("No user exist.. with that Id and name combination");

	}

	public Map<Integer, Customer> getCusRepos() {
		return cusRepos;
	}

	public static void setCusRepos(Map<Integer, Customer> _cusRepos) {
		cusRepos = _cusRepos;
	}

	@Override
	public boolean verifyCustomerId(int customerId) {
		return cusRepos.containsKey(customerId);
	}

	@Override
	public void changePassword(int customer_Id, String _name) {
		Customer customer = cusRepos.get(customer_Id);
		customer.setName(_name);
		cusRepos.put(customer_Id, customer);
	}

}
