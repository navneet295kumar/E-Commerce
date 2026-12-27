package com.navneet.ecommerce.exception;

public class InsufficientStockException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InsufficientStockException(String mgs) {
		super(mgs);
	}

	
}
