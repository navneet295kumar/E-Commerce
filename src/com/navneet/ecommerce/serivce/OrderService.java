package com.navneet.ecommerce.serivce;

import java.util.ArrayList;
import java.util.List;

import com.navneet.ecommerce.exception.InsufficientStockException;
import com.navneet.ecommerce.exception.InvalidOrderIdException;
import com.navneet.ecommerce.exception.ProductNotFoundException;
import com.navneet.ecommerce.model.CartItem;
import com.navneet.ecommerce.model.Customer;
import com.navneet.ecommerce.model.Order;
import com.navneet.ecommerce.model.Product;
import com.navneet.ecommerce.repository.OrderRepos;
import com.navneet.ecommerce.repository.ProductRepos;

public class OrderService {

	private static OrderRepos orderRepos = new OrderRepos();

	Customer customer;

	public void viewAllOrders(Customer customer) { 
		this.customer = customer;
		if(customer.isLogginStatus() == true) {
		List<Order> orderList = orderRepos.allOrders();
		
		if (!orderList.isEmpty() ) {
			for (int i = 0; i < orderList.size(); i++) {
				if (orderList.get(i).getCustomerId() == customer.getCustomerId())
					System.out.println(orderList.get(i));
			}
		}
		else 
			System.err.println(customer.getName() + " -> you have not placed any Orders");
		}
		else 
			System.err.println("Access.. Denied");
		
	}

	public void adminviewAllOrders() {
		System.out.println(orderRepos.allOrders());
	}

	/*
	 * 
	 */
	public void placeOrder(Customer c, List<CartItem> _cartList)
			throws ProductNotFoundException, InsufficientStockException {
		/*
		 * before placing order we verify cart product quantities against the inventory
		 */
		for (int i = 0; i < _cartList.size(); i++) {
			int product_id = _cartList.get(i).getProductId();
			int orderQuant = _cartList.get(i).getQuantity();
			Product product = ProductRepos.getProductsbyId(product_id);
			int inventoryQuant = product.getInventoryQuantity();
			if (inventoryQuant < orderQuant)
				throw new InsufficientStockException(
						"Product is out of stock  remove " + product.getProductName() + " from the cart");

			else {
				int newReducedInventory = product.getInventoryQuantity() - orderQuant;
				product.setInventoryQuantity(newReducedInventory);
			}
		}
		/*
		 * we copy _cartList to orderCartList before doing _cartlist.clear(), if store
		 * _cartList reference in order object than clearing _cart will erase cart
		 * detail inside order object 
		 */
		List<CartItem> orderCartList = new ArrayList<>(_cartList); // -> we copy in another List

		Order order = new Order(c.getCustomerId(), orderCartList); // -> new Order created
		orderRepos.add(order); // -> Persisting orders in my Repository

		this.customer = c;
     
		_cartList.clear(); // -> finally clearing the cart
		System.out.println(order);
		System.out.println("\n -------" + c.getName() +" your Order placed successfully.....");
	}

	public void cancelOrder(int orderId) throws ProductNotFoundException, InvalidOrderIdException {

		Order order = OrderRepos.deleteOrderById(orderId);
		if (order != null) {
			/*
			 * order object contains List<CartItem> attributes , so we extract this List from cancelled order 
			 * contains data for products quantities that should be added to inventory , for that we iterate
			 * list each index contains cartItem, which has productId and quantity details , so using ProductId
			 * we retrieve Product and than using product object we current inventory Quantities and add to quantity  
			 * we got from cartItem object attributes ,now this new increased Quantity is set to Product attributes
			 */
			List<CartItem> cancelledOrderCartList = order.getCartList();// -> returns List

			for (int i = 0; i < cancelledOrderCartList.size(); i++) {// -> iterating that list
				int productId = cancelledOrderCartList.get(i).getProductId(); // -> each element cartItem
				int addQuantToInventory = cancelledOrderCartList.get(i).getQuantity(); // -> cartItem has quantity attributes
				Product product = ProductRepos.getProductsbyId(productId); // -> return Product obj associated with productId
				int newIncreasedInventory = product.getInventoryQuantity() + addQuantToInventory; 
				product.setInventoryQuantity(newIncreasedInventory);
			}
		}
		else throw new InvalidOrderIdException("no order exit to that orderId");

	}

}
