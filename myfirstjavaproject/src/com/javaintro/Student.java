package com.javaintro;



public class Student {
	
	
	int sid ;
	String sname ;
	
	static int collegeId = 456;
	static String collegeName = "bvc";

	public static void main(String[] args) {
	
		System.out.println("main method started !!");
		System.out.println("Vcube related Information ");
		
		collegeId = 555;
		collegeName = "Vcube";
		// TODO Auto-generated method stub
		System.out.println("College Id : " + collegeId);
		System.out.println("College Name : " + collegeName);
		
		Student s1 = new Student();
		s1.sid = 18;
		s1.sname = "Virat";
		System.out.println("Student Id :" + s1.sid);
		System.out.println("Student Name : " + s1.sname);
		System.out.println("******Object1 info******");
		
		
		
		Student s2 = new Student();
		s2.sid = 45;
		s2.sname = "Rohit Sharma";
		System.out.println("CollegeId : " +collegeId);
		System.out.println("CollegeName : " +collegeName);
		System.out.println("StudentId : " +s2.sid);
		System.out.println("StudentName : " +s2.sname);
		System.out.println("******Object2 info*******");
		
		
		Student s3 = new Student();
		collegeId = 666;
		collegeName = "vss";
		s3.sid = 7;
		s3.sname = "Dhoni";
		System.out.println("CollegeId : " + collegeId);
		System.out.println("CollegeName : " + collegeName);
		System.out.println("StudentId : " + s3.sid);
		System.out.println("StudentName : " + s3.sname);
		System.out.println("******Object3 info*******");
		
		Student s4 = new Student();
		s4.sid = 1;
		s4.sname = "Rahul";
		System.out.println("CollegeId : " + collegeId);
		System.out.println("CollegeName : " + collegeName);
		System.out.println("StudentId : " + s4.sid);
		System.out.println("StudentName : " + s4.sname);
		System.out.println("******Object4 info*******");
		
		Student s5 = new Student();
		s5.sid = 2;
		s5.sname = "ramu";
		System.out.println("CollegeId : " + collegeId);
		System.out.println("CollegeName : " + collegeName);
		System.out.println("StudentId : " + s5.sid);
		System.out.println("StudentName : " + s5.sname);
		System.out.println("******Object5 info*******");
		
		Student s6 = new Student();
		s6.sid = 3;
		s6.sname = "Rajesh";
		System.out.println("CollegeId : " + collegeId);
		System.out.println("CollegeName : " + collegeName);
		System.out.println("StudentId : " + s6.sid);
		System.out.println("StudentName : " + s6.sname);
		System.out.println("******Object5 info*******");
		
		
	}

}
