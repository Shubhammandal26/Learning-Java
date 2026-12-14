package com.kodewala.collection12;

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class Driver {

	public static void main(String[] args) 
	{
	 TreeMap<Employee, String> tm = new TreeMap<Employee, String>();
	 
	 tm.put(new Employee("Amit", "EMP101"), "Amit");
	 tm.put(new Employee("Aman", "EMP102"), "Aman");
	 tm.put(new Employee("Ram", "EMP103"), "Ram");
	 tm.put(new Employee("Mohit", "EMP104"), "Mohit");
	 tm.put(new Employee("Pappu", "EMP105"), "Pappu");
	 tm.put(new Employee("Pappu", "EMP105"), "Pappu");
	 
	 System.out.println(tm.size());
	 
	 for(Map.Entry<Employee, String> emp : tm.entrySet()) 
	 {
	 System.out.println(emp.getKey() + ", " + emp.getValue());
	 }
	}

}

 class Employee implements Comparable<Employee>
 {
	 String name;
	 String id;
	 
	 public Employee(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	 }

	 @Override
	 public int hashCode() {
		return Objects.hash(id, name);
	 }

	 @Override
	 public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(id, other.id) && Objects.equals(name, other.name);
	 }

	 @Override
	 public int compareTo(Employee o) 
	 {
		return this.id.compareTo(o.id);
	 }

	 @Override
	 public String toString() {
		return "Employee [name=" + name + ", id=" + id + "]";
	 }
	 
	 

 }
