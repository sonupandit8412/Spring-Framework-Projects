package com.nt.test;
import java.util.Locale;
import org.springframework.cglib.core.Local;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringI18Test {

	public static void main(String[] args) {
		//create IOC container
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/nt/config/applicationContext.xml");
        //Get massage from properties file
		Locale local=new Locale(args[0],args[1]);
		String msg1=ctx.getMessage("wish.msg",new String[] {},local);
		String msg2=ctx.getMessage("bye.msg",new String[] {},local);
		
		//print message
		System.out.println(msg1+"  "+msg2);
	}

}
