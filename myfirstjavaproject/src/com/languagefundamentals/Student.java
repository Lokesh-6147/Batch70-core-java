package com.languagefundamentals;

public class Student {

	static String college_name = "Vcube";
	static int college_id = 111;
	
	
	int student_id;
	String student_name;
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		System.out.println("main method started");
		Student s1 = new Student();
		System.out.println(s1.student_id);	
		System.out.println(s1.student_name);
		
		
		
	}
	void show$() {
		System.out.println("Show method called");
		}
	}
