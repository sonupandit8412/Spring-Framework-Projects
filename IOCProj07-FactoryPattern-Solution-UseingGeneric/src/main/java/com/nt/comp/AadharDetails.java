package com.nt.comp;

public class AadharDetails {
     private long aadharno;
     private int age;
     private long mobile;
	public AadharDetails(long aadharno, int age, long mobile) {
		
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
