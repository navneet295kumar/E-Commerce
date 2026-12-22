package com.navneet.ecommerce.serivce;

import java.beans.Customizer;
import java.util.Iterator;
import java.util.List;

import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.ProductRepos;

public class ProductService {

	public void addProduct(Product p) {
		ProductRepos.addProduct(p);
	}

	public void viewAll() {
		print(ProductRepos.getProducts());
	}

	
	public Product viewById(int id) {
		
		try {
		  return ProductRepos.getProductsbyId(id);

		} catch (ProductNotFoundException e) {
			e.printStackTrace();
		}
		return null;
      
	}

	public Product viewByName(String name) {
		
		try {
			return ProductRepos.getProductsByName(name);
			
		} catch (ProductNotFoundException e) {
			System.err.println(e);;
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
