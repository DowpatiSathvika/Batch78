package com.ExceptionHandling;

public class Exception1 {

	public static void main(String[] args) {
		int a= 100;
		int b=0;
		int c= a/b;
		try {
			System.out.println("try");
			System.out.println(c);
		} catch (ArithmeticException e) {
			
			System.err.println("catch");
		} finally {
			System.out.println("finally");
		}
	}

}
