package com.navneet.ecommerce.main;

import java.util.Random;
import java.util.Scanner;

import javax.naming.InsufficientResourcesException;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.serivce.CustomerService;

public class Customer_Menu {   
	
	public static void start() {   
		boolean running = true;
		Customer customer = new Customer(19, "Dum", "Dummy", "Dummy", "Dummy");
		while (running) {
			System.out.println("\n-----********CUSTOMER MENU*******------");
			System.out.println("1. Register");
			System.out.println("2. Login");
			System.out.println("3. View Products");
			System.out.println("4. Search Product");
			System.out.println("5. Add Product to Cart");
			System.out.println("6. View Cart");
			System.out.println("7. Remove Product from Cart");
			System.out.println("8. Place Order");
			System.out.println("9. View My Orders");
			System.out.println("10. Cancel Order");
			System.out.println("11. Logout");
			Scanner sc4 = new Scanner(System.in);
			int input = Integer.parseInt(sc4.nextLine());
			
			switch (input) {

			case 1:
				System.out.println("********Registering new Customer********");
				Random random = new Random();
				int cusId = random.nextInt(100);
				System.out.println("Input Customer Name ");
				String cusName = sc4.nextLine();
				System.out.println("Input email");
				String email = sc4.nextLine();
				System.out.println("Input mobileNo");
				String mobileNo = sc4.nextLine();
				System.out.println("Input address");
				String address = sc4.nextLine();
				Customer newCustomer = new Customer(cusId, cusName, email, mobileNo, address);
				CustomerService.register(newCustomer);
				break;
			case 2:
				System.out.println("*********Customer Login********");
				
				System.out.println("Enter Customer Id: ");
				int id = Integer.parseInt(sc4.nextLine());
				System.out.println("Enter Customer Name");
				
				String name = sc4.nextLine();
				try {
					customer = CustomerService.doLogin(id, name);
				} catch (CustomerNotFoundException e) {

					e.printStackTrace();
				}

				break;
			case 3:
				System.out.println("*******Display All Products*********");
				customer.getCustomerService().viewAllProduct();

				break;
			case 4:
				System.out.println("****Enter product name to search***** ");
				
				String pName = sc4.nextLine();
				customer.getCustomerService().viewByProductName(pName);
				break;
			case 5:  
				System.out.println("****Adding item in cart Provide product Name and quantity****");
				System.out.println("*****Product name******");
				String pName1 = sc4.nextLine();
				System.out.println("****Enter Quantity******");
				int quantity = Integer.parseInt(sc4.nextLine());   
				
				try {
					customer.getCustomerService().addToCart(pName1, quantity);
					if(customer.isLogginStatus() == true)
						System.out.println(customer.getName() + " : Item in cart added succesfully***** ");
				} catch (InsufficientStockException e) {
					
					System.err.println(e.getMessage());
				}
				
				break;
			case 6:    
				System.out.println("*******" +customer.getName() + " item present in yor cart***");
				customer.getCustomerService().viewCart();

				break;
			case 7:
				System.out.println("Removing Product from cart");
				//
				break;
			case 8:   
				System.out.println("*******Order Placed Successfully********");
				customer.getCustomerService().placeOrder();
			//	customer.getCustomerService().clearCart();

				break;
			case 9:
				System.out.println("**********" +customer.getName() + " : here is all your Orders******* ");
				customer.getCustomerService().viewMyOrders();
				break;
			case 10:
                  System.out.println("Deleting Order....");
                  //
				break;
			case 11:
				running = false;    
                if(customer.isLogginStatus() == true) {
				customer.setLogginStatus(false);
				System.out.println(customer.getName() + " your are logged out.....");
				}
                else
				System.out.println("Logged out from Customer Menu");
				return;

			default:
				break;
			}

		}
		
	}

}
