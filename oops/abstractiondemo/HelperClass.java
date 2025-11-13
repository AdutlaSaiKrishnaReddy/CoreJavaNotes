package com.java.oops.abstractiondemo;

public class HelperClass {
	
	static A getA(){
		return new B();
	}
	
	A getA(B b){
		return new B();
	}
}
