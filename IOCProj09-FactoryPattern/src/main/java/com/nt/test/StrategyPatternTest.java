package com.nt.test;

import com.nt.factory.FlipKart;

public class StrategyPatternTest {

	public static void main(String[] args) {
		
		//get target class object
		
		try {
			FlipKart fpkt=FlipKartFactory.getInstance();
			String resultMsg=fpkt.Shopping(new String[] {"candle-0","flowers","ceack","wine"},new double[] {1000,2000.0,3000.0,5662.0});
			//display result
			System.out.println(resultMsg);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
