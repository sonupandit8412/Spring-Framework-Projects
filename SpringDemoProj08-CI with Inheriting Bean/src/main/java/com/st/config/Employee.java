package com.st.config;

public class Employee {
    private int id;
    private String name;
    private Addres addres;
    
    public Employee() {
    	System.out.println("Default");
    }

	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public Employee(int id, String name, Addres addres) {
		super();
		this.id = id;
		this.name = name;
		this.addres = addres;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", addres=" + addres + "]";
	}
    
	
}
