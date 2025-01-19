package com.nt.beans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("fpkt")

public final class Flipkart {
    @Autowired
    @Qualifier("bDart")
	private Courier courier;
	
	public Flipkart() {
		System.out.println("Flipkart::0-param cons");
	}
	public String Shopping(String items[],double price[]) {
		System.out.println("Flipkart.Shopping()");
		//call bin amount
		double billAmt=0.0;
		for(double p:price) {
			billAmt+=p;
		}
		//Generated id
		int oid=new Random().nextInt(10000);
		String msg=courier.deliver(oid);
		return Arrays.toString(items)+" are perchesed having bill amount "+billAmt+"---->"+msg;
	}
}
