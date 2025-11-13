package com.java.accessmodifiers.p2;

import com.java.accessmodifiers.p1.Student;

public class Teacher {

	public static void main(String[] args) {
		Student.displayFirstName("Sudeep");
		// Student.displayMobileNo("1234567890"); → can't access this method from different package without relation as it's access modifier is protected.
		// Student.displayMarks(95); → can't access this method from different package without relation it's access modifier is default.
		// Student.displayPassword("kasbjbsfas"); → can't access this method from different package without relation it's access modifier is private.  
	}

}
