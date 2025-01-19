package com.nt.comp;

public class Employee extends Person{
       private String company;
       private double salary;
	public Employee(String name, String addres, AaadharDetails aadhar, String company, double salary) {
		super(name, addres, aadhar);
		System.out.println("Employee:: 5-param comstructor");
		this.company = company;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return super.toString()+"Employee [company=" + company + ", salary=" + salary + "]";
	}
       
       
}
