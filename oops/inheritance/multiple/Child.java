package com.java.oops.inheritance.multiple;

public class Child implements InterfaceA,InterfaceB{

	@Override
	public void methodA() {
		System.out.println("Method A from Interface A");
	}

	@Override
	public void methodB() {
		System.out.println("Method B from Interface B");
	}

}
