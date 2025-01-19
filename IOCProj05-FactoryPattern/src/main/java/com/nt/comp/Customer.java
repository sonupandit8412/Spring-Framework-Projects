package com.nt.comp;

public class Customer extends Person{
      private int txId;
      private double billAmount;
      
	public Customer(String name, String addres, AadharDetails aadhat, int txId, double billAmount) {
		super(name, addres, aadhat);
		System.out.println("Student:: 5-param constructor");
		this.txId = txId;
		this.billAmount = billAmount;
	}

	@Override
	public String toString() {
		return super.toString()+"Customer [txId=" + txId + ", billAmount=" + billAmount + "]";
	}
      
      
}
