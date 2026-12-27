package com.navneet.ecommerce.serivce;

import java.util.List;

import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.ProductRepos;

public class ProductService {

	public void addProduct(Product p) {
		ProductRepos.addProduct(p);
	}

	public void viewAll() {
	//	print(ProductRepos.getProducts());
		System.out.println("**********List of All Available Products..");
		System.out.println(ProductRepos.getProducts());
	}

	public Product viewById(int id) throws ProductNotFoundException {

		
			return ProductRepos.getProductsbyId(id);

		

	}

	public Product viewByName(String name) throws ProductNotFoundException {

		
			return ProductRepos.getProductsByName(name);

		
		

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

	public void updateProductPrice(String name, int newPrice) throws ProductNotFoundException {
		Product product = viewByName(name);
	//	System.out.println("updating the price for this :" + product.getProductName() + "whose existing price is" + product.getPrice()  );
		ProductRepos.updateProductPrice(product.getProductName(), newPrice);

	}

	public void deleteProduct(String ProdName) {
		ProductRepos.deleteProductByName(ProdName);
	}

	public void print(List<Product> p) {
		for(int i=0; i<p.size(); i++) {
			System.out.println(p);
		}
	}

}
