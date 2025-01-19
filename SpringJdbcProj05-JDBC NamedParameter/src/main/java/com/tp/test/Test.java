package com.tp.test;

import java.util.List;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import com.tp.beans.Employee;
import com.tp.beans.EmployeeDAO;

public class Test {

	public static void main(String[] args) {
		ClassPathResource r=new ClassPathResource("com/tp/conf/applicationContext.xml");
		BeanFactory factory=new XmlBeanFactory(r);
		EmployeeDAO dao=(EmployeeDAO) factory.getBean("edao");
		dao.save(new Employee(23,"Suresh",50000));
		System.out.println(dao);
	}
} 
