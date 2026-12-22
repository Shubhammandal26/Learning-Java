package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.kodewala.ecommerce.model.Order;

public class OrderRepository
{
	private List<Order> orders = new ArrayList<Order>();
	
//	Stores a newly created order in the order collection
	public void addOrder(Order order)
	{
		orders.add(order);
	}
	
//	Retrieves all Order
	public List<Order> getAllOrders() {
	    return new ArrayList<>(orders);
	}
	
//	Retrieves an order using its unique order ID
	public Order getOrderById(int orderId)
	{
		for(Order order: orders)
		{
			if(order.getOrderId() == orderId)
			{
				return order;
			}
		}
		return null;	
	}
	
//	Retrieves all orders placed by a specific customer
	public List<Order> getOrdersByCustomerId(int customerId)
	{
		ArrayList<Order> odrs = new ArrayList<Order>();
		
		for(Order order: orders)
		{
		if(order.getCustomerId() == customerId )
		{
			odrs.add(order);
		}
		}
		return odrs;	
	}
	
//	Updates the status of an existing order using its order ID
	public boolean updateOrderStatus(int orderId, String status)
	{
		Order order = getOrderById(orderId);
		
		if(order != null)
		{
			order.setOrderStatus(status);
			return true;
		}
		return false;
	}
	
	

}
