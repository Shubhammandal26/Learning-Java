package com.kodewala.collection14;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorExample {

	public static void main(String[] args)
	{
		List<String> employees = new ArrayList<String>();
		employees.add("Rahul");
		employees.add("Rohit");
		employees.add("Amit");
		
		ListIterator<String> itr = employees.listIterator();
		
//		Forward direction
		System.out.println("Forward Direction: ");
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
//		Backward direction
		System.out.println("Backward Direction: ");
		while(itr.hasPrevious())
		{
			System.out.println(itr.previous());
		}

	}

}
