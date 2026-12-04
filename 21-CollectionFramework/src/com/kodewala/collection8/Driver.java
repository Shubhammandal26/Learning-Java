package com.kodewala.collection8;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) 
	{
		Student s1 = new Student("Amit", "kumar", "am@gmail.com");
		Student s2 = new Student("Aman", "mahato", "aman@gmail.com");
		Student s3 = new Student("Shivam", "Jena", "shivam@gmail.com");
		Student s4 = new Student("ram", "kumar", "ram@gmail.com");
		
		Set<Student> set = new HashSet<Student>();
		
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		
		System.out.println(set.size());
		

	}

}
