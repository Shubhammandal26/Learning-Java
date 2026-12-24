package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver {

	public static void main(String[] args)
	{
		// flatMap
//		Find out the city name start with 'B'
		
		List<List<String>> data = Arrays.asList(Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Mumbai", "Pune"),
				Arrays.asList("Kolkata", "New Delhi", "Ahmedabad", "Jaipur", "Lucknow"),
				Arrays.asList("Bhopal", "Indore", "Kochi", "Coimbatore", "Mysore"),
				Arrays.asList("Visakhapatnam", "Nagpur", "Surat", "Chandigarh", "Thiruvananthapuram"));
		
		System.out.println(data);
		
		data.stream().flatMap(city -> city.stream()).filter(city -> city.startsWith("B")).forEach(c -> System.out.println(c));
				
		
		

	}

}
