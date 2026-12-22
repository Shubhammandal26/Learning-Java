package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.kodewala.ecommerce.model.Product;

public class ProductRepository 
{
	private List<Product> products = new ArrayList<Product>();
	
//	Creating product object
	
	Product p1 = new Product(101, "iPhone 18 Pro", "Electronics", "Apple", 164900, 10);
	Product p2 = new Product(102, "Nothing 2a", "Electronics", "Nothing", 250000, 8);
	Product p3 = new Product(103, "Jeans", "Fashion", "Pepe Jeans", 1500, 12);
	Product p4 = new Product(104, "Laptop", "Electronics", "HP", 64900, 15);
	Product p5 = new Product(105, "HeadPhone", "Electronics", "Boat", 1800, 20);
	
//	Adding Product 
	public void addProduct(Product product)
	{
		products.add(product);
	}
	
	public List<Product> getAllProducts()
	{
		return products;
	}
//	Getting Product by id 
	public Product getProductById(int productId)
	{
		for(Product pro: products)
		{
			if(pro.getProductId() == productId)
			{
				return pro;
			}
			
		}
		return null;	
	}
//	Delete Product 
	public boolean deleteProduct(int productId)
	{
		Product product = getProductById(productId);
		if(product != null)
		{
			products.remove(product);
		return true;
		}
		
		return false;
	}
	
//	Update Product Price
	public boolean updateProductPrice(int productId, double newPrice)
	{
		Product product = getProductById(productId);
		if(product != null)
		{
			product.setPrice(newPrice);
			return true;
		}
		return false;
	}
	
//	Update Product Quantity
	public boolean updateProductQuantity(int productId, int newQuantity)
	{
		Product product = getProductById(productId);
		if(product != null)
		{
			product.setQuantity(newQuantity);
		return true;
		}
		return false;
	}
	
//	Search Product By Name
	public List<Product> getProductByName(String productName)
	{
		List<Product> product = new ArrayList<Product>();
		
		for(Product pros: products)
		{
			if(pros.getProductName().equalsIgnoreCase(productName))
			{
				product.add(pros);
			}
		}
		return product;
	}
	
//	Search Product by Category
	public List<Product> getProductsByCategory(String category)
	{
		List<Product> produ = new ArrayList<Product>();
		for(Product prod: products)
		{
			if(prod.getCategory().equalsIgnoreCase(category))
			{
				produ.add(prod);
			}
		}
		return produ;
	}
	
//	Search Product by Brand
	public List<Product> getProductsByBrand(String brand)
	{
		List<Product> pds = new ArrayList<Product>();
		for(Product produ: products)
		{
			if(produ.getBrand().equalsIgnoreCase(brand))
			{
				pds.add(produ);
			}
		}
		return pds;
	}
	
//	Search by Price Range
	public List<Product> getProductsByPriceRange(double minPrice, double maxPrice)
	{
		List<Product> pds = new ArrayList<Product>();
		for(Product prod: products)
		{
			if(prod.getPrice() >= minPrice && prod.getPrice() <= maxPrice)
			{
				pds.add(prod);
			}
		}
		return pds;
	}

}
