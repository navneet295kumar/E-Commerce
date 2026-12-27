package com.navneet.ecommerce.main;

import java.util.Scanner;

import com.navneet.ecommerce.dataBase.MySqlDatabase;
import com.navneet.ecommerce.repository.CustomerReposSerivce;

public class Main {

	public static void main(String[] args) {
		// Setting up default SQL DB for the application
		CustomerReposSerivce.setDataBase(new MySqlDatabase());

		LoadStatic.product_data();
		LoadStatic.customer_data();

		boolean running = true;
		while (running) {
			System.out.println("\n-----******** E_COMMERCE PROJECT********-------");
			System.out.println("1. Admin");
			System.out.println("2. Customer");
			System.out.println("3. Exit");
			System.out.println("\nEnter your choice :");
			Scanner sc = new Scanner(System.in);
			try {
				int input = Integer.parseInt(sc.nextLine());
				switch (input) {
				case 1:
					Admin_Menu.start(sc);
					break;
				case 2:
					Customer_Menu.start(sc);
					break;
				case 3:
					running = false;
					System.out.println("Ecomm Application Closed");
					break;
				default:
					break;
				}
			} catch (NumberFormatException e) {

				System.err.println(e + "invalid input Enter Integer no 1 or 2 or 3");
			}
		}

	}

}
