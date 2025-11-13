package com.java.generics;

public class MathsOperations<N extends Number> {
	
	public int getSquareInteger(N value) {
		return value.intValue()*value.intValue();
	}

	public double getSquareDouble(N value) {
		return value.doubleValue() * value.doubleValue();
	}
	
	public static void main(String[] args) {
		
		MathsOperations<Integer> intMath = new MathsOperations<>();
		System.out.println(intMath.getSquareInteger(10));
		
		MathsOperations<Double> doubleMath = new MathsOperations<>();
		System.out.println(doubleMath.getSquareDouble(15.5));
	}

}
