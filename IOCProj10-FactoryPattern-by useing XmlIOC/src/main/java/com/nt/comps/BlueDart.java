package com.nt.comps;

public class BlueDart implements Courier{

	public BlueDart() {
		System.out.println("BlueDart :: 0-param cons");
	}
   public String deliver(int oid) {
	   return oid+" order is assignes to BlueDart for delevery";
   }
      
}
