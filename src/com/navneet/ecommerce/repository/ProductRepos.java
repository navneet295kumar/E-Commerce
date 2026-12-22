package com.navneet.ecommerce.repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.Product;

public class ProductRepos {

	private static List<Product> products = new ArrayList<>();

	public static void addProduct(Product p) {
		products.add(p);
	}

	/*
	 * Below method returns the list of all products
	 */
	public static List<Product> getProducts() {
		return products;
	}

	/*
	 * Below method finds the product by id and return it if it exist else throw
	 * ProductNotFoundException
	 */
	public static Product getProductsbyId(int id) throws ProductNotFoundException {

		Iterator itr = products.iterator();
		while (itr.hasNext()) {
			Product p = (Product) itr.next();
			if (p.getProductId() == id)
				return p;
		}
		throw new ProductNotFoundException("No such Product exist by that Id");
	}

	/*
	 * Below method finds the product that matches the supplied Name and return it
	 * if it exist else throw ProductNotFoundException
	 */
	public static Product getProductsByName(String productName) throws ProductNotFoundException {

//		Iterator itr = products.iterator();
//		while (itr.hasNext()) {
//			Product p = (Product) itr.next();
//			if (p.getProductName().equals(productName))
//				return p;
//		}

		String prefix = productName;
		String regex = "\\b" + Pattern.quote(prefix) + "\\w*";
		Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
		for (int i = 0; i < products.size(); i++) {
			Product product = products.get(i);
			String pName = product.getProductName();

			Matcher matcher = pattern.matcher(pName);
			if (matcher.find())
				return products.get(i);

		}

		throw new ProductNotFoundException("No such Product exist by that name");
	}

	/*
	 * Below method finds the list of product that matches supplied category type
	 * and return it if it exist else throw ProductNotFoundException
	 */
	public static List<Product> getProductsByCategory(String category) throws ProductNotFoundException {
		List<Product> listByCategory = new ArrayList<>(); // Created a empty list
		Iterator itr = products.iterator();
		while (itr.hasNext()) {
			Product p = (Product) itr.next();
			if (p.getCategory().equals(category))

				listByCategory.add(p); // appending the search result in the list
		}
		if (!listByCategory.isEmpty())
			return listByCategory;
		else
			throw new ProductNotFoundException("No such Product exist by that category");
	}

	public static void updateProductPrice(String ProdName, int newPrice) {
		for (int i = 0; i < products.size(); i++) {
			if (products.get(i).getProductName().equals(ProdName))
				products.get(i).setPrice(newPrice);

		}
	}

	public static void deleteProductByName(String ProdName) {
		for (int i = 0; i < products.size(); i++) {
			if (products.get(i).getProductName().equals(ProdName))
				products.remove(i);

		}

	}

}
