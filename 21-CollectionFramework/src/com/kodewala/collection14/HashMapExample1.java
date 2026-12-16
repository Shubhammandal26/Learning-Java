package com.kodewala.collection14;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample1 {

	public static void main(String[] args) 
	{
		HashMap<String, Integer> products = new HashMap<String, Integer>();
		
		products.put("Iphone18", 89000);
		products.put("Laptop", 66000);
		products.put("Camera", 40000);
		products.put("Headphone", 1500);
		products.put("Shoes", 1000);
		
		Set<Entry<String, Integer>> set = products.entrySet();
		
		 Iterator<Entry<String, Integer>> itr= set.iterator();
		 
		 while(itr.hasNext())
		 {
			Entry<String, Integer> product = itr.next();
			System.out.println(product.getKey() + ", " + product.getValue());
		 }
	}
}
