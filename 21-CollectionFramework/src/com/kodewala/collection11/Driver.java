package com.kodewala.collection11;

import java.util.HashMap;
import java.util.HashSet;

public class Driver {

	public static void main(String[] args) 
	{
		HashSet<String> set = new HashSet<String>();
		set.add("xyz"); // HashMap --> key = xyz, value --> dummy value
		System.out.println();
		
//		Storing key(will be unique) and value(can be duplicate)
		HashMap<String, String> map = new HashMap<String, String>(); // Default capacity --> 16
		
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "VPT");
		map.put("GJ", "GandhiNagar1");
		map.put("GJ", "GandhiNagar2");
		map.put("PB", "CG");
		map.put("HR", "CG");
		
		System.out.println(map);

	}

}
