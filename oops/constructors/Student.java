package com.java.oops.constructors;

public class Student {
	
	String name;
	int marks;

	Student(){
		name = "krishna";
		marks = 95;
	}
	
	Student(String name, int marks){
		this.name = name;
		this.marks = marks;
	}
	
	Student(Student s1){ // copy constructor is also known as constructor cloning.
		name = s1.name;
		marks = s1.marks;
	}
	
	public String toString() {
		return "name: "+name+" marks : "+marks;
	}
	
	
	
	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println(s1.toString());
		
		Student s2 = new Student("Charan", 96);
		System.out.println(s2);
		
		Student s3 = new Student(new Student("Susanth", 100));
		System.out.println(s3);
	}
}
