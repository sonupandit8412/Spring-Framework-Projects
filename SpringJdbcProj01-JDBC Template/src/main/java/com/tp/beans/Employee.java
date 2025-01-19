package com.tp.beans;

public class Employee {
     private int id;
     private String name;
     private double salary;
     
    

	public Employee(int id, String name, double salary) {
		System.out.println("Employee::3-param constructor");
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public Employee() {
		System.out.println("Employee::0-param constructor");
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
}
