package com.nt.test;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.beans.Flipkart;

public class StreoTypeAnnotationTest {

	public static void main(String[] args) {
		//create IOC Container
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/nt/cfgs/applicationContext.xml");
		
		//get The Spring bean class object
		Flipkart fpkt=ctx.getBean("fpkt",Flipkart.class);
        
		//invoke b.method 
		String msg=fpkt.Shopping(new String[] {"shirt","trouser","belt"},new double[] {1000.0,300.32,5000.0});
		System.out.println(msg);
	}
}
