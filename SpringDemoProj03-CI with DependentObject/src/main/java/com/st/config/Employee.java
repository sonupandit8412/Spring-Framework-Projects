package com.st.config;

public class Employee {
     private int id;
     private String name;
     private Address address;    //

     public Employee() {
    	 System.out.println("Employee:: 0-param constructor");
     }

	public Employee(int id, String name, Address address) {
		
		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	public String toString() {
		return "id : " + id + " \nname : " + name + " \naddress : " + address;
	}
     
     
}
