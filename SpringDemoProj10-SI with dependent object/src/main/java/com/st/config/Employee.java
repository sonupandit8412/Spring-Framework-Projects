package com.st.config;

public class Employee {
    private int id;
    private String name;
    private Addres addres;
    
    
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

	public Addres getAddres() {
		return addres;
	}

	public void setAddres(Addres addres) {
		this.addres = addres;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "] " + addres + "]";
	}
    
	
}
