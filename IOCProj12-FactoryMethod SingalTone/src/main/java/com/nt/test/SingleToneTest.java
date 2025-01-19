package com.nt.test;

public class SingleToneTest {

	public static void main(String[] args) {
		Printer p1=Printer.getInstance();
		Printer p2=Printer.getInstance();
		p1.Print("Hellow");
        p2.Print("Hi");
        System.out.println(p1.hashCode()+"      "+p2.hashCode());
        System.out.println("p1==p1?   "+(p1==p2));
	}

}
