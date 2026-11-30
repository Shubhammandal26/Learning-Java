package com.kodewala.collection4;

import java.util.LinkedList;

public class Driver1 {

	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("Bengaluru");
		list.add("Chennai");
		list.addFirst("Ahmedabad");
		list.add("Mumbai");
		list.add("Delhi");
		list.add("Kolkata");
		list.addLast("Pune");
		list.add("Bhubaneswar");
		System.out.println(list);


	}

}
