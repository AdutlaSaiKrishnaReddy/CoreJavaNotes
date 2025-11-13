package com.java.oops.abstractiondemo;

public class Test {

	public static void main(String[] args) {
		
		A a1 = HelperClass.getA();
		a1.bike();
		
		HelperClass hc = new HelperClass();
		A a2 = hc.getA(new B());
		a2.bike();
	}
}
