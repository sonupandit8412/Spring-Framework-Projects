package com.st.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

import com.st.config.Employee;


public class Test {

	public static void main(String[] args) {
		//hold the name and location of spring bean configuration in resource object
        ClassPathResource resource=new ClassPathResource("com/st/xml/applicationContext.xml");
        //Create Bean Factory IOC container
        XmlBeanFactory factory=new XmlBeanFactory(resource);
	    
        Employee qu=(Employee) factory.getBean("e1");
        System.out.println(qu);
	}

}
