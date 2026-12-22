package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.kodewala.ecommerce.model.Customer;

public class CustomerRepository 
{
	private HashMap<Integer, Customer> custo = new HashMap<Integer, Customer>();
	
//	Registers a new customer
	public void addCustomer(Customer customer)
	{
		custo.put(customer.getCustomerId(), customer);
	}
	
//	Retrieves a customer using customer ID
	public Customer getCustomerById(int customerId)
	{
	  return custo.get(customerId);
	}
	
//	Retrieves all registered customers
	public List<Customer> getAllCustomers()
	{
		return new ArrayList<Customer>(custo.values());	
	}
	
//	Updates the address of an existing customer
	public boolean updateCustomerAddress(int customerId, String newAddress)
	{
		Customer customer = getCustomerById(customerId);
		if(customer != null)
		{
			customer.setAddress(newAddress);
			return true;
		}
		return false;
	}
	
//	Deletes a customer using the customer ID
	public boolean deleteCustomer(int customerId)
	{
		
		if(custo.containsKey(customerId))
		{
			custo.remove(customerId);
			return true;
		}
		return false;
	}
	
//	Searching customer by mail
	public Customer getCustomerByEmail(String email)
	{
		for(Customer customer :custo.values())
		{
			if(customer.getEmail().equalsIgnoreCase(email))
			{
				return customer;
			}
		}
		return null;
		
	}

}
