package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerService 
{
	private CustomerRepository customerRepo;

	public CustomerService(CustomerRepository customerRepo) 
	{

		this.customerRepo = customerRepo;
	}
	
//	Adds a new customer to the customer catalog
	public void addCustomer(Customer customer)
	{
		customerRepo.addCustomer(customer);
	}
	
//	Retrieves all available customer
	public List<Customer> getAllCustomers()
	{
		return customerRepo.getAllCustomers();
	}
	
//	Retrieves a customer using its ID
	public Customer getCustomerById(int customerId) throws CustomerNotFoundException
	{
		Customer customer = customerRepo.getCustomerById(customerId);
		if(customer == null)
		{
			throw new CustomerNotFoundException("Customer not found with ID: " + customerId);
		}
		return customer;
	}
	
//	Updates the address of an existing customer
	public boolean updateCustomerAddress(int customerId, String newAddress) throws CustomerNotFoundException
	{
		Customer customer = customerRepo.getCustomerById(customerId);
		if(customer == null)
		{
		  throw new CustomerNotFoundException("Customer not found with ID: " + customerId);	
		}
		return customerRepo.updateCustomerAddress(customerId, newAddress);
	}
	
//	Deletes a customer using customer ID
    public boolean deleteCustomer(int customerId) throws CustomerNotFoundException
    {
    	Customer customer = customerRepo.getCustomerById(customerId);
    	if(customer == null)
    	{
    		throw new CustomerNotFoundException("Customer not found with ID: " + customerId);
    	}
        return customerRepo.deleteCustomer(customerId);
    }

//     Searches for a customer using email
    public Customer getCustomerByEmail(String email) 
    {
        return customerRepo.getCustomerByEmail(email);
    }
	
  }
