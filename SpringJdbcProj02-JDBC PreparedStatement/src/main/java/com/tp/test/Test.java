package com.tp.test;

import java.util.Scanner;

import org.springframework.context.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tp.beans.Employee;
import com.tp.beans.EmployeeDAO;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("com/tp/conf/applicationContext.xml");
		EmployeeDAO dao=(EmployeeDAO) context.getBean("ed");
		
		dao.saveEmployeeByPreparedStatement(new Employee(100,"yyyy",8500));
	}

}
