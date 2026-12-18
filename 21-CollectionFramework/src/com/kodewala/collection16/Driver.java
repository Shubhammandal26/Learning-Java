package com.kodewala.collection16;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {

	public static void main(String[] args)  // will be executing by main thread
	{
		Map<String, Integer> productPriceMap = new HashMap<String, Integer>();
		
//		20k products(customer and reseller)
	    productPriceMap.put("iphone18", new Integer(180000)); // 200 thread are reading + Trs1 trying to update price
	    productPriceMap.put("samsung s20", new Integer(120000));
	    productPriceMap.put("LG 23", new Integer(34000));
	    productPriceMap.put("sony 2345", new Integer(250000));
	    
//	    reading (get(productKey)) --> customer Thread(Tc1)
//	    Writing --> reseller --> put(productKey, newPrice)
	    
	  Map<String, Integer> productPriceMapSync =  Collections.synchronizedMap(productPriceMap);
	  productPriceMapSync.put("iphone18", new Integer(180000)); // updating price
	  productPriceMapSync.get("iphone18"); // hold till price is update
	    

	}

}
