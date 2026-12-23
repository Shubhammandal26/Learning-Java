package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) 
	{
		List<String> cities = Arrays.asList("Bangalore", "Mumbai", "Ahmedabad", "Hyderabad", "Mysore", "Chennai", "Coorg");
		
//		Task --> find out the city name whose length is more than 7
		
//		intermediate: stream.map(logic) --> stream --> filter(logic) --> stream --> sort(logic) --> stream
//		intermediate operations taken stream as an input and apply processing logic and return another stream
		
		List<String> output = cities.stream().filter(city -> city.length() > 7).collect(Collectors.toList());
		System.out.println(output);
		

	}

}
