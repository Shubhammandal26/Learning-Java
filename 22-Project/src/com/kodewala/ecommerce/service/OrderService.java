package com.kodewala.ecommerce.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.OrderRepository;

public class OrderService {
	private OrderRepository orderRepo;
	private CustomerService customerService;
	private CartService cartService;
	private ProductService productService;

	private static int orderIdCounter = 1000;

	public OrderService(OrderRepository orderRepo, CustomerService customerService, CartService cartService,
			ProductService productService) {
		super();
		this.orderRepo = orderRepo;
		this.customerService = customerService;
		this.cartService = cartService;
		this.productService = productService;
	}

//	Stores new created order
	public void addOrder(Order order) {
		orderRepo.addOrder(order);
	}
	
	public List<Order> getAllOrders() {
	    return orderRepo.getAllOrders();
	}

//	Retrieves an order using its order ID
	public Order getOrderById(int orderId) {
		return orderRepo.getOrderById(orderId);
	}

//	Retrieves all orders placed by a customer
	public List<Order> getOrdersByCustomerId(int customerId) {
		return orderRepo.getOrdersByCustomerId(customerId);
	}

	// Updates the status of an existing order
	public boolean updateOrderStatus(int orderId, String status) {
		return orderRepo.updateOrderStatus(orderId, status);
	}

	public Order placeOrder(int customerId) throws CustomerNotFoundException, InvalidOrderException,
			ProductNotFoundException, InsufficientStockException {
		Customer customer = customerService.getCustomerById(customerId);

		if (customer == null) {
			throw new CustomerNotFoundException("Customer not found with id: " + customerId);
		}

		List<CartItem> item = cartService.getCart(customerId);

		if (item == null || item.isEmpty()) {
			throw new InvalidOrderException("Cannot place order because the cart is Empty");
		}

		double totalAmount = cartService.calculateTotal(customerId);

		for (CartItem cartItem : item) {
			Product product = productService.getProductById(cartItem.getProductId());

			if (product == null) {
				throw new ProductNotFoundException("Product not found with ID: " + cartItem.getProductId());
			}

			if (product.getQuantity() < cartItem.getQuantity()) {
				throw new InsufficientStockException("Insufficient stock for product: " + product.getProductName());
			}
		}

		for (CartItem cartItem : item) {
			Product product = productService.getProductById(cartItem.getProductId());
			int remainingQuantity = product.getQuantity() - cartItem.getQuantity();
			productService.updateProductQuantity(product.getProductId(), remainingQuantity);
		}

		int orderId = ++orderIdCounter;

		LocalDate orderDate = LocalDate.now();
		String orderStatus = "PLACED";

		Order order = new Order(orderId, customerId, new ArrayList<CartItem>(item), totalAmount, orderDate,
				orderStatus);
		orderRepo.addOrder(order);

		cartService.clearCart(customerId);
		return order;
	}

	public boolean cancelOrder(int orderId) throws ProductNotFoundException
	{
//		 Step 1: Find the order
		Order order = orderRepo.getOrderById(orderId);
		if (order == null) {
			return false;
		}
//		 Step 2: Check whether cancellation is allowed
		String status = order.getOrderStatus();

		if (!"PLACED".equalsIgnoreCase(status) && "CONFIRMED".equalsIgnoreCase(status)) {
			return false;
		}

//	         Step 3: Restore product inventory
		for (CartItem cartItem : order.getCartItems()) {

			Product product = productService.getProductById(cartItem.getProductId());

			 int restoredQuantity = product.getQuantity() + cartItem.getQuantity();

				productService.updateProductQuantity(product.getProductId(), restoredQuantity);
			}
		

		// Step 4: Update order status
		order.setOrderStatus("CANCELLED");

		return true;
	}
}
