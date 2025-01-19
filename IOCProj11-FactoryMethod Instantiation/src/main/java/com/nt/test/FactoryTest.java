package com.nt.test;

import java.io.Reader;
import java.util.Calendar;
import java.util.Properties;

import javax.print.DocFlavor.READER;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;

public class FactoryTest {
	public static void main(String[]args){
	  //create IOC Container
		DefaultListableBeanFactory factory=new DefaultListableBeanFactory();
		XmlBeanDefinitionReader reader=new XmlBeanDefinitionReader(factory);
		reader.loadBeanDefinitions("com/nt/config/applicationContext.xml");
		
		//get spring bean class object
		Class clazz=factory.getBean("c1",Class.class);
		System.out.println("Class object data : "+clazz.toString()+" "+clazz.getClass());
		System.out.println("_____________________________________________________________");
		
		
		Calendar cal=factory.getBean("cal",Calendar.class);
		System.out.println("Class object data : "+cal.toString()+" "+cal.getClass());
		System.out.println("_____________________________________________________________");
		
		
		Properties props=factory.getBean("props",Properties.class);
		System.out.println("Class object data : "+props.toString()+" "+props.getClass());
		System.out.println("_____________________________________________________________");
		
		String ss=factory.getBean("s2",String.class);
		System.out.println("Class object data : "+ss.toString()+" "+ss.getClass());
		System.out.println("_____________________________________________________________");
		
		StringBuffer sb=factory.getBean("s3",StringBuffer.class);
		System.out.println("Class object data : "+sb.toString()+" "+sb.getClass());
		System.out.println("_____________________________________________________________");
		
		
		
    }
}