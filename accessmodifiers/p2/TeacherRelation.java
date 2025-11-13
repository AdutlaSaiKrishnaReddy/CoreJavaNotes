package com.java.accessmodifiers.p2;

import com.java.accessmodifiers.p1.Student;

public class TeacherRelation extends Student {

	public static void main(String[] args) {
		Student.displayFirstName("Susanth");
		Student.displayMobileNo("1234567890"); //  can access this method from different package with relation using 'extends' as it's access modifier is protected.
		// Student.displayMarks(95); → can't access this method from different package without relation it's access modifier is default.
		// Student.displayPassword("kasbjbsfas"); → can't access this method from different package without relation it's access modifier is private. 
	}

}
