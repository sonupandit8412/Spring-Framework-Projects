package com.tp.test;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tp.beans.Employee;
import com.tp.beans.EmployeeDAO;

public class Test {

	public static void main(String[] args) {
		   ApplicationContext ctx=new ClassPathXmlApplicationContext("com/tp/conf/applicationContext.xml");  
		    EmployeeDAO dao=(EmployeeDAO)ctx.getBean("edao");  
		    List<Employee> list=dao.getAllEmployees();  
		          
		    list.forEach(System.out::println); 
	          
	}

}
