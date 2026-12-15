package com.kodewala.collection13;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {

	public static void main(String[] args) 
	{
      List<String> products = new ArrayList<String>();
      
      products.add("Iphone 18");
      products.add("Iphone 10");
      products.add("Iphone 17");
      products.add("Iphone 16");
      products.add("Iphone 15");
      
//      for loop
      
      for(int index = 0; index < products.size(); index++)
      {
    	  System.out.println(products.get(index));
      }
      
//      for each loop
      System.out.println("For Each Loop: ");
      
      for(String product: products)
      {
    	  System.out.println(product);
      }
      
//      Using Iterator
      
      System.out.println("Using Iterator: ");
      
      Iterator<String> itr =  products.iterator();
      
      while(itr.hasNext())  // check if next element available or not --> forward direction
      {
    	  String product = itr.next(); // getting next element
    	  System.out.println(product);
      }

	}

}
