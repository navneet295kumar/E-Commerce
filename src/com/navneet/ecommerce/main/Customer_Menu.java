package com.navneet.ecommerce.main;

import java.util.Random;
import java.util.Scanner;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.exception.InvalidOTPException;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.exception.UnAuthorizedUserException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.serivce.CustomerService;

public class Customer_Menu {

	public static void start(Scanner _sc4) {
		boolean running = true;
		Customer customer = new Customer(19, "Dum", "Dummy", "Dummy", "Dummy");
		int input = 0;
		int flag = 0;
		Product product = null;
		Scanner sc = _sc4;
		while (running) {
			if (input == 0) {
				System.out.println("\n-----********CUSTOMER MENU*******------");

				System.out.println("1. Register");
				System.out.println("2. Login");
				System.out.println("3. View Products");
				System.out.println("4. Search Product");
				System.out.println("5. Add Product to Cart");
				System.out.println("6. View Cart");
				System.out.println("7. Remove Product from Cart");
				System.out.println("8. Place Order");
				System.out.println("9. View Order History");
				System.out.println("10. Cancel Order");
				System.out.println("11. Logout");
				System.out.println("12. forgot Password");
				System.out.println("\nEnter your choice :");

			}
			try {

				if (input == 0)
					input = Integer.parseInt(sc.nextLine());

				switch (input) {
				case 1:
					System.out.println("********Registering new Customer********");
					Random random = new Random();
					int cusId = random.nextInt(100);
					System.out.println("Input Customer Name ");
					String cusName = sc.nextLine();
					System.out.println("Input email");
					String email = sc.nextLine();
					System.out.println("Input mobileNo");
					String mobileNo = sc.nextLine();
					System.out.println("Input address");
					String address = sc.nextLine();
					Customer newCustomer = new Customer(cusId, cusName, email, mobileNo, address); // -> new Customer
																									// created and
																									// initialized
					CustomerService.register(newCustomer);
					System.out.println("\n" + "Customer " + newCustomer.getName()
							+ " Registered success your CustomerId : " + newCustomer.getCustomerId());
					System.out.println("Press L to continue LOGIN");
					String continueLogin = sc.nextLine();
					if (continueLogin.equalsIgnoreCase("L"))
						input = 2;
					else
						input = 0;
					break;
				case 2:
					System.out.println("*********Customer Login********");

					System.out.println("Enter Customer Id: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.println("Enter Customer Name");

					String name = sc.nextLine();
					try {
						customer = CustomerService.doLogin(id, name);
					} catch (CustomerNotFoundException e) {

						System.err.println("\n " + e.getMessage());
						System.out.println("\n Type 'E' to exist or 'L' to try again ");
						String decision = sc.nextLine();
						if (decision.equalsIgnoreCase("L"))
							break;

					}
					input = 0;

					break;
				case 3:
					customer.getCustomerService().viewAllProduct();
					input = 0;
					break;
				case 4:
					System.out.println("type any alphabet to start searching Product...");

					String pName = sc.nextLine();

					try {
						product = customer.getCustomerService().viewByProductName(pName);
						System.out.println(product);
						System.out.println("\nType C to ADD : " + product.getProductName() + " to your cart");
						String addCartTo = sc.nextLine();
						if (addCartTo.equalsIgnoreCase("C")) {
							input = 5;
							flag = 1;
						} else
							input = 0;
						break;
					} catch (ProductNotFoundException e) {
						System.err.println(e.getMessage());
						input = 0;
						// continue;
					}

				case 5:
//				
					if (flag == 0) {
						input = 4;
						break;
					}
					System.out.println("****Enter Quantity for -> " + product.getProductName());
					int quantity = Integer.parseInt(sc.nextLine());

					try {
						customer.getCustomerService().addToCart(product.getProductName(), quantity);
						flag = 0;
						System.out.println(customer.getName() + " : Item in cart added succesfully***** ");
						System.out.println("\nEnter 'V' to view CartList or 'P' to Placed Order");
						String viewCartORplaceOrder = sc.nextLine();
						if (viewCartORplaceOrder.equalsIgnoreCase("V"))
							input = 6;
						else if (viewCartORplaceOrder.equalsIgnoreCase("P"))
							input = 8;
						else {
							input = 0;
						}
					} catch (UnAuthorizedUserException | ProductNotFoundException | InsufficientStockException e) {
						System.err.println(e.getMessage());
						input = 0;
					}
					
					break;
				case 6:
					// System.out.println("*******" + customer.getName() + " item present in yor
					// cart***");
					customer.getCustomerService().viewCart();

					System.out.println(
							"\nEnter 'U' to update cartList or 'R' to remove product from cart or 'P' to placed Order ");
					String updateCartORplaceOrder = sc.nextLine();
					if (updateCartORplaceOrder.equalsIgnoreCase("U")) {
						System.out.println("Enter Product_id");
						int _productId = Integer.parseInt(sc.nextLine());
						System.out.println("Enter newQUantity for this Product");
						int _quantity = Integer.parseInt(sc.nextLine());
						try {
							customer.getCustomerService().updateCartItems(_productId, _quantity);
							System.out.println(customer.getName() + " items in your cartList has been updated..");
						} catch (InsufficientStockException | ProductNotFoundException e) {
							System.err.println(e.getMessage());
							input =0;						}
					}

					else if (updateCartORplaceOrder.equalsIgnoreCase("p"))
						input = 8;
					else if (updateCartORplaceOrder.equalsIgnoreCase("r"))
						input = 7;
					else
						input = 0;
					break;
				case 7:
					System.out.println("Removing Product from cart Enter Product_Id");
					int productId = Integer.parseInt(sc.nextLine());
					customer.getCustomerService().removeProdFromCart(productId);
					input = 0;
					break;
				case 8:
					/*
					 * Placing Order
					 */
					customer.getCustomerService().placeOrder();
					input = 0;
					break;
				case 9:
					// System.out.println("**********" + customer.getName() + " : here is all your
					// Orders******* ");
					customer.getCustomerService().viewMyOrders();
					input = 0;
					break;
				case 10:
					System.out.println("Cancel Order by Order Id");
					int orderId = Integer.parseInt(sc.nextLine());
					customer.getCustomerService().cancelOrder(orderId);
					input = 0;
					break;
				case 11:
					running = false;
					// sc4.close();
					if (customer.isLogginStatus() == true) {
						customer.setLogginStatus(false);
						System.out.println(customer.getName() + " your are logged out.....");
					} else
						System.out.println("Logged out from Customer Menu");
					return;

				case 12:
					System.out.println("\n **** Hello Customer Welcome to Reset Password page*******");
					System.out.println("Provide CustomerId");
					int custId = Integer.parseInt(sc.nextLine());
					try {
						int otp = CustomerService.forgotPassword(custId);
						System.out.println("Customer your otp for changing password is : " + otp);
						System.out.println("Enter your OTP");
						try {
							int _otp = Integer.parseInt(sc.nextLine());
							CustomerService.verifyOTP(custId, _otp);
							System.out.println("Enter New password : ");
							String password = sc.nextLine();
							CustomerService.changePassword(custId, password);
							System.out.println("Customer your password changed Successfully..");
						} catch (InvalidOTPException e) {
							System.err.println(e.getMessage());

						}
					} catch (CustomerNotFoundException e) {

						System.err.println(e.getMessage());
					}
					input = 0;
					break;

				default:
					// running = false;
					System.err.println("Invalid choice.....");
					input = 0;
					break;
				}
			} catch (NumberFormatException e) {
				System.err.println(e);
			}

		}

	}

}
