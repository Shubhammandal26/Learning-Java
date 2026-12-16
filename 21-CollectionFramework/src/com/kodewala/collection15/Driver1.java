package com.kodewala.collection15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) 
	{
		List<String> list = new ArrayList<String>();
		
		list.add("Delhi");
		list.add("Bengaluru");
		list.add("Gurugram");
		list.add("Ahmedabad"); // modCount = 5 expectedModCount = 4
		
		Iterator<String> itr = list.iterator();
		
		while(itr.hasNext())
		{
//			remove the element at index 2
//			list.remove(2);
			list.set(1,"Hello");
			System.out.println(itr.next());
		}
	}

}
