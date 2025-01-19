package com.nt.factory;

import java.util.Arrays;
import java.util.Random;

import com.nt.comps.Courier;

public final class FlipKart {
	//Has-A PROPERTY Rul-1
	private Courier courier;
	
	public FlipKart() {
		System.out.println("Flipkart:: 0-param");
	}
	
	public void setCourier(Courier courier) {
		System.out.println("flipkart.setCurier(_)");
		this.courier=courier;
	}
	
	public String Shopping(String items[],double price[]) {
		System.out.println("FlipKart Shopping");
		//call bill amount
		double billAmt=0.0;
		for(double p:price) {
			billAmt+=p;
		}
		//genraye order Id
		int oid=new Random().nextInt(100000);
		//use qurrier
		String msg=courier.deliver(oid);
		return Arrays.toString(items)+" are purased having bill amount "+
				      billAmt+"------> "+msg;
	}
}
