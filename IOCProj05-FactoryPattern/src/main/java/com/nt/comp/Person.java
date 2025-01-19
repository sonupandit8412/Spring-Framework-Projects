package com.nt.comp;

public abstract class Person {
	private String name;
	private String addres;
	private AadharDetails aadhat;
	
	public Person(String name, String addres, AadharDetails aadhat) {
		super();
		this.name = name;
		this.addres = addres;
		this.aadhat = aadhat;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", addres=" + addres + ", aadhat=" + aadhat + "]";
	}
	
	
}
