package com.java.strings;


public class StringsDemo {
	
	/* String is a non-primitive data type which is used to store immutable character sequence, since 1.0.
	 * 
	 * why string are immutable in java.
	 * - all String literals are implemented as instance of String class,
	 *   which means every time the String literal is created new object is created. 
	 *   
	 * String constant pool:
	 * also known as SCP is memory space which is used to store String literals created with "".
	 * When a new String literal is created with a value that already exists in the String Constant Pool (SCP),
	 * the reference variable points to the existing String object in the pool instead of creating a new one. 
	 * 
	 * ex: 
	 * 
	 * String name1 = "krishna"; // created using string literal stored in SCP.
	 * 
	 * String name2  = "krishna";  // name2 refers to the "krishna" which already present in SCP referred by name.
	 * 
	 * System.out.println(name==name2); //true → because "krishna" is referred by same object.
	 * 
	 * String non constant pool:
	 * also known as SNCP is memory space which is used to store String literals created with new keyword -> new String("Krishna").
	 * 
	 * ex:
	 * 
	 * String name3 = new String("Krishna");
	 * 
	 * System.out.println(name3 == name1) // false → because name3 reference to different address where as name refers to address in SCP.
	 * 
	 * *** Note: intern() method.
	 *  
	 *  intern() method is used to send the literals from SNCP area to SCP.
	 * 
	 * 
	 * 
	 */

	public static void main(String[] args) {
		// different ways to create a string.

		// 1) using string literal → "".
		String name1 = "krishna";

		// 2) using new keyword → new String([""]);
		String name2 = new String("krishna");
		
		System.out.println(name1 == name2); // false.
		
		String name3 = "krishna";
		System.out.println(name1 == name3); // true;
		
		System.out.println(name1 == name2.intern()); // temporarily moved.
		
		System.out.println(name1 == name2); // false;


		// some common methods.

//		String aboutMe = " My name is Adutla Sai Krishna Reddy,\tyou can call me Krishna ";
//		
//		System.out.println("charAt() : "+aboutMe.charAt(11));
//		System.out.println("codePointAt() : "+aboutMe.codePointAt(0));
//		System.out.println("codePointBefore() : "+aboutMe.codePointBefore(2));
//		System.out.println("compareTo() : "+name.compareTo(name2));
//		System.out.println("compareToIgnoreCase() : "+name2.compareToIgnoreCase(name));
//		System.out.println("concat() : "+name.concat(" Reddy"));
//		System.out.println("contains() : "+aboutMe.contains("Krishna"));
//		
//		System.out.println("contentEquals() : "+name.contentEquals(firstName));
//		System.out.println("endsWith : "+aboutMe.endsWith("Krishna"));
//		System.out.println("equals() : "+name.equals(name2));
//		System.out.println("equalsIgnoreCase() : "+name.equalsIgnoreCase(name2));
//		
//		String details = "My name is %s.I belong to %dr java batch";
//		System.out.println("formated() : "+details.formatted(name,65));
//		
//		System.out.println("hashCode() : "+aboutMe.hashCode());
//		System.out.println("indent() : "+aboutMe.indent(3));
//		System.out.println("indexOf() : "+aboutMe.indexOf('y'));
//		System.out.println("indexOf() : "+aboutMe.indexOf(firstName, 35));
//		System.out.println("intern() used with .equals(): "+name.intern().equals(firstName));
//		
//		
//		System.out.println("isEmpty() : "+aboutMe.isEmpty());
//		
//		String blank = "   ";
//		System.out.println("isBlank() : "+blank.isBlank());
//		
//		System.out.println("lastIndexOf() : "+aboutMe.lastIndexOf('K'));
//		System.out.println("length() : "+aboutMe.length());
//		System.out.println("Krishna@9607".matches("[A-Za-z\\d@$!%*?&]{8,}"));
//		
//		System.out.println("repeat() : "+aboutMe.repeat(2));
//		System.out.println("replace() : "+aboutMe.replace('K','C' ));
//		System.out.println("replaceFirst() : "+aboutMe.replaceFirst("Krishna", "Charan"));
//		System.out.println("startsWith() : "+aboutMe.startsWith("My"));
//		System.out.println("strip() : "+aboutMe.strip());
//		
//		System.out.println("substring() : "+aboutMe.substring(0));
//		System.out.println("substring() : "+aboutMe.substring(1, 4));
//		
//		char[] ch = aboutMe.toCharArray();
//		System.out.println(Arrays.toString(ch));
//		
//		System.out.println("toLowerCase() : "+aboutMe.toLowerCase());
//		System.out.println("toUpperCase() : "+aboutMe.toUpperCase());
//		System.out.println(aboutMe.translateEscapes());
//		
//		System.out.println(aboutMe.trim());
//		
//		String message = String.join("-", "Java", "is", "cool");
//		System.out.println(message);
//		
//		System.out.println(String.valueOf(1234));
//		
//
//		String words[] = aboutMe.split(" ");  
//		System.out.println(Arrays.toString(words));
	}
}
