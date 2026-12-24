package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver1 {

	public static void main(String[] args)
	{
		// distinct -> Unique Element(Remove Duplicate)
		List<String> input = Arrays.asList("Pune","Bangalore", "Hyderabad", "Chennai", "Mumbai", "Kolkata", "New Delhi");
		
//		Remove the Duplicate
//		input.stream().distinct().forEach(n -> System.out.println(n));
		
//		take only first 3 element
//		input.stream().limit(3).forEach(n -> System.out.println(n)); // Bangalore, Chennai, Hyderabad
		
//		do not take first N element. N -> 2
//		input.stream().skip(2).forEach(n -> System.out.println(n));
		
//		sort the element
//		input.stream().sorted().forEach(n -> System.out.println(n));
		
//		sort by length
		input.stream().sorted((a, b) -> a.length() - b.length()).forEach(w -> System.out.println(w));
		

	}

}
