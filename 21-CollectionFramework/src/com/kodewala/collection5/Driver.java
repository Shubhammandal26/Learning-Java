package com.kodewala.collection5;

import java.util.HashSet;

class Person
{
	
}
public class Driver {

	public static void main(String[] args) 
	{
//		store unique element and avoid duplicates
//		Default capacity : 16 (index = 0 to 15)
		
		HashSet<String> city = new HashSet<String>();
		
		city.add("BLR");
		city.add("Chennai");
		city.add("Mysore");
		city.add("Kolkata");
		city.add("BLR");   // duplicate
		
		String town1 = "Pune";  // same hashCode
		String town2 = "Pune"; // same hashCode
		
		int hash1 = town1.hashCode();
		int hash2 = town2.hashCode();
		
		System.out.println(hash1);
		System.out.println(hash2);
		
		System.out.println(city);
		
		Person p1 = new Person();
		Person p2 = new Person();
		
		System.out.println(p1.hashCode());  // different hashCode
		System.out.println(p2.hashCode());  // different hashCode
		

	}

}
