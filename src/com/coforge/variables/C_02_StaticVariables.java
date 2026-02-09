package com.coforge.variables;

public class C_02_StaticVariables {
	
	private static int radius;
	private static final double pi=3.14;

	public static void main(String[] args) {
		radius=3;
		System.out.println("Circumference of a circle is :" + 2*pi*radius);

	}

}
