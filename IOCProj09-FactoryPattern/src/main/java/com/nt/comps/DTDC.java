package com.nt.comps;

public class DTDC implements Courier {
      public DTDC() {
    	  System.out.println("DTDC: 0-Params constructor");
      }
      public String deliver(int oid) {
    	  return oid+" order id order is assigned to DTDC for Delivery";
      }
}
