package com.kodewala.collection14;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample3 {

	public static void main(String[] args) 
	{
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		map.put("Laptop", 65000);
		map.put("Mobile", 35000);
		map.put("Shoe", 2000);
		map.put("Jeans", 1500);
		
		Set<Entry<String, Integer>> hm = map.entrySet();
		
		Iterator<Entry<String, Integer>> itr = hm.iterator();
		
		while(itr.hasNext())
		{
			Entry<String, Integer> products = itr.next();
			
			System.out.println(products.getKey() + ", " + products.getValue());
		}

	}

}
