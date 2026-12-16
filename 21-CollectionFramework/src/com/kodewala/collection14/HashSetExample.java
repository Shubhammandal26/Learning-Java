package com.kodewala.collection14;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {

	public static void main(String[] args) 
	{
		HashSet<String> set = new HashSet<String>();
		set.add("iphone18");
		set.add("iphone15");
		set.add("iphone17");
		
		Iterator<String> itr = set.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}

	}

}
