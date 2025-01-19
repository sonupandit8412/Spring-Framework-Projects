package com.nt.factory;

import com.nt.comps.BlueDart;
import com.nt.comps.Courier;
import com.nt.comps.DTDC;

public class FlipKartFactory {
       //factory pattern
	public static FlipKart getInstsnce(String ct) {
		//create dependent class object
		Courier courier=null;
		if(ct.equalsIgnoreCase("dtdc")) {
			courier=new DTDC();
	}
		else if(ct.equalsIgnoreCase("blueDart")) {
			courier =new BlueDart();
		}
		else{
			throw new IllegalArgumentException("Invalid courrier tye");
		}
		//create target class object
		FlipKart fpkt=new FlipKart();
		
		//assign dependent class obj to target class
		fpkt.setCourier(courier);
		return fpkt;
		
	}
}
