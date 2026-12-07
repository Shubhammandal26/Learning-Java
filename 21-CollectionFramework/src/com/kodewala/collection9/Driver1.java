package com.kodewala.collection9;

import java.util.Set;
import java.util.TreeSet;

public class Driver1 {

	public static void main(String[] args) 
	{
		Set<String> set = new TreeSet<String>(); 
		// Time complexity of Tree --> O(log N)
		
		set.add("Bangalore");
		set.add("Chennai");  // compareTo method --> int
		
//		zero --> same
//		-ve --> first one is smaller
//		+ve --> first one is large
		
		System.out.println(set);

	}

}
