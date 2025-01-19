package com.nt.beans;

import java.util.Date;

public class VoteEligiblityCheckingService {
      private String name;
      private int age;
      private Date verifiedOn;
      
	public VoteEligiblityCheckingService() {
		System.out.println("VoteEligiblityCheckingService::0-param");
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
    //init life cycle method
	public void MyInit() {
		System.out.println("VoteEligiblityCheckingService.setName()");
		verifiedOn=new Date();
		if(name==null || age<=0)
			throw new IllegalArgumentException("invalid input name/age");
	}
	
	//destroy life cycle method
	public void MyDestroy() {
		System.out.println("VoteEligiblityCheckingService.destroy()");
		name=null;
		age=0;
	}
	//B.method
	public String CheckVotingEligblity() {
		System.out.println("VoteEligiblityCheckingService.CheckVotingEligblity() "+verifiedOn);
		
		if(age>=18)
			return "Mr./miss/mrs. "+name+" your eligible for voting";    
		else
		return "Maaster "+name+" your not not eligible for voting";	
	}    
}
