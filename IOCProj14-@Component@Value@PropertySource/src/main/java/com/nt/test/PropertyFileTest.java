package com.nt.test;

import org.springframework.context.support.ClassPathXmlApplicationContext; 

import com.nt.comps.Employee;

public class PropertyFileTest {

	public static void main(String[] args) {
		//Create Application Content container
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext();
		
		//get Spring Bean class object
		Employee emp=ctx.getBean("emp",Employee.class);
		System.out.println(emp);
	}

}
