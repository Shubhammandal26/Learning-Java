package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) 
	{
		List<Integer> salaries = Arrays.asList(25000, 300000, 35000, 40000, 45000,
				28000, 32000, 38000, 42000, 44000,
				22000, 27000, 33000, 39000, 50000,
				26000, 31000, 36000, 44000, 55000);
		
		salaries.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(1).limit(1).forEach(n -> System.out.println(n));
		

	}

}
