package com.st.config;

public class PrintableFactory {
       public Printable getPrintable() {
    	   //return new B();
		return new A();//return any one Instance either A() or B();
      
       }
}
