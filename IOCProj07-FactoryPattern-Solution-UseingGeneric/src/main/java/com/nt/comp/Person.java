package com.nt.comp;

public class Person {
     private String name;
     private String addres;
     private AadharDetails aadhar;
     
	public Person(String name, String addres, AadharDetails aadhar) {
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
