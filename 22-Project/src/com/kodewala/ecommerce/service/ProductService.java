package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;

public class ProductService
{
	private ProductRepository productRepo;
	
	public ProductService(ProductRepository productRepo)
	{
		this.productRepo = new ProductRepository();
	}
	
//	Adds a new product to the product catalog
	public void addProduct(Product product)
	{
		productRepo.addProduct(product);
	}
	
//	Retrieves all available products
	public List<Product> getAllProducts()
	{
		return	productRepo.getAllProducts();
	
	}
	
//	Retrieves a product using its ID
	public Product getProductById(int productId) throws ProductNotFoundException
	{
		Product product = productRepo.getProductById(productId);
		
		if(product == null)
		{
			throw new ProductNotFoundException("Product not found with ID: " + productId);
		}
		return product;
	}
	
//	Deletes a product using its ID
	public boolean deleteProduct(int productId) throws ProductNotFoundException
	{
		Product product =  productRepo.getProductById(productId);
		
		if(product == null)
		{
			throw new ProductNotFoundException("Product not found with ID: " + productId);
		}
		return productRepo.deleteProduct(productId);
	}
	
//	Updates the price of an existing product
	public boolean updateProductPrice(int productId, double price) throws ProductNotFoundException
	{
		Product product = productRepo.getProductById(productId);
		if(product == null)
		{
			throw new ProductNotFoundException("Product not found with ID: " + productId);
		}
		if(price < 0)
		{
			throw new IllegalArgumentException("Price product cannot be negative");
		}
		return productRepo.updateProductPrice(productId, price);
	}
	
//	Updates the quantity of an existing product
	public boolean updateProductQuantity(int productId, int quantity) throws ProductNotFoundException
	{
		Product product = productRepo.getProductById(productId);

		if(product == null)
		{
			throw new ProductNotFoundException("Product not found with ID: " + productId);
		}
		if(quantity < 0)
		{
		  throw new IllegalArgumentException("Product quantity cannot be negative");	
		}
		return productRepo.updateProductQuantity(productId, quantity);
	}
	
//	Searches products by Name
	public List<Product> getProductByName(String productName)
	{
		return productRepo.getProductByName(productName);
	}
	
//	Searches products by category
	public List<Product> getProductsByCategory(String category)
	{
		return productRepo.getProductsByCategory(category);
	}
	
//	Searches products by brand
	public List<Product> getProductsByBrand(String brand)
	{
		return productRepo.getProductsByBrand(brand);
	}
	
//	Searches products within a specified price range
	public List<Product> getProductsByPriceRange(double minPrice, double maxPrice)
	{
		if (minPrice < 0 || maxPrice < minPrice) {
            throw new IllegalArgumentException("Invalid price range");
		}
		return productRepo.getProductsByPriceRange(minPrice, maxPrice);
	}
}
