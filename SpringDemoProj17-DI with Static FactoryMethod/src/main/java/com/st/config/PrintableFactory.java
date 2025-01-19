package com.st.config;

public class PrintableFactory {
       public static Printable getPrintable() {
    	   //return new B();
		return new B();//return any one Instance either A() or B();
      
       }
}
