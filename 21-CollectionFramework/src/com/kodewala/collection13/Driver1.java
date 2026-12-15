package com.kodewala.collection13;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) 
	{
		Set<String> products = new HashSet<String>();
		
		products.add("Iphone9");
		products.add("Iphone19");
		products.add("Iphone29");
		
		 Iterator<String> itr = products.iterator();
		 
		 while(itr.hasNext())
		 {
			 System.out.println(itr.next());
		 }

	}

}
