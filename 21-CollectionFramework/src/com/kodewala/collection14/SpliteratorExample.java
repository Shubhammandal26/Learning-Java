package com.kodewala.collection14;

import java.util.ArrayList;
import java.util.Spliterator;

public class SpliteratorExample {

	public static void main(String[] args)
	{
		ArrayList<String> products = new ArrayList<String>();
		
		products.add("Mobile");
		products.add("Laptop");
		products.add("Keyboard");
		products.add("Mouse");
		products.add("Monitor");
		
//		Spliterator<String> itr = products.spliterator();
		
//		itr.forEachRemaining(System.out::println);
		
//		itr.tryAdvance(System.out::println);
//		itr.tryAdvance(System.out::println);
		
		Spliterator<String> itr1 = products.spliterator();
		
		Spliterator<String> itr2 = itr1.trySplit();
		System.out.println("First spliterator: ");
		
		itr1.forEachRemaining(System.out::println);
		
		System.out.println("Second Spliterator: ");
		
		itr2.forEachRemaining(System.out::println);

	}

}
