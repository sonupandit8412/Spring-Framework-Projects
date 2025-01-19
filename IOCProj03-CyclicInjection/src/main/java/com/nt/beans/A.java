package com.nt.beans;

public class A {
    private B b;  
	public void setB(B b) {
		System.out.println("A.setB()");
		this.b=b;
	}
//	public A(B b) {
//		this.b=b;
//	System.out.println("A: 1-param constructor");
//	} 
	
	@Override
	public String toString() {
		return  "A[b]";
	} 
	
}
