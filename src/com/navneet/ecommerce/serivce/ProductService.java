package com.navneet.ecommerce.serivce;

import java.util.Iterator;
import java.util.List;

import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.ProductRepos;

public class ProductService {

	public void addProduct(Product p) {
		ProductRepos.addProduct(p);
	}

	public void viewAll() {
		print(ProductRepos.getProducts());
	}

	
	public void viewById(int id) {
		try {
			System.out.println(ProductRepos.getProductsbyId(id));

		} catch (ProductNotFoundException e) {
			e.printStackTrace();
		}

	}

	public Product viewByName(String name) {
		Product p;
		try {
			p = ProductRepos.getProductsByName(name);
			System.out.println(p);
			return p;
		} catch (ProductNotFoundException e) {
			e.printStackTrace();
		}
		return null;

	}

	
	public void viewByCategory(String category) {
		List<Product> product;
		try {
			product = ProductRepos.getProductsByCategory(category);
			print(product);
		} catch (ProductNotFoundException e) {
			e.printStackTrace();
		}

	}

	public void updateProductPrice(String name, int newPrice) {
		ProductRepos.updateProductPrice(name, newPrice);

	}

	public void deleteProduct(String ProdName) {
		ProductRepos.deleteProductByName(ProdName);
	}

	public void print(List<Product> p) {
		Iterator itr = p.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
