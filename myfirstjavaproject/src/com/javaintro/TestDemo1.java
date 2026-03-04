package com.javaintro;

public class TestDemo1 {
	
	
	

		void main() {
		// TODO Auto-generated method stub
		System.out.println("Main method started");
		 
		
		
	}
		static {
		System.out.println("static block called");	
		}	
		static {
			System.out.println("static block called");	
			
			{
		System.out.println("instance block called");
			}
		System.out.println("instance block called");
		
		
	}

}
