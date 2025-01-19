package com.nt.test;

import java.io.Reader;

import javax.print.DocFlavor.READER;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;

import com.nt.factory.FlipKart;

public class StrategyPatternTest {
	public static void main(String[]args){
		
		//create IOC Container
		DefaultListableBeanFactory factory=new DefaultListableBeanFactory();
	    XmlBeanDefinitionReader reader=new XmlBeanDefinitionReader(factory);
	    reader.loadBeanDefinitions("com/nt/config/applicationContext.xml");
        
        //get target Spring bean class object
        FlipKart fpkt=factory.getBean("fpkt",FlipKart.class);
        //invoke b.method
        String msg=fpkt.Shopping(new String[] {"shirt","trouser","belt"},new double[] {1000.0,2000.0,3000.0});
        System.out.println(msg);
}
}