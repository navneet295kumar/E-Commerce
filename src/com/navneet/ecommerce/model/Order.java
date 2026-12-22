package com.navneet.ecommerce.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

public class Order {

 private int orderId;
private	int customerId;

private	List<CartItem> cartList;
	private double totalAmount;
	OrderStatus orderStatus;
	LocalDate orderDate;

	public Order(int customerId, List<CartItem> cartList) {

		Random random = new Random();
		this.orderId = random.nextInt(10000);
		this.customerId = customerId;
		this.cartList = cartList;
		for (CartItem item : cartList)
			this.totalAmount += item.getTotal_price();
		this.orderStatus = OrderStatus.PLACED;
		this.orderDate = LocalDate.now();

	}

	

	public int getOrderId() {
		return orderId;
	}



	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}



	public int getCustomerId() {
		return customerId;
	}



	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}



	public double getTotalAmount() {
		return totalAmount;
	}



	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}



	public OrderStatus getOrderStatus() {
		return orderStatus;
	}



	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}



	public LocalDate getOrderDate() {
		return orderDate;
	}



	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}
      
	public List<CartItem> getCartList() {
	return cartList;
}



public void setCartList(List<CartItem> cartList) {
	this.cartList = cartList;
}


	@Override
	public String toString() {
		return "\n" + "********orderId=" + orderId + " " + "customerId=" + customerId + ", cartList=" + cartList + ", totalAmount="
				+ totalAmount + ", orderStatus=" + orderStatus + ", orderDate=" + orderDate ;
	}     
	
	

}

enum OrderStatus {
	PLACED, CONFIRMED, SHIPPED, DELIVERED, CANCELLED

}
