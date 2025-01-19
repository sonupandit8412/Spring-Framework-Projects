package com.nt.test;

import java.lang.reflect.Constructor;

public class ReflectionAPI_PrivateAccess_Instantation {

	public static void main(String[] args) {
		//Test t=new Test();       //invalid
		try {
			//load the class runtime
			Class c=Class.forName("com.nt.test.Test");
			Constructor cons[]=c.getDeclaredConstructors();
			System.out.println(cons.length);
			cons[0].setAccessible(true);
			Object obj2=cons[0].newInstance();   //useing 0-param
			System.out.println("Obj2 : "+obj2.toString());
			
			System.out.println("___________________________________");
			cons[1].setAccessible(true);
			Object obj3=cons[1].newInstance(10,20);
			System.out.println("Obj3 : "+obj3.toString());
		}
         catch(Exception e) {
        	 e.printStackTrace();
         }
	}

}
