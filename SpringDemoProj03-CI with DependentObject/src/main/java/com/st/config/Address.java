package com.st.config;

public class Address {
    private String city;
    private String state;
    private String contry;
	public Address(String city, String state, String contry) {
		
		this.city = city;
		this.state = state;
		this.contry = contry;
	}
	@Override
	public String toString() {
		return "\ncity : " + city + " \nstate : " + state + " \ncontry : " + contry ;
	}
    
    
}
