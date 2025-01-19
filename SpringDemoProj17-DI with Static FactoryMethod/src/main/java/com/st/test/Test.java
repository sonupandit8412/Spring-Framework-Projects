package com.st.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

import com.st.config.A;
import com.st.config.Printable;

public class Test {

	public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("com/st/xml/applicationContext.xml");
        Printable pr=(Printable) context.getBean("p");
		System.out.println(pr);
	}

}
 