package com.durga;

public class Student {
	
	private String name;
	private int rollno;
	private Address address;
	public void setName(String name) {
		this.name = name;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public void display() {
		
		System.out.println("Student Name is : " + name);
		System.out.println("Student Roll No. is : " + rollno);
		System.out.println("Student Address is : " + address);
	}

}
