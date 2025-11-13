package com.java.oops.encapsultation;

public class Student {

	private int id;
	private String name;
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name; 
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	
	public static void main(String[] args) {
		Student s = new Student();
		s.setId(31651);
		s.setName("krishna");
		System.out.println(s.getId());
		System.out.println(s.getName());
	}

}
