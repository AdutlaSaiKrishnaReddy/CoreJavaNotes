package com.java.generics;

public class StudentInfo<T> {
	
	private T value;
	
	public void set(T value) {
		this.value = value;
	}
	
	public T get() {
		return value;
	}

	public static void main(String[] args) {
		
		StudentInfo<Integer> id = new StudentInfo<>();
		id.set(100);
		System.out.println(id.get());
		
		StudentInfo<String> name = new StudentInfo<>();
		name.set("Krishna");
		System.out.println(name.get());

	}
}
