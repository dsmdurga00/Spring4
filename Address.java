package com.durga;

public class Address {

	private String housename;
	private int housenumber;
	private int pincode;
	
	public String getHousename() {
		return housename;
	}
	public int getHousenumber() {
		return housenumber;
	}
	public int getPincode() {
		return pincode;
	}
	public void setHousename(String housename) {
		this.housename = housename;
	}
	public void setHousenumber(int housenumber) {
		this.housenumber = housenumber;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return housename + " " + housenumber + " " + pincode;
	}

}
