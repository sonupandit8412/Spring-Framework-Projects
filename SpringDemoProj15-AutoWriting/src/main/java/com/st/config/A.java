package com.st.config;

public class A {
    B b;
    A(){
    	System.out.println("a is created");
    }
	public B getB() {
		return b;
	}
	public void setB(B b) {
		this.b = b;
	}
	@Override
	public String toString() {
		return "A [b=" + b + "]";
	}
	
}
