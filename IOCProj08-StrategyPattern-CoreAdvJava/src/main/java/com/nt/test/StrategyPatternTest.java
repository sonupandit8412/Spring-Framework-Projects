package com.nt.test;

import com.nt.factory.FlipKart;
import com.nt.factory.FlipKartFactory;

public class StrategyPatternTest {

	public static void main(String[] args) {
		//get target class object
		FlipKart fpkt=FlipKartFactory.getInstsnce("dtdc");
		String resultMsg=fpkt.Shopping(new String[]{"canddle","flawors","cacks","wine"},
				                    new double[]{1000.0,2000.0,1000.0,3000.0});
		System.out.println(resultMsg);

	}

}
