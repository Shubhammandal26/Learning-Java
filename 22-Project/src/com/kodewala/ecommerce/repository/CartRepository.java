package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.CartItem;

public class CartRepository 
{
	private Map<Integer, List<CartItem>> carts = new HashMap<>();
	
//	Adding product to the cart 
	public void addItem(int customerId, CartItem item)
	{
		if(!carts.containsKey(customerId))
		{
			List<CartItem> customerCart = new ArrayList<CartItem>();
			carts.put(customerId, customerCart);
		}
		 List<CartItem> customerCart = carts.get(customerId);
		customerCart.add(item);
	}
	
//	Removing product from the cart
	
	public boolean removeItem(int customerId, int productId)
	{
		List<CartItem> customerCart = carts.get(customerId);
		
		if(customerCart != null)
		{
			for(CartItem cartItem : customerCart)
			{
				if(cartItem.getProductId() == productId)
				{
					customerCart.remove(cartItem);
					return true;
				}
			}
		}
		return false;
	}
	
//	Increase product Quantity
	public boolean increaseQuantity(int customerId, int productId)
	{
		List<CartItem> customerCarts = carts.get(customerId);
		
		if(customerCarts != null)
		{
			for(CartItem cartItems: customerCarts)
			{
				if(cartItems.getProductId() == productId)
				{
					cartItems.setQuantity(cartItems.getQuantity() + 1);
					return true;
				}
			}
		}
		return false;
	}
	
//	Decrease product Quantity
	public boolean decreaseQuantity(int customerId, int productId)
	{
		List<CartItem> customerCartt = carts.get(customerId);
		
		if(customerCartt != null)
		{
			for(CartItem cartItemss : customerCartt)
			{
				if(cartItemss.getProductId() == productId)
				{
					if(cartItemss.getQuantity() > 1)
					{
						cartItemss.setQuantity(cartItemss.getQuantity() - 1);
					} else {
						customerCartt.remove(cartItemss);
					}
					return true;
				}
			}
		}
		return false;
	}
	
//	Calculating the total cart value
	public double getCartTotal(int customerId)
	{
		List<CartItem> customerCart = carts.get(customerId);
		double totalAmount = 0.0;
		if(customerCart != null)
		{
			for(CartItem cartItem: customerCart)
			{
				totalAmount += cartItem.getTotalPrice();
			}
		}
		return totalAmount;
	}
	
//	Clear the cart
	public void clearCart(int customerId)
	{
		List<CartItem> customerCart = carts.get(customerId);
		if(customerCart != null)
		{
			customerCart.clear();
		}
	}
	
//	View the cart items
	
	public List<CartItem> getCart(int customerId)
	{
		return carts.get(customerId);
	}

}
