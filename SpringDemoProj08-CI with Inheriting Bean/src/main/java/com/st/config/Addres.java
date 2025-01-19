package com.st.config;

public class Addres {
    private String addresLine1,city,state,country;

	public Addres(String addresLine1, String city, String state, String country) {
		super();
		this.addresLine1 = addresLine1;
		this.city = city;
		this.state = state;
		this.country = country;
	}

	@Override
	public String toString() {
		return "Addres [addresLine1=" + addresLine1 + ", city=" + city + ", state=" + state + ", country=" + country
				+ "]";
	}
}
