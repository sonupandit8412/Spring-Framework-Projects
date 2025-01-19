package com.tp.test;

import org.springframework.context.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tp.beans.Employee;
import com.tp.beans.EmployeeDAO;

public class Test {

	public static void main(String[] args) {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("com/tp/conf/applicationContext.xml");
        
		EmployeeDAO dao=(EmployeeDAO) ctx.getBean("edao");
		int status=dao.saveEmployee(new Employee(107,"Amit",35000));
		System.out.println(status);
		
		int status1=dao.updateEmployee(new Employee(120,"Sunil",15000)); 
	    System.out.println(status1); 
	     
	          
	    Employee e=new Employee(); 
	    e.setId(120); 
	    int status3=dao.deleteEmployee(e); 
	    System.out.println(status3);  
	    
		
		
	}

}
