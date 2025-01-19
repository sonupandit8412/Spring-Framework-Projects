package com.nt.beans;

import org.springframework.stereotype.Component;

@Component("bDart")
public final class BlueDart implements Courier {
      public BlueDart() {
    	  System.out.println("BlueDart::0-param cond");
      }

	@Override
	public String deliver(int old) {
		// TODO Auto-generated method stub
		return old+" order is assined to BlueDart for Delevery";
	}
      
}
