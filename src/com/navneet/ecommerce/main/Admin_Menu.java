package com.navneet.ecommerce.main;

import java.util.Random;
import java.util.Scanner;

import com.navneet.ecommerce.dataBase.MangoDBdataBase;
import com.navneet.ecommerce.dataBase.MySqlDatabase;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.CustomerReposSerivce;

public class Admin_Menu {

	public static void start(Scanner _sc1) {

		Customer admin = new Customer(105, "Rohit Gupta", "rohit@example.com", "9000000005", "Bangalore");
		admin.setAdminStatus(true);
		boolean running = true;
		while (running) {
			System.out.println("\n********ADMIN**********");
			System.out.println("0. Change DataBase in Use");
			System.out.println("1. Add Product");
			System.out.println("2. View Product");
			System.out.println("3. Search Product");
			System.out.println("4. Update Product ");
			System.out.println("5. Delete Product");
			System.out.println("6. View Customers");
			System.out.println("7. View All Order");
			System.out.println("8. Exit");
			System.out.println("\nEnter your choice :");

			Scanner sc1 = _sc1;

			try {
				int input = Integer.parseInt(sc1.nextLine());

				switch (input) {
				case 0:
					System.out.println(
							"Press 'M' to switch DB from default MySQL in use to MangoDB or 'S' to continue or switch back MySQL ");
					String switchDB = sc1.nextLine();
					if (switchDB.equalsIgnoreCase("M"))
						CustomerReposSerivce.setDataBase(new MangoDBdataBase());
					if (switchDB.equalsIgnoreCase("S"))
						CustomerReposSerivce.setDataBase(new MySqlDatabase());
						LoadStatic.customer_data();

					break;
				case 1:
					System.out.println("*******Adding new Products**********");
					Random random = new Random();
					int prodId = random.nextInt(100);
					System.out.println("Input Product Name ");
					String prodName = sc1.nextLine();
					System.out.println("Input category");
					String category = sc1.nextLine();
					System.out.println("Input price");
					double price = Double.parseDouble(sc1.nextLine());
					System.out.println("Input quantity");
					int quantity = Integer.parseInt(sc1.nextLine());
					System.out.println("Input brand");
					String brand = sc1.nextLine();

					Product newProduct = new Product(prodId, prodName, category, price, quantity, brand);
					admin.getCustomerService().addProduct(newProduct);
					System.out.println("NewProduct added successfully " + newProduct);
					break;
				case 2:
					System.out.println("Viewing all available Products");
					admin.getCustomerService().viewAllProduct();
					break;
				case 3:
					System.out.println("Search Product Name starting with any alphabet...");
					String name = sc1.nextLine();
					try {
						System.out.println(admin.getCustomerService().viewByProductName(name));
					} catch (ProductNotFoundException e) {
						System.err.println(e.getMessage());
					}
					break;
				case 4:
					System.out.println("Admin Enter the Product Name to Update its Price");
					System.out.println("Provide Product Name starting with....");
					String pName = sc1.nextLine();
					try {
						System.out.println(admin.getCustomerService().viewByProductName(pName));
						System.out.println("\n ******** admin you are trying to update the above product ");
					} catch (ProductNotFoundException e) {
						System.err.println(e.getMessage());
					}
					System.out.println("Provide new Price for this Product");
					int newPrice = Integer.parseInt(sc1.nextLine());
					admin.getCustomerService().updateProduct(pName, newPrice);
					System.out.println("\n **** Price Updated Successfully" + "\n"
							+ admin.getCustomerService().viewByProductName(pName));
					break;
				case 5:
					System.out.println("Delete Product through Name");
					System.out.println("Enter Product Name");
					String pName1 = sc1.nextLine();
					admin.getCustomerService().deleteProduct(pName1);
					break;
				case 6:
					System.out.println("All Register Customer list");
					admin.getCustomerService().viewAllCustomer();
					break;
				case 7:
					admin.getCustomerService().adminViewAllOrder();
					break;
				case 8:
					running = false;
					System.out.println("Exited from Admin Menu");
					return;
				default:
					break;
				}
			} catch (NumberFormatException | ProductNotFoundException e) {
				System.err.println(e);
			}
		}

	}

}
