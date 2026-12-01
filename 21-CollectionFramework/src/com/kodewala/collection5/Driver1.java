package com.kodewala.collection5;

import java.util.HashSet;

public class Driver1 {

	public static void main(String[] args) 
	{
		String element = "CH";
		int hash = element.hashCode();
		System.out.println(hash);
		
//		bitwise AND operator hash & (N-1) --> 65864 & 15 --> 4th
		
		int spreadHash = hash^(hash >>>16);
		int index = spreadHash & 15; // till java 7
		System.out.println(index);
		
//		default capacity : 16 (index 0 to 15)
		
		HashSet<String> cities = new HashSet<String>();
		
		cities.add("BLR");
		cities.add("CH");
		cities.add("DL");
		cities.add("BLR");
		cities.add("AHM");
		cities.add("CG");
		cities.add(null);
		cities.add("BLR");
		
		System.out.println(cities);
		

	}

}
