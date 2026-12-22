package com.navneet.ecommerce.main;

import java.util.Scanner;

import javax.naming.InsufficientResourcesException;

import com.navneet.ecommerce.exception.CustomerNotFoundException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.ProductRepos;
import com.navneet.ecommerce.serivce.CustomerService;
import com.navneet.ecommerce.serivce.ProductService;

public class Main {

	public static void main(String[] args) {

	     // Adding some static product to DB 
		ProductService productService = new ProductService();
		productService.addProduct(new Product(1001, "Laptop", "Electronics", 55000.0, 10, "Dell"));
		productService.addProduct(new Product(1002, "Smartphone", "Electronics", 25000.0, 20, "Samsung"));
		productService.addProduct(new Product(1003, "Headphones", "Electronics", 2500.0, 30, "Sony"));
		productService.addProduct(new Product(1004, "Running Shoes", "Footwear", 3500.0, 15, "Nike"));
		productService.addProduct(new Product(1005, "T-Shirt", "Clothing", 1200.0, 50, "Puma"));
		productService.addProduct(new Product(1006, "Jeans", "Clothing", 2200.0, 25, "Levis"));
		productService.addProduct(new Product(1007, "Smart TV", "Electronics", 45000.0, 8, "Samsung"));
		productService.addProduct(new Product(1008, "Sneakers", "Footwear", 4000.0, 12, "Nike"));
		productService.addProduct(new Product(1009, "Refrigerator", "Home Appliances", 32000.0, 5, "LG"));
		productService.addProduct(new Product(1010, "Washing Machine", "Home Appliances", 28000.0, 0, "LG"));


		//Adding some static Customer to DB
		CustomerService.register(new Customer(101, "Rahul", "rahul@example.com", "9000000001", "Delhi"));
		CustomerService.register(new Customer(102, "Amit", "amit@example.com", "9000000002", "Ranchi"));
		CustomerService.register(new Customer(103, "Priya", "priya@example.com", "9000000003", "Mumbai"));
		CustomerService.register(new Customer(104, "Neha", "neha@example.com", "9000000004", "Patna"));
		boolean running = true;
		while (running) {
			System.out.println("\n-----********MAIN MENU********-------");
			System.out.println("1. Admin");
			System.out.println("2. Customer");
			System.out.println("3. Exit");
			System.out.println("Enter your choice :");
			Scanner sc = new Scanner(System.in);
             try {
				int input = Integer.parseInt(sc.nextLine());
				switch (input) {
				case 1:
					Admin_Menu.start();
					break;   
				case 2:
					Customer_Menu.start();
					break;
				case 3:
					running = false;   
					System.out.println("Ecomm Application Closed");
					break;

				default:
					break;
				}
			} catch (NumberFormatException e) {
				
				System.err.println( e + "Er input a valid Integer no 1 or 2 or 3");
			}
		}
	
	}

}
