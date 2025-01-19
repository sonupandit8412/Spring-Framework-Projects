package com.nt.test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import com.nt.comp.AadharDetails;
import com.nt.comp.Customer;
import com.nt.comp.Employee;
import com.nt.comp.Person;
import com.nt.comp.Student;

//factory pattern
public class PersionFactory {
      //static factory method(having generics)
	public static <T extends Person>T getPerson(Class<T>clazz) throws Exception{
		Constructor cons[]=clazz.getDeclaredConstructors();
		Object obj=null;
		
		if(clazz==Employee.class) {
			AadharDetails details=new AadharDetails(12456L,20,96857423);
			obj=cons[0].newInstance("raja","Banglor",details,"TCS",9684.23);
		}
		else if(clazz==Customer.class){
			AadharDetails details=new AadharDetails(45782L,21,785412487);
			obj=cons[0].newInstance("ramesh","vihar",details,5454,4875.56);
		}
		else if(clazz==Student.class) {
			AadharDetails details=new AadharDetails(4785412,31,98457612);
	        obj=cons[0].newInstance("suresh","delhi",details,"java",11);;
		}
		else {
			throw new IllegalArgumentException("Invaled Person type");
		}
		return (T)obj;
	}
}
