package com.nt.test;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;

import com.nt.beans.A;

public class CircularInjectionTest {
      public static void main(String[] args) {
		  //create ioc container
    	  FileSystemResource res=new FileSystemResource("src/main/java/com/nt/conf/applicationContext.xml");
    	  //ClassPathResource res=new ClassPathResource("com/nt/conf/applicationContext.xml");
    	  
    	  XmlBeanFactory factory=new XmlBeanFactory(res);
    	
    	//get spring bean class obj ref
    	A a1=(A)factory.getBean("a1");
    	System.out.println(a1);
	} 
}
 