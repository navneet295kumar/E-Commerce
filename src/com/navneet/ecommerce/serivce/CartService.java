package com.navneet.ecommerce.serivce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.CartItem;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.ProductRepos;

public class CartService {

	private Customer customer;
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
	 * before the order is placed So 
	 */
	public void addItemToCustomerCart(Product p, int quantity) {
		if (customer.isLogginStatus() == true) {
			// p.setQuantity(p.getQuantity() - quantity);it was decreasing product in
			// inventory at cart level
			for (CartItem item : cartList) {
				if (item.getProductId() == p.getProductId()) {
					item.setQuantity(item.getQuantity() + quantity);
					return;
				}
			}
			
			CartItem item = new CartItem(p.getProductId(), p.getProductName(), p.getPrice(), quantity);
			cartList.add(item);
			customerCart.put(customer.getCustomerId(), cartList);
		} else
			System.err.println("Access... denied do Login");

	}

	public void viewCart() throws InsufficientStockException, ProductNotFoundException {
		if (customer.isLogginStatus() == true) {
			System.out.println();
			System.out.println(customer.getName() + " your cart list ");
			for (Entry<Integer, List<CartItem>> entry : customerCart.entrySet()) {

				System.out.println(entry.getValue());
			}
			reVerifyCartItems();

		} else
			System.err.println("Access... denied do Login");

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

	public void updateCartItems(int _productId, int newQuantity)
			throws InsufficientStockException, ProductNotFoundException {
		Product product = null;
		for (int i = 0; i < cartList.size(); i++) {
			if (cartList.get(i).getProductId() == _productId) {
				product = productService.viewById(_productId);
				if (product.getInventoryQuantity() < newQuantity)
					throw new InsufficientStockException("Product Out of stock or trying placing with less Quantity ");
			}
			if(newQuantity == 0)
				removeProductFromCart(_productId);
			else
			product.setInventoryQuantity(newQuantity);
				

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
		if (!cartList.isEmpty())
			try {
				orderService.placeOrder(customer, cartList);
			} catch (ProductNotFoundException e) {

				System.err.println(e.getMessage());
			} catch (InsufficientStockException e) {

				System.err.println(e.getMessage());
			}
		else
			System.out.println("Your cart list is Empty...");

	}

	public void viewAllOrders() {
		orderService.viewAllOrders(this.getCustomer());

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
