package com.navneet.ecommerce.model;

public class Product {
   
	private int productId;
	private String productName;
	private String category;
	private double price;
	private int inventoryQuantity;  
	private String brand;
	
	public void setProductId(int productId) {
		this.productId = productId;
	}

	public void setPrice(double price) {
		this.price = price;
	}



	public void setInventoryQuantity(int quantity) {
		this.inventoryQuantity = quantity;
	}


	public int getProductId() {
		return productId;
	}



	public String getProductName() {
		return productName;
	}



	public String getCategory() {
		return category;
	}



	public double getPrice() {
		return price;
	}



	public int getInventoryQuantity() {
		return inventoryQuantity;
	}



	public String getBrand() {
		return brand;
	}



	public Product(int productId, String productName, String category, double price, int quantity ,String brand) {

		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.inventoryQuantity = quantity;
		this.brand = brand;
	}

	

	@Override
	public String toString() {
		return "********productId=" + productId + ", productName=" + productName + ", category=" + category
				+ ", price=" + price + ", quantity=" + inventoryQuantity + "*******" ;
	}
     
	
}
