package com.st.test;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.cglib.proxy.Factory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import com.st.config.Question;

public class Test {

	public static void main(String[] args) {
		//load the file and location of configuration file
	    Resource r=new ClassPathResource("com/st/xml/applicationContext.xml");
	    //create bean IOC Container
	    BeanFactory factory=new XmlBeanFactory(r);
	    Question q=(Question) factory.getBean("qu");
	    System.out.println(q);
	}

}
