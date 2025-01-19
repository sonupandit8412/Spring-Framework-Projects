package com.nt.test;

import com.nt.comp.AadharDetails;
import com.nt.comp.Customer;
import com.nt.comp.Employee;
import com.nt.comp.Person;
import com.nt.comp.Student;

public class ClientFactory {

	public static void main(String[] args) {
		//creaye AadharDetails object
		AadharDetails details=new AadharDetails(4578124L,20,894750216);
        System.out.println(details);
        System.out.println("----------------------------------------");
        
        Person emp=new Employee("Sonu","siwan",details,"Hcl",8965.55);
        System.out.println(emp);
        System.out.println("----------------------------------------");
        
        Person stu=new Student("Ramesh","Vigag",details,"java",112);
        System.out.println(stu);
        System.out.println("----------------------------------------");
        
        Person cus=new Customer("Munna","Bihar",details,145,586842.25007);
        System.out.println(cus);
	}

}
