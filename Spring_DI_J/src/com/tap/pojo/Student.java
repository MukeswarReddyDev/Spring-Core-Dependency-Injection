package com.tap.pojo;

public class Student {
	
	
	
	private int id;
	private String name;
	private String email;
	private int marks;
	private Address address;
	
	public Student()
	{
		
	}

	public Student(int id, String name, String email, int marks, Address address) {
		
		super();
		//System.out.println("Constructor is called");
		this.id = id;
		this.name = name;
		this.email = email;
		this.marks = marks;
		this.address = address;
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

	public void setAddress(Address address) {
		//System.out.println("Setter is called");
		this.address = address;
	}

	@Override
	public String toString() {
		return id + " " + name + " " + email +  " " + marks + " " + address;
	}
	
	

}
