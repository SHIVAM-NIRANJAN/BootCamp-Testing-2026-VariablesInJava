package com.coforge.variables;

public class C_03_InstanceVariable {
	public int rollNum;
	public String name;
	public int totalMarks;
	public int number;
	

	public static void main(String[] args) {
		
		C_03_InstanceVariable in = new C_03_InstanceVariable();
		in.rollNum= 100098;
		in.name ="shivam";
		in.totalMarks = 480;
		in.number = 10012;
		
		System.out.println(in.rollNum);
		System.out.println(in.name);
		System.out.println(in.totalMarks);
		System.out.println(in.number);
		

	}

}
