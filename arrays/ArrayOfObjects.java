package com.java.arrays;

import java.util.Scanner;

class Student{
	int id;
	String name;
	double cgpa;
	
	Student(int id, String name, double cgpa){
		this.id = id;
		this.name = name;
		this.cgpa = cgpa;
	}
}

public class ArrayOfObjects {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Student arr[] = {new Student(31651, "Krishna", 9.13), new Student(31652, "Naveen", 9.5)};
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i].id+" "+arr[i].name+" "+arr[i].cgpa);
		}
		

	}

}
