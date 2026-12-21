package com.navneet.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.navneet.ecommerce.model.Order;

public class OrderRepos {   
	
private static	List<Order> orderList = new ArrayList<Order>();

	public  void add(Order order) {
		orderList.add(order);
	}       
	
	public List<Order> allOrders(){
		return orderList;
	}

	public static Order deleteOrderById(int orderId) { 
		Order order = null;
		for(int i=0 ; i< orderList.size() ; i++) {
			if(orderList.get(i).getOrderId() == orderId) {
			 order =	orderList.get(i);
			 orderList.remove(i);
			}
			
		}  
		return order;
	}
	
	

}
