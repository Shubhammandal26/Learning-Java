package com.kodewala.collection10;

import java.util.TreeSet;

public class Driver {

	public static void main(String[] args)
	{
		Product p1 = new Product("iphone18", "electronic");
		Product p2 = new Product("iphone18", "electronic");
		Product p3 = new Product("iphone18", "electronic");
		Product p4 = new Product("samsungs20", "electronic");
		Product p5 = new Product("lg20", "electronic");
		
		TreeSet<Product> products = new TreeSet<Product>();
		
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		
		for(Product product: products) {
			System.out.println(product.productName + ", " + product.productType);
		}
		
		
		

	}

}
