package com.nt.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

import com.nt.beans.Student;

public class SetterInjection {
        public static void main(String[]args) {
        	ClassPathResource res=new ClassPathResource("com/nt/conf/applicationContext.xml");
    		
    		//ClassPathResource res=new ClassPathResource("applicationContext.xml");
    		
    		//create Bean factory Spring container (IOC container)
    		XmlBeanFactory factory=new XmlBeanFactory(res);

    		//get target spring bean classes object with dependent spring bean classes
    		Object object=factory.getBean("st");
    		
    		//type casting 
    		Student genrator=(Student) object;
    		System.out.println(genrator);
    		
    		
    	}
        
	
}
