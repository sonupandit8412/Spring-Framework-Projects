package com.st.test;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;

import com.st.config.Employee;

public class Test {

	public static void main(String[] args) {
		FileSystemResource resourse=new FileSystemResource("src/main/java/com/st/xml/applicationContext.xml");
		XmlBeanFactory factory=new XmlBeanFactory(resourse);
        //Object obj=factory.getBean("employee");
        Employee emp=(Employee)factory.getBean("employee");
        System.out.println(emp);
            
	}

}
