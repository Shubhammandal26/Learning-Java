package com.kodewala.collection14;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample2 {

	public static void main(String[] args) 
	{
		HashMap<String, String> map = new HashMap<String, String>();
		
		map.put("Odisha", "BBSR");
		map.put("Jharkhand", "Ranchi");
		map.put("Raj", "Jaipur");
		map.put("WB", "Kolkata");
		map.put("TN", "CH");
		
		Set<Entry<String, String>> set = map.entrySet();
		
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while(itr.hasNext())
		{
			Entry<String, String> product = itr.next();
			System.out.println(product.getKey() + ", " + product.getValue());
		}

	}

}
