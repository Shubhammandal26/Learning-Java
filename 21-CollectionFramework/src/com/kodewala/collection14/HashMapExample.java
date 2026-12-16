package com.kodewala.collection14;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample {

	public static void main(String[] args) 
	{
		HashMap<String, String> map = new HashMap<String, String>();
		
		map.put("KA", "BLR");
		map.put("TN", "CHN");
		map.put("TS", "HYD");
		map.put("JHK", "RAN");
		
		Set<Entry<String, String>> set = map.entrySet();
		
		 Iterator<Entry<String, String>> itr = set.iterator();
		 
		 while(itr.hasNext())
		 {
			 Entry<String, String> entry = itr.next();
			 System.out.println(entry.getKey() + ", " + entry.getValue());
		 }

	}

}
