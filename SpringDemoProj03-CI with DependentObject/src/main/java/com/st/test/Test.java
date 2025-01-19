package com.st.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;

import com.st.config.Employee;

public class Test {

	public static void main(String[] args) {
		//hold the name and location of sprint bean configuration
        FileSystemResource resource=new FileSystemResource("src/main/java/com/st/xml/applicationContext.xml");
        XmlBeanFactory factory=new XmlBeanFactory(resource);
        Employee emp=(Employee) factory.getBean("e");
        System.out.println(emp);
	}

}
