package com.st.test;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.*;

import com.st.config.Student;

public class Test {

	public static void main(String[] args) {
		//hold the name and location of spring bean configuration file 
		//FileSystemResource resource=new FileSystemResource("src/main/java/com/st/xml/applicationContext.xml");
		ClassPathResource resource=new ClassPathResource("com/st/xml/applicationContext.xml");
		
		//create Bean factory spring container(IOC container)
		BeanFactory factory=new XmlBeanFactory(resource);
		
		Object obj=factory.getBean("st");
        //Student st=(Student) factory.getBean("st");
        Student st=(Student) obj;
		System.out.println(st);
	}

}
