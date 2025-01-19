package com.nt.beans;

public class B {
     private A a;
     
     public void setA(A a) {
    	 this.a=a;
    	 System.out.println("B.setA()");  	 
     }
      
//     public B(A a) {
//    	 this.a=a;
//    	 System.out.println("B: 1-param constructor");
//     }
     
     public String toString() {
    	 return "B[a]";
     }
}
