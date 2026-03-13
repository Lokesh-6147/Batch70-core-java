package com.languagefundamentals;

public class TestDataTypesDemo1 {
	byte b = 127; // -128 to 127
	byte b1 =(byte) 129;//explicit type casting.....converting int to byte
	byte b2 = 127;
	
	short s =(short) 32767;//2 bytes ...>32767
	int i = b;//converting byte to int...implicit type casting
	int i1 = 100;//range -2^31 to 2^31--->2147483647
	int i2 =(int) 2147483647;
	long l = 9999887766l;//range----> -2^63 to 2^63
	float f = 0.1f;//decimal point
	double d = 40000.000d;//large decimal points
	char c = 72;//to single characters
	//A-Z -->65-90  -----a-z-->97 to 122
	// int can convert to char-->implicit type conversion
	
	boolean boo = true;

	public static void main(String[] args) {
		System.out.println("main method started");
		
		TestDataTypesDemo1 t1 = new TestDataTypesDemo1();
		
		System.out.println("byte value : " + t1.b);
		System.out.println("byte value : " + t1.b1);
		System.out.println("byte value : " + t1.b2);
		
		
		
		System.out.println("short value : " + t1.s);
		System.out.println("int value : " + t1.i);
		System.out.println("int value : " + t1.i2);
		System.out.println("long value : " + t1.l);
		System.out.println("float value : " + t1.f);
		System.out.println("double value : " + t1.d);
		System.out.println("char value : " + t1.c);
		System.out.println("boolean value : " + t1.boo);

		if (t1.boo) {
			System.out.println("India will win the T20 World Cup");
		} else {
			System.out.println("Newzealand will win the t20 World Cup");
		}
		
		
	}

}
