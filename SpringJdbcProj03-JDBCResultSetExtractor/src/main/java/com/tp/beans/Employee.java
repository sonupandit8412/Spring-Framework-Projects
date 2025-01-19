package com.tp.beans;

public class Employee {
    public int id;
    public String name;
    public float salary;

	
	  public Employee() {
		 // System.out.println("Employee::0-param Constructor");
		  }
	 
	public Employee(int id, String name, float salary) {
		System.out.println("Employee::3-param Constructor");
		this.id = id;
		this.name = name;
		this.salary = salary;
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
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
    
    
}
