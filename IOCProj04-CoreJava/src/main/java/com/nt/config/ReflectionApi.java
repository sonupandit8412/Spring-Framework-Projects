package com.nt.config;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionApi {

	public static void main(String[] args) {
		try {
			
			//load the class runtime
			Class c=Class.forName("com.nt.config.Test");
			Constructor cons[]=c.getDeclaredConstructors();
			System.out.println(cons.length);
			cons[0].setAccessible(true);
			Object obj2=cons[0].newInstance();   //useing 0-param
			System.out.println("Obj2 : "+obj2.toString());
			
			System.out.println("___________________________________");
			cons[1].setAccessible(true);
			Object obj3=cons[1].newInstance(15,20);
			System.out.println("Obj3 : "+obj3.toString());
			
			
		} catch (ClassNotFoundException | SecurityException | InstantiationException | IllegalAccessException
				| IllegalArgumentException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
