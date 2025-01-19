package com.nt.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;

import com.nt.beans.WishMassageGenerator;

public class SetterInjection {

	public static void main(String[] args) {
		//hold the name and location of Spring bean configration
		//FileSystemResource res=new FileSystemResource("src/main/java/com/nt/cfgs/applicationContext.xml");
		
		ClassPathResource res=new ClassPathResource("com/nt/cfgs/applicationContext.xml");
		
		//ClassPathResource res=new ClassPathResource("applicationContext.xml");
		
		//create Bean factory Spring container (IOC container)
		XmlBeanFactory factory=new XmlBeanFactory(res);

		//get target spring bean classes object with dependent spring bean classes
		Object object=factory.getBean("wmg");
		
		//type casting 
		WishMassageGenerator genrator=(WishMassageGenerator) object;
		System.out.println("___________________________________");
		
		//invoke the buseness method
		String msg=genrator.genrateMassage(" Sonu Kumar Pandit");
		System.out.println("Wish Massage is "+msg);
	}

}
