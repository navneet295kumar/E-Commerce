package com.navneet.ecommerce.serivce;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.exception.InvalidOTPException;
import com.navneet.ecommerce.exception.InvalidOrderIdException;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.exception.UnAuthorizedUserException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.CustomerReposSerivce;

public class CustomerService {

	private Customer customer;
	private CartService cartService;
	private static CustomerReposSerivce customerReposService = new CustomerReposSerivce();
	private static ProductService productService = new ProductService();
	private static OrderService orderService = new OrderService();
	private static Map<Integer, Integer> map_Customer_Otp = new HashMap<Integer, Integer>();

	public CustomerService(Customer cus) {
		this.customer = cus;
		this.setCartService(new CartService(cus));
	}

	public void addProduct(Product p) {
		if (customer.isAdminStatus() == true)
			productService.addProduct(p);
		else
			System.err.println("Not Authorized...");
	}

	public static void register(Customer customer) {
		customerReposService.addCustomer(customer);
	}

	public void viewAllCustomer() {
		if (customer.isAdminStatus() == true) {
			Map<Integer, Customer> customers = customerReposService.viewAll();

			for (Entry<Integer, Customer> entry : customers.entrySet()) {
				System.out.println(entry.getValue());
			}
		}
	}

	public static Customer doLogin(int id, String name) throws CustomerNotFoundException {
		Customer cus = customerReposService.verifyUser(id, name);
		System.out.println(name + " Logged in successfully");
		cus.setLogginStatus(true);
		return cus;
	}

	public static int forgotPassword(int customer_id) throws CustomerNotFoundException {
		if (!customerReposService.verifyCustomerId(customer_id))
			throw new CustomerNotFoundException("Invalid Customer Id");

		else {
			int otp = new Random().nextInt(10000);
			map_Customer_Otp.put(customer_id, otp);
			return otp;
		}

	}

	public static void verifyOTP(int customer_Id, int otp) throws InvalidOTPException {
		if (!(map_Customer_Otp.get(customer_Id) == otp)) {
			throw new InvalidOTPException("Invalid Otp");
		}
	}

	public static void changePassword(int customer_Id, String _name) {

		customerReposService.changePassword(customer_Id, _name);
	}

	public void viewAllProduct() {
		productService.viewAll();

	}

	public Product viewByProductName(String name) throws ProductNotFoundException {
		return productService.viewByName(name);

	}

	public void viewByProductId(int id) throws UnAuthorizedUserException, ProductNotFoundException {
		if (customer.isLogginStatus() == true)
			productService.viewById(id);
		else
			throw new UnAuthorizedUserException("Access... Denied..doLogin");

	}

	public void viewByCategory(String category) {
		if (customer.isLogginStatus() == true)
			productService.viewByCategory(category);
		else
			System.err.println("Access... Denied..doLogin");
	}

	public void addToCart(String name, int req_Quantity)
			throws InsufficientStockException, UnAuthorizedUserException, ProductNotFoundException {
		if (customer.isLogginStatus() == true) {
			Product aProduct = viewByProductName(name);

			if (aProduct.getInventoryQuantity() < req_Quantity)
				throw new InsufficientStockException("Product Out of stock or trying placing with less Quantity ");
			else
				cartService.addItemToCustomerCart(aProduct, req_Quantity);
		} else
			throw new UnAuthorizedUserException("Access... Denied..only Log in User can add To cart");

	}

	public void viewCart() {
		try {
			cartService.viewCart();
		} catch (InsufficientStockException e) {
			System.err.println(e);
			e.printStackTrace();
		} catch (ProductNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void removeProdFromCart(int productId) {
		if (customer.isLogginStatus() == true)
			cartService.removeProductFromCart(productId);
		else {
			System.err.println("Acess.. Denied Do Login");
		}
	}

	public void updateCartItems(int _productId, int _newQuantity)
			throws InsufficientStockException, ProductNotFoundException {
		if (customer.isLogginStatus() == true)
			cartService.updateCartItems(_productId, _newQuantity);
		else
			System.err.println("Acess.. Denied Do Login");

	}

	public void placeOrder() {
		if (customer.isLogginStatus() == true)
			cartService.placeOrder();
		else
			System.err.println("Acess.. Denied Do Login");

	}

	public void cancelOrder(int orderId) {
		if (customer.isLogginStatus() == true)
			try {
				orderService.cancelOrder(orderId);
			} catch (ProductNotFoundException e) {

			} catch (InvalidOrderIdException e) {
				System.err.println(e);

			}
		else
			System.err.println("Acess.. Denied Do Login");

	}

	public void adminViewAllOrder() {
		orderService.adminviewAllOrders();
	}

	public void viewMyOrders() {
		if (customer.isLogginStatus() == true)
			cartService.viewAllOrders();
		else
			System.err.println("Acess.. Denied Do Login");

	}

	public void updateProduct(String pName, int price) throws ProductNotFoundException {
		if (customer.isAdminStatus() == true) {
			productService.updateProductPrice(pName, price);
		}
	}

	public void deleteProduct(String pName) {
		if (customer.isAdminStatus() == true) {
			productService.deleteProduct(pName);
		}
	}

	public CartService getCartService() {
		return cartService;
	}

	public void setCartService(CartService cartService) {
		this.cartService = cartService;
	}

}
