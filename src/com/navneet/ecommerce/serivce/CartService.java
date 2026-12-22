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
import com.navneet.ecommerce.repository.ProductRepos;

public class CartService {

	private Customer customer;
	private Map<Product, Integer> productInCartList = new HashMap<>();
	private List<CartItem> cartList = new ArrayList<CartItem>();
	private Map<Integer, List<CartItem>> customerCart = new HashMap<>();
	private OrderService orderService = new OrderService();
	private static ProductService productService = new ProductService();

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
		// p.setQuantity(p.getQuantity() - quantity);it was decreasing product in
		// inventory at cart level
		CartItem item = new CartItem(p.getProductId(), p.getProductName(), p.getPrice(), quantity);
		cartList.add(item);
		customerCart.put(customer.getCustomerId(), cartList);

	}

	public void viewCart() throws InsufficientStockException, ProductNotFoundException {
		System.out.println();
		System.out.println(customer.getName() + " your cart list ");
		for (Entry<Integer, List<CartItem>> entry : customerCart.entrySet()) {

			System.out.println(entry.getValue());
		}
		reVerifyCartItems();
        
	}

	public void reVerifyCartItems() throws ProductNotFoundException {

		for (int i = 0; i < cartList.size(); i++) {
			int product_id = cartList.get(i).getProductId();
			int orderQuant = cartList.get(i).getQuantity();
			Product product = ProductRepos.getProductsbyId(product_id);
			int inventoryQuant = product.getInventoryQuantity();
			if (inventoryQuant < orderQuant)
				System.err.println("Product is out of stock  remove " + product.getProductName() + " from the cart");
		}    	
	}    
	
	public void updateCartItems(int _productId , int newQuantity) throws InsufficientStockException {
		for (int i = 0; i < cartList.size(); i++) {
		 if(cartList.get(i).getProductId() == _productId) {
			 if (productService.viewById(_productId).getInventoryQuantity() < newQuantity)
					throw new InsufficientStockException("Product Out of stock or trying placing with less Quantity ");
		 }
			 cartList.get(i).setQuantity(newQuantity);
			
		}
		
	}

	public void removeProductFromCart(int productId) {
		for (int i = 0; i < cartList.size(); i++) {
			if (cartList.get(i).getProductId() == productId)
				cartList.remove(i);
		}
	}

	/*
	 * Method for Placing Order
	 */
	public void placeOrder() {

		try {
			orderService.placeOrder(customer, cartList);
		} catch (ProductNotFoundException e) {

			System.err.println(e.getMessage());
		} catch (InsufficientStockException e) {

			System.err.println(e.getMessage());
		}

	}

	public void viewAllOrders() {
		orderService.viewAllOrders();

	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public List<CartItem> getCartList() {
		return cartList;
	}

	public void setCartList(List<CartItem> cartList) {
		this.cartList = cartList;
	}

}
