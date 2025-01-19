package com.nt.comp;

public class Customer extends Person{
      private int itId;
      private double billAmot;
	public Customer(String name, String addres, AaadharDetails aadhar, int itId, double billAmot) {
		super(name, addres, aadhar);
		System.out.println("Customer:: 5-param comstructor");
		this.itId = itId;
		this.billAmot = billAmot;
	}
	@Override
	public String toString() {
		return super.toString()+"Customer [itId=" + itId + ", billAmot=" + billAmot + "]";
	}
      	
}
