package com.nt.beans;

import org.springframework.stereotype.Component;

@Component("dtdc")
public final class DTDC implements Courier{
     public DTDC() {
    	 System.out.println("DTDC::0-Param constructor");
     }

	@Override
	public String deliver(int old) {
		// TODO Auto-generated method stub
		return old+" order is assined to DTDC for Delevery";
	}
}