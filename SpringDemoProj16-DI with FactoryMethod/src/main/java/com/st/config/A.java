package com.st.config;

public class A {
     private static final A obj=new A();
     private A() {
    	 System.out.println("Private Constructor");
     }
     
     public static A getA() {
    	 System.out.println("Factory Method");
    	 return obj;
     }

	@Override
	public String toString() {
		return "Hello User";
	}
     
}
