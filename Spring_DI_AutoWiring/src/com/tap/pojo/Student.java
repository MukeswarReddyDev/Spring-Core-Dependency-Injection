package com.tap.pojo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	
	private int id;
	private String name;
	private String email;
	private int marks;
	
	@Autowired
	@Qualifier("addrId2")
	private Address address;
	
	@Autowired
	private Friends frd;
	
	public Student()
	{
		
	}

	public Student(int id, String name, String email, int marks) {
		
		super();
		
		this.id = id;
		this.name = name;
		this.email = email;
		this.marks = marks;
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public Address getAddress() {
		return address;
	}
	
	public Friends getFrd() {
		return frd;
	}

	
	

	@Override
	public String toString() {
		return id + " " + name + " " + email +  " " + marks + " " + address +" " + frd;
	}
	
	

}



