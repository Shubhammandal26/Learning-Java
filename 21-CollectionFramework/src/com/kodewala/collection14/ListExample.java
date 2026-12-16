package com.kodewala.collection14;

import java.util.ArrayList;
import java.util.Iterator;

public class ListExample {

	public static void main(String[] args) 
	{
		ArrayList<String> products = new ArrayList<String>();
		
		products.add("iphone17");
		products.add("iphone15");
		products.add("iphone16");
		products.add("iphone18");
		
//		for loop
		
		for(int index = 0; index < products.size(); index++)
		{
			System.out.println(products.get(index));
		}
		
//		for each loop
		
		System.out.println("For Each Loop");
		
		for(String product: products)
		{
			System.out.println(product);
		}
		
//		Using Iterator
		
		System.out.println("Using Iterator: ");
		
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext())  // checking if next element available or not --> forward
		{
			System.out.println(itr.next());  // getting next element
		}

	}

}
