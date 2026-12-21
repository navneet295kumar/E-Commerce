package com.navneet.ecommerce.serivce;

import java.util.Map;
import java.util.Map.Entry;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.CustomerRepos;

public class CustomerService {

	private Customer customer;
	private CartService cartService;

	public CustomerService(Customer cus) {
		this.customer = cus;
		this.setCartService(new CartService(cus));
	}

	private static CustomerRepos customerRepos = new CustomerRepos();
	private static ProductService productService = new ProductService();
	private static OrderService orderService = new OrderService();

	public void addProduct(Product p) {
		if (customer.isAdminStatus() == true)
			productService.addProduct(p);
		else
			System.out.println("Not Authorized...");
	}

	public static void register(Customer customer) {
		customerRepos.addCustomer(customer);
	}

	public void viewAllCustomer() {
		if (customer.isAdminStatus() == true) {
			Map<Integer, Customer> customers = customerRepos.viewAll();

			for (Entry<Integer, Customer> entry : customers.entrySet()) {
				System.out.println(entry.getValue());
			}
		}
	}

	public static Customer doLogin(int id, String name) throws CustomerNotFoundException {
		Customer cus = customerRepos.verifyUser(id, name);
		if (cus != null) {
			System.out.println(name + " Logged in successfully");

			cus.setLogginStatus(true);
			return cus;

		} else {
			throw new CustomerNotFoundException("No customer found..");
		}
	}

	public void viewAllProduct() {
		if (customer.isLogginStatus() == true || customer.isAdminStatus() == true)
			productService.viewAll();
		else
			System.out.println("Access... Denied..doLogin");
	}

	public void viewByProductId(int id) {
		if (customer.isLogginStatus() == true)
			productService.viewById(id);
		else
			System.out.println("Access... Denied..doLogin");
	}

	public Product viewByProductName(String name) {
		Product aProduct;
		if (customer.isLogginStatus() == true || customer.isAdminStatus() == true) {
			aProduct = productService.viewByName(name);
			return aProduct;
		} else
			System.out.println("Access... Denied..doLogin");

		return null;
	}

	public void viewByCategory(String category) {
		if (customer.isLogginStatus() == true)
			productService.viewByCategory(category);
		else
			System.out.println("Access... Denied..doLogin");
	}

	public void addToCart(String name, int req_Quantity) throws InsufficientStockException  {
		if (customer.isLogginStatus() == true) {
			Product aProduct = viewByProductName(name);
			if (aProduct.getInventoryQuantity() < req_Quantity)
				throw new InsufficientStockException("Product Out of stock or trying placing with less Quantity ");
			else
				cartService.addItemToCustomerCart(aProduct, req_Quantity);
		}
		else {
			System.out.println("Access... Denied..only Log in User can add To cart");
		}
	}

	public void viewCart() {
		cartService.viewCart();
	}
      
	public void placeOrder() {
		cartService.placeOrder();

	}  
	
	public void clearCart() {
		cartService.clearcart();
	}

	public void adminViewAllOrder() {
		orderService.adminviewAllOrders();
	}

	public void viewMyOrders() {
		cartService.viewAllOrders();
	}    
	
	public void updateProduct(String pName,int price) {
		if(customer.isAdminStatus() == true) {
			productService.updateProductPrice(pName, price);
		}
	}
	public void deleteProduct(String pName) {
		if(customer.isAdminStatus() == true) {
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
