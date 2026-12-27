package com.navneet.ecommerce.dataBase;

import java.util.Map;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.model.Customer;

public interface IDataBase {    
	
	 void addCustomer(Customer c);   
	 Map<Integer, Customer> viewAll();
	 Customer verifyUser(int id, String name) throws CustomerNotFoundException;
	 public boolean verifyCustomerId(int customerId);
	 void changePassword(int customer_Id, String _name);

}
