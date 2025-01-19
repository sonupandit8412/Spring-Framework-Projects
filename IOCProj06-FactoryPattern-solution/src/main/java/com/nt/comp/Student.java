package com.nt.comp;

public class Student extends Person {
       private String course;
       private int rollno;
	public Student(String name, String addres, AaadharDetails aadhar, String course, int rollno) {
		super(name, addres, aadhar);
		System.out.println("Student:: 5-param comstructor");
		this.course = course;
		this.rollno = rollno;
	}
	@Override
	public String toString() {
		return super.toString()+"Student [course=" + course + ", rollno=" + rollno + "]";
	}
       
       
}
