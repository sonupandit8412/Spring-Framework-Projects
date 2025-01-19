package com.nt.test;

import com.nt.comp.Customer;
import com.nt.comp.Employee;
import com.nt.comp.Student;

public class FactoryPersonSolution {

	public static void main(String[] args) {
		//use factory create employee class object
		try {
			Employee emp=PersionFactory.getPerson(Employee.class);
			System.out.println(emp);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("_________________________________________");
        try {
			Customer cust=PersionFactory.getPerson(Customer.class);
			System.out.println(cust);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("_________________________________________");
        try {
			Student stud=PersionFactory.getPerson(Student.class);
			System.out.println(stud);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
