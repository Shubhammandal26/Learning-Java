package com.kodewala.ecommerce.service;

import java.util.Collections;
import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartRepository;

public class CartService {
	private CartRepository cartRepo;
	private CustomerService customerService;
	private ProductService productService;

	public CartService(CartRepository cartRepo, CustomerService customerService, ProductService productService) {
		this.cartRepo = cartRepo;
		this.customerService = customerService;
		this.productService = productService;
	}

//	Adding a new item to the Cart
	public void addItem(int customerId, CartItem cartItem)
			throws CustomerNotFoundException, ProductNotFoundException, InsufficientStockException {
		customerService.getCustomerById(customerId);

		if (cartItem.getQuantity() <= 0) {
			throw new IllegalArgumentException("Quantity must be greater than zero");
		}
		Product product = productService.getProductById(cartItem.getProductId());

		if (product.getQuantity() < cartItem.getQuantity()) {
			throw new InsufficientStockException("Insufficient stock for product: " + product.getProductName());
		}
		cartRepo.addItem(customerId, cartItem);
	}

//	Retrieves all items from the customer's cart
	public List<CartItem> getCart(int customerId) throws CustomerNotFoundException {
		customerService.getCustomerById(customerId);

		List<CartItem> items = cartRepo.getCart(customerId);

		return items == null ? Collections.emptyList() : items;

	}

//	Removing cart item
	public boolean removeItem(int customerId, int productId) throws CustomerNotFoundException {
		customerService.getCustomerById(customerId);

		return cartRepo.removeItem(customerId, productId);
	}

//	Increasing cart items
	public boolean increaseQuantity(int customerId, int productId) throws CustomerNotFoundException, ProductNotFoundException, InsufficientStockException
	{
		customerService.getCustomerById(customerId);
		
		 List<CartItem> items = getCart(customerId);
		 for (CartItem item : items)
		 {

	            if (item.getProductId() == productId) {

	                Product product =
	                        productService.getProductById(productId);

	                if (item.getQuantity() + 1 > product.getQuantity()) 
	                {
	                    throw new InsufficientStockException("Insufficient stock for product: "  + product.getProductName());
	                }
	            
	}
	            return cartRepo.increaseQuantity(customerId, productId);
		 }
		 return false;
	}
//	Decreasing cart items
	public boolean decreaseQuantity(int customerId, int productId) throws CustomerNotFoundException {
		customerService.getCustomerById(customerId);

		return cartRepo.decreaseQuantity(customerId, productId);
	}

//	Calculating the total cart
	public double calculateTotal(int customerId) throws CustomerNotFoundException {
		customerService.getCustomerById(customerId);

		return cartRepo.getCartTotal(customerId);
	}

//	Clearing cart items
	public void clearCart(int customerId) throws CustomerNotFoundException {
		customerService.getCustomerById(customerId);
		cartRepo.clearCart(customerId);
	}

}
