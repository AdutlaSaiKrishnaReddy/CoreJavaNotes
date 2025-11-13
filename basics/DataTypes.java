package com.java.basics;


// DataTypes: 

public class DataTypes {

	public static void main(String[] args) {
		byte smallNumber = 120;                // 1 byte → range: -128 to 127
        short shortNumber = 32000;             // 2 bytes → range: -32,768 to 32,767
        int age = 22;                          // 4 bytes → commonly used for integers
        long population = 7800000000L;         // 8 bytes → add 'L' for long literals
        float pi = 3.14f;                      // 4 bytes → add 'f' for float literals
        double cgpa = 8.754321;                // 8 bytes → double precision
        boolean isPassed = true;               // 1 bit  → true/false
        char grade = 'A';                      // 2 bytes → single character

        // Non-Primitive Data Type
        String name = "Sai Krishna";           // Sequence of characters (object)

        System.out.println("Byte Value: " + smallNumber);
        System.out.println("Short Value: " + shortNumber);
        System.out.println("Int Value (Age): " + age);
        System.out.println("Long Value (Population): " + population);
        System.out.println("Float Value (Pi): " + pi);
        System.out.println("Double Value (CGPA): " + cgpa);
        System.out.println("Char Value (Grade): " + grade);
        System.out.println("Boolean Value (Passed): " + isPassed);
        System.out.println("String Value (Name): " + name);

	}

}
