package com.nt.comp;

public class Person {
     private String name;
     private String addres;
     private AaadharDetails aadhar;
     
	public Person(String name, String addres, AaadharDetails aadhar) {
		System.out.println("Person:: 3-param comstructor");
		this.name = name;
		this.addres = addres;
		this.aadhar = aadhar;
	}
	
	@Override
	public String toString() {
		return "Person [name=" + name + ", addres=" + addres + ", aadhar=" + aadhar + "]";
	}
     
     
}
