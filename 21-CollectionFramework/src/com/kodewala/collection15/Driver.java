package com.kodewala.collection15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class Driver {

	public static void main(String[] args) 
	{
//		1st
		List<String> list = new ArrayList<String>();
		list.add("Bangalore");
		list.add("Delhi");
//		2nd
		List<String> list1 = Arrays.asList("BLR", "DL", "AHM"); // asList is fixed in size it cannot modify
//		trying to modify it
		
//		list1.add("WB");
		list1.set(2,  "Mysore");
		System.out.println(list1);
		
		List<String> unmodifiableList = Collections.unmodifiableList(list); // Read only
		unmodifiableList.set(0, "something");

	}

}
