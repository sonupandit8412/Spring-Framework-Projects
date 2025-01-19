package com.tp.test;

import java.util.List;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.tp.beans.Employee;
import com.tp.beans.EmployeeDAO;

public class Test {

	public static void main(String[] args) {
		// ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext(""");
	    ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/tp/conf/applicationContext.xml");
		EmployeeDAO dao=(EmployeeDAO) ctx.getBean("edao");
	     List<Employee> list=dao.getAllEmployeeRowMapper();
	     //list.forEach(System.out::println);
	     for(Employee e:list)  
	         System.out.println(e);
	}
} 
