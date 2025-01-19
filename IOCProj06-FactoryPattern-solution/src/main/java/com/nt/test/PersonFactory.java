package com.nt.test;

import com.nt.comp.*;

//factory pattern
public class PersonFactory {
    //static factory pattern
	public static Person getPerson(String type) {
		Person per=null;
		AaadharDetails details;
		
		if(type.equalsIgnoreCase("emp")) {
			details=new AaadharDetails(45781245,20,968532174);
			per=new Employee("Raja","Hyderabad",details,"Nit",4512.78);
		}
		else if(type.equalsIgnoreCase("cust")) {
			details=new AaadharDetails(45127845,21,568941);
			per=new Customer("Anil","vizak",details,458,9000.02);
		}
		else if(type.equalsIgnoreCase("stud")) {
			details=new AaadharDetails(324561,22,895674150);
			per=new Student("Sonu","Siwan",details,"java",20);
		}
		else {
			throw new IllegalArgumentException("Invalid Person Type");
		}
		return per;
	}

}
