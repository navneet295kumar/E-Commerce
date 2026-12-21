package com.navneet.ecommerce.serivce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.CartItem;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;

public class CartService {

	public List<CartItem> getCartList() {
		return cartList;
	}

	public void setCartList(List<CartItem> cartList) {
		this.cartList = cartList;
	}

	private Customer customer;

	private Map<Product, Integer> productInCartList = new HashMap<>();

	private List<CartItem> cartList = new ArrayList<CartItem>();
	private Map<Integer, List<CartItem>> customerCart = new HashMap<>();
	private OrderService orderService = new OrderService();

	// Customer object injecting through constructor
	public CartService(Customer c) {
		this.setCustomer(c);
	}

	/*
	 * ADD PRODUCT TO CUSTOMER CART and Earlier i was reducing product inventory
	 * quantity here in cartList , but its not a good practice to decrease inventory
	 * before the order is placed So i decided to maintain a HashMap for storing
	 * Product as key and quantity as value
	 */
	public void addItemToCustomerCart(Product p, int quantity) {
		productInCartList.put(p, quantity); // -> Hash Map
		// p.setQuantity(p.getQuantity() - quantity);
		CartItem item = new CartItem(p.getProductId(), p.getProductName(), p.getPrice(), quantity);
		cartList.add(item);
		customerCart.put(customer.getCustomerId(), cartList);

	}

	public void viewCart() {
		System.out.println();
		System.out.println(customer.getName() + " your cart list ");
		for (Entry<Integer, List<CartItem>> entry : customerCart.entrySet()) {

			System.out.println(entry.getValue());
		}
	}

	/*
	 * Method for Placing Order
	 */
	public void placeOrder()  {

		try {
			orderService.placeOrder(customer, cartList);
		} catch (ProductNotFoundException e) {
			
			System.err.println(e.getMessage());
		} catch (InsufficientStockException e) {
			
			System.err.println(e.getMessage());
		}
		

	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public void viewAllOrders() {
		orderService.viewAllOrders();

	}

	public void clearcart() {
		cartList.clear();
	}

}
