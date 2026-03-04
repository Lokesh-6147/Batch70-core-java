package com.javaintro;

public class Employee {
	static String orgName= "Vcube";
	static int orgId = 111;
	
	int empId;
	String empName;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(orgName);
		System.out.println(orgId);
		
		Employee e1 = new Employee();
		
		System.out.println("Employee1 Info");
		
		e1.empId = 1;
		e1.empName= "Srikanth";
		System.out.println("Employee Id : " + e1.empId);
		System.out.println("Employee Name : " + e1.empName);
		
		
		orgId = 222;
		orgName = "vss";
		
		Employee e2 = new Employee();
		e2.empId = 2;
		e2.empName= "Srinath";
		
		System.out.println("Employee2 Info");
		System.out.println(orgName);
		System.out.println(orgId);
		System.out.println("Employee Id : " + e2.empId);
		System.out.println("Employee Name : " + e2.empName);
	}
	

}
