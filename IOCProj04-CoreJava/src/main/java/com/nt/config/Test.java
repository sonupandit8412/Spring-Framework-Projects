package com.nt.config;

public class Test {
     private int a;
     private int b;
     
     private Test() {
    	 System.out.println("Test:: 0-param constructor(private)");
     }
     private Test(int a, int b) {
    	 System.out.println("Test:: 2-param constructor(privae)");
    	 this.a=a;
    	 this.b=b;
     }
	@Override
	public String toString() {
		return "Test [a=" + a + ", b=" + b + "]";
	}
    
}
