package com.nt.test;

public class Printer {
      private static Printer instance;
      
      private Printer() {
    	  System.out.println("0-param constructor");
      }
      
      //static factory method having singleton
      public static Printer getInstance() {
    	  if(instance==null) {
    		  instance=new Printer();
    	  }
		return instance;
      }
      //b.method
      public void Print(String msg) {
    	  System.out.println(msg);
      }
}
