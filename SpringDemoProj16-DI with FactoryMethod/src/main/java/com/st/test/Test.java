package com.st.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import com.st.config.A;

public class Test {

	public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("com/st/xml/applicationContext.xml");
        A a1=(A) context.getBean("a");

        //		ClassPathResource resource=new ClassPathResource("com/st/xml/applicationContext.xml");
//		XmlBeanFactory factory=new XmlBeanFactory(resource);
//		A a1=(A) factory.getBean("a");
		System.out.println(a1);
	}

}
