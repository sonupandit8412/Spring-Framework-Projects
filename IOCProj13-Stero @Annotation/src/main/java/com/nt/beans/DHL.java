package com.nt.beans;

import org.springframework.stereotype.Component;

@Component("dhl")
public class DHL implements Courier{
       public DHL() {
    	   System.out.println("DTDC::0-param constructor");
       }

	@Override
	public String deliver(int old) {
		// TODO Auto-generated method stub
		return old+" order is assined to DHL for Delevery";
	};;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;
	 
}
