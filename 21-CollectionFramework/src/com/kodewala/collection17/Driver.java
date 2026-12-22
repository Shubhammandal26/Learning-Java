package com.kodewala.collection17;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {

	public static void main(String[] args)
	{
		// Storage
		List<String> list = new ArrayList<String>();
		list.add("BLR");
		list.add("CH");
		list.add("Hyderabad");
		list.add("Mumbai");
		list.add("Ahmedabad");
		list.add("Mysore");
		
//		Processing --> business logic
		for(String city: list)
		{
			if(city.startsWith("M"))
			{
				System.out.println(city);
			}
		}
		
//		Java 8 onwards --> Stream API
	 Stream<String> stream	= list.stream();  // converting collection to stream
	 
//	 Transformed all the element to lower case
	Stream<String> transformedStream = stream.map(city -> city.toLowerCase());
	
//	find the city start with 'm
	 Stream<String> filteredStream = transformedStream.filter(c -> c.startsWith("m"));
	 
	 List<String> result = filteredStream.collect(Collectors.toList());
	 System.out.println(result);

	}

}
