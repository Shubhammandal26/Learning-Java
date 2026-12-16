package com.kodewala.collection15;


import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver2 {

	public static void main(String[] args)
	{
		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();
		
		list.add("Delhi");
		list.add("Bengalore");
		list.add("Ahmedabad");
		list.add("Gurugao");
		
		 Iterator<String> itr= list.iterator();
		 
		 while(itr.hasNext())
		 {
			 System.out.println(itr.next());
			 list.add("Mumbai");
		 }
		 System.out.println(list);

	}

}
