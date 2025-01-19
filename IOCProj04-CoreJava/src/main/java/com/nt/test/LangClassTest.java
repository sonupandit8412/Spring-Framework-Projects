package com.nt.test;

import java.util.Arrays;

import org.w3c.dom.Text;

public class LangClassTest {
 
	public static void main(String[] args) throws Exception{
		Class c1=Text.class;
		
		System.out.println("C1 object data : "+c1.toString()+"\nc1 object class Name : "+c1.getClass());
		System.out.println("Test class super class name : "+c1.getSuperclass());
		System.out.println("Test class implemented interface name : "+Arrays.toString(c1.getInterfaces()));

	}

}
