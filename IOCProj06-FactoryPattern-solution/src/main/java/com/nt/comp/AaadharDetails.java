package com.nt.comp;

public class AaadharDetails {
     private long aadharno;
     private int age;
     private long mobile;
	public AaadharDetails(long aadharno, int age, long mobile) {
		
		System.out.println("AadharDetails:: 3-param comstructor");
		this.aadharno = aadharno;
		this.age = age;
		this.mobile = mobile;
	}
	@Override
	public String toString() {
		return "AaadharDetails [aadharno=" + aadharno + ", age=" + age + ", mobile=" + mobile + "]";
	}
     
     
}
