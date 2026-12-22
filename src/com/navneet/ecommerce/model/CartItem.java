package com.navneet.ecommerce.model;

public class CartItem {

	private int productId;
	private String productName;
	private double price;
	private int quantity;
	private double total_price;
	
	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getTotal_price() {
		return total_price;
	}

	public void setTotal_price(double total_price) {
		this.total_price = total_price;
	}

	public CartItem(int productId, String productName, double price, int quantity) {
		
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		this.total_price = price*quantity;
	}

	@Override
	public String toString() {
		return "\n" + "********CartItem [productId=" + productId + ", productName=" + productName + ", price=" + price + ", quantity="
				+ quantity + ", total_price=" + total_price + "]";
	}    
	
	
	
}
