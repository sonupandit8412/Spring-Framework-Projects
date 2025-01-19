package com.nt.beans;

import java.lang.reflect.Constructor;

public class ReflectionAPI {

	public static void main(String[] args) throws Exception {
		//load the class at runtime
		Class c=Class.forName("com.nt.beans.Test");
		
		//create object dynamically
		Object obj1=c.newInstance();
		System.out.println(obj1.toString());
		System.out.println("----------------------------");
		
		Constructor cons[]=c.getDeclaredConstructors();
		Object obj2=cons[0].newInstance();        //0-param
		System.out.println("Obj2:: "+obj2.toString());
		System.out.println("---------------------------");
		
		
		Object obj3=cons[1].newInstance(10,20);  //2-param constructor
		System.out.println("Obj3:: "+obj3.toString());
	}

}
