package com.st.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;

import com.st.config.Question;

public class Test {

	public static void main(String[] args) {
		//load the name and location of spring bean configration
		FileSystemResource resource=new FileSystemResource("src/main/java/com/st/xml/applicationContext.xml");
		XmlBeanFactory factory=new XmlBeanFactory(resource);
		Question qu=(Question) factory.getBean("q");
        System.out.println(qu);
	}

}
