package com.kodewala.collection8;

public class Student 
{
	String firstName;
	String lastName;
	String email;
	
	public Student(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Student s = (Student)obj;
		return s.firstName.equals(this.firstName) && s.lastName.equals(this.lastName) && s.email.equals(this.email);
	}
	
	@Override
	public int hashCode()
	{
		return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
	}
	

}
