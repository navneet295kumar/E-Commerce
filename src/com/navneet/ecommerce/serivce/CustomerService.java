package com.navneet.ecommerce.serivce;

import java.util.Map;
import java.util.Map.Entry;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.exception.InvalidOrderIdException;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.exception.UnAuthorizedUserException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.CustomerRepos;

public class CustomerService {

	private Customer customer;
	private CartService cartService;
	private static CustomerRepos customerRepos = new CustomerRepos();
	private static ProductService productService = new ProductService();
	private static OrderService orderService = new OrderService();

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
		System.out.println(name + " Logged in successfully");
		cus.setLogginStatus(true);
		return cus;
	}

	public void viewAllProduct() throws UnAuthorizedUserException {
		if (customer.isLogginStatus() == true || customer.isAdminStatus() == true)
			productService.viewAll();
		else
			throw new UnAuthorizedUserException("Access... Denied..doLogin");

	}

	public void viewByProductId(int id) throws UnAuthorizedUserException {
		if (customer.isLogginStatus() == true)
			productService.viewById(id);
		else
			throw new UnAuthorizedUserException("Access... Denied..doLogin");

	}

	public Product viewByProductName(String name) throws UnAuthorizedUserException, ProductNotFoundException {
		Product aProduct;
		if (customer.isLogginStatus() == true || customer.isAdminStatus() == true) {
			aProduct = productService.viewByName(name);
			return aProduct;
		} else
			throw new UnAuthorizedUserException("Access... Denied..doLogin");

	}

	public void viewByCategory(String category) {
		if (customer.isLogginStatus() == true)
			productService.viewByCategory(category);
		else
			System.err.println("Access... Denied..doLogin");
	}

	public void addToCart(String name, int req_Quantity) throws InsufficientStockException, UnAuthorizedUserException, ProductNotFoundException {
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

	public void updateCartItems(int _productId, int _newQuantity) throws InsufficientStockException {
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
