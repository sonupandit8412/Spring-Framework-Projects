package com.nt.beans;
import java.util.Date;
public class WishMassageGenerator {
         private Date date;

		public WishMassageGenerator() {
			System.out.println("WishMassageGenrator : 0-parameter");
		}
		
		//setter method supporting setter injection
		public void setDate(Date date) {
			System.out.println("WishMassageGenrator.setDate()");
			this.date=date;
		}
        //B.method
		public String genrateMassage(String user) {
			//get current hours of the day
			int hours=date.getHours();
			//gentete wish massage
			
			if(hours<12) { 
				return "Good Morning : "+user;
			}
			else if(hours<16) {
				return "Good Afternon : "+user;
			}
			else if(hours<20) {
				return "Good Evening : "+user;
			}
			else
				return "Good Night : "+user;
		}
		
         
         
         
}
