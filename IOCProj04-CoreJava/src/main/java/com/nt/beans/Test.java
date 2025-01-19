package com.nt.beans;

public class Test {
     private int a;
     private int b;
     
     public Test() {
    	 System.out.println("Test:: 0-param construction");
     }
     //alter+sift+s,o
     public Test(int a,int b) {
    	 System.out.println("Test:: 2-param constructor");
    	 this.a=a;
    	 this.b=b;
     }
     
	@Override
	public String toString() {
		return "Test [a=" + a + ", b=" + b + "]";
	}
     
}
