package com.st.config;

public class Addres {
    private String addresLine1,city,state,country;

	public String getAddresLine1() {
		return addresLine1;
	}

	public void setAddresLine1(String addresLine1) {
		this.addresLine1 = addresLine1;
	}

	public String getCity() {
		return city;
	}



	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}


	@Override
	public String toString() {
		return "Addres [addresLine1=" + addresLine1 + ", city=" + city + ", state=" + state + ", country=" + country
				+ "]";
	}
}
