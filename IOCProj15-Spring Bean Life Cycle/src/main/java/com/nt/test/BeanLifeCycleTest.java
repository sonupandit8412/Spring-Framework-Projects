package com.nt.test;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.nt.beans.VoteEligiblityCheckingService;
public class BeanLifeCycleTest {

	public static void main(String[] args) {
		//create container
		ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("com/nt/config/applicationContext.xml");
        //get spring bean class object reference
		VoteEligiblityCheckingService service=ctx.getBean(VoteEligiblityCheckingService.class);
		
		//invoke the b.method
		String result=service.CheckVotingEligblity();
		System.out.println(result);
		
		//close container
		ctx.close();
	}
}
