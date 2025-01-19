package com.nt.beans;

import org.springframework.stereotype.Component;

@Component("fFlit")
public final class FirstFlight implements Courier {
      public FirstFlight() {
    	  System.out.println("FirstFlight::0-param constructor");
      }

	@Override
	public String deliver(int old) {
		// TODO Auto-generated method stub
		return old+" order is assined to FirstFlight for Delevery";
	}
      
}
