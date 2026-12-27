package com.navneet.ecommerce.repository;

import java.util.Map;

import com.navneet.ecommerce.dataBase.IDataBase;
import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.model.Customer;

public class CustomerReposSerivce {

	// private Map<Integer, Customer> cusRepos = new HashMap<>();   
	
	private static IDataBase dataBase;

	public void addCustomer(Customer c) {
		dataBase.addCustomer(c);

	}

	public Map<Integer, Customer> viewAll() {
		return dataBase.viewAll();
	}

	public Customer verifyUser(int id, String name) throws CustomerNotFoundException {

	return	dataBase.verifyUser(id, name);

	}

	public static IDataBase getDataBase() {
		return dataBase;
	}

	public static void setDataBase(IDataBase dataBase) {
		CustomerReposSerivce.dataBase = dataBase;
	}

	public boolean verifyCustomerId(int customer_id) {
		return dataBase.verifyCustomerId(customer_id);
		
		
	}

	public void changePassword(int customer_Id, String _name) {
		dataBase.changePassword(customer_Id , _name);
	}

}
